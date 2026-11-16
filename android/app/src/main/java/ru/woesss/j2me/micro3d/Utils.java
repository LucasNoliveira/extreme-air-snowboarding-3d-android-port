/*
 * Copyright 2020-2023 Yury Kharchenko
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 * Modified for the Extreme Air Snowboarding 3D Android port: the JNI helpers (fillBuffer, transform, glReadPixels) were ported to Java
 * and the emulator-specific start-up code was removed.
 */

package ru.woesss.j2me.micro3d;

import android.graphics.Bitmap;


import java.nio.ByteBuffer;
import java.nio.FloatBuffer;



public class Utils {
	static final String TAG = "micro3d";

	static void getSpriteVertex(float[] vertex, float angle, float halfW, float halfH) {
		angle *= MathUtil.TO_RADIANS;
		float sin = (float) Math.sin(angle);
		float cos = (float) Math.cos(angle);
		float x = vertex[0];
		float y = vertex[1];
		float z = vertex[2];
		float w = vertex[3];
		vertex[0] = -halfW * cos + halfH * -sin + x;
		vertex[1] = -halfW * sin + halfH *  cos + y;
		vertex[2] = z;
		vertex[3] = w;
		float bx = -halfW * cos + -halfH * -sin + x;
		float by = -halfW * sin + -halfH *  cos + y;
		vertex[4] = bx;
		vertex[5] = by;
		vertex[6] = z;
		vertex[7] = w;
		float cx = halfW * cos + halfH * -sin + x;
		float cy = halfW * sin + halfH *  cos + y;
		vertex[8] = cx;
		vertex[9] = cy;
		vertex[10] = z;
		vertex[11] = w;
		vertex[12] = cx;
		vertex[13] = cy;
		vertex[14] = z;
		vertex[15] = w;
		vertex[16] = bx;
		vertex[17] = by;
		vertex[18] = z;
		vertex[19] = w;
		vertex[20] = halfW * cos + -halfH * -sin + x;
		vertex[21] = halfW * sin + -halfH *  cos + y;
		vertex[22] = z;
		vertex[23] = w;
	}

	public static String getVersion() {
		return "JL-Mod micro3d (ported)";
	}

	public static void multiplyMV(float[] v, float[] m) {
		float x = v[4];
		float y = v[5];
		float z = v[6];
		float w = v[7];
		v[0] = x * m[0] + y * m[4] + z * m[ 8] + w * m[12];
		v[1] = x * m[1] + y * m[5] + z * m[ 9] + w * m[13];
		v[2] = x * m[2] + y * m[6] + z * m[10] + w * m[14];
		v[3] = x * m[3] + y * m[7] + z * m[11] + w * m[15];
	}

	/** Java port of the original native helper (utils.cpp): gathers indexed vec3 values. */
	static void fillBuffer(FloatBuffer buffer, FloatBuffer vertices, int[] indices) {
		int dst = 0;
		for (int index : indices) {
			int p = index * 3;
			buffer.put(dst++, vertices.get(p));
			buffer.put(dst++, vertices.get(p + 1));
			buffer.put(dst++, vertices.get(p + 2));
		}
	}

	/**
	 * Java port of the original native helper (utils.cpp): skeletal transform of vertices and normals.
	 * Bone record layout (native order): int length, int parent, float[12] matrix.
	 */
	static void transform(FloatBuffer srcVertices, FloatBuffer dstVertices,
						  FloatBuffer srcNormals, FloatBuffer dstNormals,
						  ByteBuffer boneMatrices, float[] actionMatrices) {
		final int boneSize = 4 + 4 + 12 * 4;
		int bonesLen = boneMatrices.capacity() / boneSize;
		int actionsLen = actionMatrices == null ? 0 : actionMatrices.length / 12;
		float[] tmp = new float[bonesLen * 12];
		float[] bm = new float[12];
		int v = 0;
		for (int i = 0; i < bonesLen; i++) {
			int base = i * boneSize;
			int length = boneMatrices.getInt(base);
			int parent = boneMatrices.getInt(base + 4);
			for (int k = 0; k < 12; k++) {
				bm[k] = boneMatrices.getFloat(base + 8 + k * 4);
			}
			int m = i * 12;
			if (parent == -1) {
				System.arraycopy(bm, 0, tmp, m, 12);
			} else {
				mul(tmp, m, tmp, parent * 12, bm, 0);
			}
			if (i < actionsLen) {
				mul(tmp, m, tmp, m, actionMatrices, i * 12);
			}
			float m00 = tmp[m], m01 = tmp[m + 1], m02 = tmp[m + 2], m03 = tmp[m + 3];
			float m10 = tmp[m + 4], m11 = tmp[m + 5], m12 = tmp[m + 6], m13 = tmp[m + 7];
			float m20 = tmp[m + 8], m21 = tmp[m + 9], m22 = tmp[m + 10], m23 = tmp[m + 11];
			for (int j = 0; j < length; j++, v += 3) {
				float x = srcVertices.get(v), y = srcVertices.get(v + 1), z = srcVertices.get(v + 2);
				dstVertices.put(v, x * m00 + y * m01 + z * m02 + m03);
				dstVertices.put(v + 1, x * m10 + y * m11 + z * m12 + m13);
				dstVertices.put(v + 2, x * m20 + y * m21 + z * m22 + m23);
				if (srcNormals != null) {
					x = srcNormals.get(v); y = srcNormals.get(v + 1); z = srcNormals.get(v + 2);
					dstNormals.put(v, x * m00 + y * m01 + z * m02);
					dstNormals.put(v + 1, x * m10 + y * m11 + z * m12);
					dstNormals.put(v + 2, x * m20 + y * m21 + z * m22);
				}
			}
		}
	}

	/** dst = l * r for 3x4 affine matrices stored row-major (m00 m01 m02 m03, m10 ...). */
	private static void mul(float[] dst, int d, float[] lm, int l, float[] rm, int r) {
		float l00 = lm[l], l01 = lm[l + 1], l02 = lm[l + 2], l03 = lm[l + 3];
		float l10 = lm[l + 4], l11 = lm[l + 5], l12 = lm[l + 6], l13 = lm[l + 7];
		float l20 = lm[l + 8], l21 = lm[l + 9], l22 = lm[l + 10], l23 = lm[l + 11];
		float r00 = rm[r], r01 = rm[r + 1], r02 = rm[r + 2], r03 = rm[r + 3];
		float r10 = rm[r + 4], r11 = rm[r + 5], r12 = rm[r + 6], r13 = rm[r + 7];
		float r20 = rm[r + 8], r21 = rm[r + 9], r22 = rm[r + 10], r23 = rm[r + 11];
		dst[d] = l00 * r00 + l01 * r10 + l02 * r20;
		dst[d + 1] = l00 * r01 + l01 * r11 + l02 * r21;
		dst[d + 2] = l00 * r02 + l01 * r12 + l02 * r22;
		dst[d + 3] = l00 * r03 + l01 * r13 + l02 * r23 + l03;
		dst[d + 4] = l10 * r00 + l11 * r10 + l12 * r20;
		dst[d + 5] = l10 * r01 + l11 * r11 + l12 * r21;
		dst[d + 6] = l10 * r02 + l11 * r12 + l12 * r22;
		dst[d + 7] = l10 * r03 + l11 * r13 + l12 * r23 + l13;
		dst[d + 8] = l20 * r00 + l21 * r10 + l22 * r20;
		dst[d + 9] = l20 * r01 + l21 * r11 + l22 * r21;
		dst[d + 10] = l20 * r02 + l21 * r12 + l22 * r22;
		dst[d + 11] = l20 * r03 + l21 * r13 + l22 * r23 + l23;
	}

	private static ByteBuffer readBuffer;
	private static Bitmap readBitmap;
	private static final android.graphics.Paint COPY_PAINT = new android.graphics.Paint();
	static {
		COPY_PAINT.setXfermode(new android.graphics.PorterDuffXfermode(android.graphics.PorterDuff.Mode.SRC));
	}

	/**
	 * Java port of the original native helper (utils.cpp): copies the raw RGBA rows of the GL
	 * framebuffer rectangle into the same rectangle of the bitmap (no flip, no blending).
	 */
	static void glReadPixels(int x, int y, int width, int height, Bitmap bitmap) {
		if (width <= 0 || height <= 0) return;
		int size = width * height * 4;
		if (readBuffer == null || readBuffer.capacity() != size) {
			readBuffer = ByteBuffer.allocateDirect(size).order(java.nio.ByteOrder.nativeOrder());
		}
		readBuffer.clear();
		android.opengl.GLES20.glReadPixels(x, y, width, height,
				android.opengl.GLES20.GL_RGBA, android.opengl.GLES20.GL_UNSIGNED_BYTE, readBuffer);
		readBuffer.rewind();
		if (x == 0 && y == 0 && width == bitmap.getWidth() && height == bitmap.getHeight()) {
			bitmap.copyPixelsFromBuffer(readBuffer);
			return;
		}
		if (readBitmap == null || readBitmap.getWidth() != width || readBitmap.getHeight() != height) {
			readBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
		}
		readBitmap.copyPixelsFromBuffer(readBuffer);
		new android.graphics.Canvas(bitmap).drawBitmap(readBitmap, x, y, COPY_PAINT);
	}
}

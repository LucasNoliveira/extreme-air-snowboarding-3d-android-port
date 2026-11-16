# Third-party notices

## Micro3D v3 implementation (JL-Mod / J2ME-Loader)

The packages `com.mascotcapsule.micro3d.v3` and `ru.woesss.j2me.micro3d`, and the GLSL files in
`app/src/main/assets/shaders/`, come from **JL-Mod** (https://github.com/woesss/JL-Mod),
commit `f723a190c0bdb44b31c3bc0ead6f8665c7ea517d`, copyright Yury Kharchenko and contributors,
licensed under the Apache License, Version 2.0 (see `LICENSE-APACHE-2.0.txt`).

Files changed for this port (each carries a note in its header):

| File | Change |
|---|---|
| `ru/woesss/j2me/micro3d/Utils.java` | JNI helpers `fillBuffer`, `transform`, `glReadPixels` ported from `utils.cpp` to Java; emulator start-up code removed |
| `ru/woesss/j2me/micro3d/Program.java` | shaders loaded through `port.platform.ResourceLoader` |
| `ru/woesss/j2me/micro3d/Render.java` | optional widescreen projection in `setPerspectiveFov` (keeps the original vertical field of view) |
| `ru/woesss/j2me/micro3d/FigureImpl.java`, `ActTableImpl.java`, `TextureImpl.java` | named resources loaded through `port.platform.ResourceLoader` |

All other files of those two packages are unmodified.

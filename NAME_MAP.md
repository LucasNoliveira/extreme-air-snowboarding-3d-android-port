# Mapa de nomes: JAR original → código reescrito

Gerado a partir do mapeamento usado na reescrita. `—` = ainda sem nome semântico (mantém o identificador neutro).

## Classes

| Original | Reescrito |
|---|---|
| `ExtremeAirSnowboarding3D` | `ExtremeAirSnowboarding3D` |
| `GameMIDlet` | `GameMIDlet` |
| `a` | `HighScoreService` |
| `b` | `SoundPlayer` |
| `c` | `MidiSoundPlayer` |
| `d` | `Camera` |
| `e` | `GameState` |
| `f` | `Settings` |
| `g` | `TrackSection` |
| `h` | `Missions` |
| `i` | `MenuState` |
| `j` | `Entity` |
| `k` | `ScreenCanvas` |
| `l` | `World` |
| `m` | `PlatformFactory` |
| `n` | `Player` |
| `o` | `HighScores` |
| `p` | `Resources` |
| `q` | `Ui` |
| `r` | `GameSession` |
| `s` | `Screen` |
| `t` | `Vec3f` |
| `u` | `Rail` |
| `v` | `TrackObject` |
| `w` | `TerrainMesh` |

## Campos

| Classe | Original | Reescrito |
|---|---|---|
| `Camera` | `a I` | `fieldOfView` |
| `Camera` | `b I` | `nearPlane` |
| `Camera` | `e I` | `farPlane` |
| `Entity` | `a Lcom/mascotcapsule/micro3d/v3/AffineTrans;` | `transform` |
| `Entity` | `a Lcom/mascotcapsule/micro3d/v3/Vector3D;` | — (`f_j_4`) |
| `Entity` | `a LEntity;` | `lookTarget` |
| `Entity` | `a [I` | `pathPoints` |
| `Entity` | `b Lcom/mascotcapsule/micro3d/v3/Vector3D;` | — (`f_j_2`) |
| `Entity` | `c I` | `posY` |
| `Entity` | `c Lcom/mascotcapsule/micro3d/v3/Vector3D;` | — (`f_j_3`) |
| `Entity` | `d I` | `posZ` |
| `Entity` | `f I` | `posX` |
| `ExtremeAirSnowboarding3D` | `a Ljavax/microedition/lcdui/Image;` | — (`f_ExtremeAirSnowboarding3D_5`) |
| `ExtremeAirSnowboarding3D` | `a LGameSession;` | — (`f_ExtremeAirSnowboarding3D_8`) |
| `ExtremeAirSnowboarding3D` | `a [I` | — (`f_ExtremeAirSnowboarding3D_0`) |
| `ExtremeAirSnowboarding3D` | `b Ljavax/microedition/lcdui/Image;` | — (`f_ExtremeAirSnowboarding3D_6`) |
| `ExtremeAirSnowboarding3D` | `b Z` | — (`f_ExtremeAirSnowboarding3D_18`) |
| `ExtremeAirSnowboarding3D` | `b [I` | — (`f_ExtremeAirSnowboarding3D_13`) |
| `ExtremeAirSnowboarding3D` | `c I` | — (`f_ExtremeAirSnowboarding3D_17`) |
| `ExtremeAirSnowboarding3D` | `c Ljavax/microedition/lcdui/Command;` | — (`f_ExtremeAirSnowboarding3D_11`) |
| `ExtremeAirSnowboarding3D` | `c Ljavax/microedition/lcdui/Image;` | — (`f_ExtremeAirSnowboarding3D_7`) |
| `ExtremeAirSnowboarding3D` | `d Ljavax/microedition/lcdui/Image;` | — (`f_ExtremeAirSnowboarding3D_12`) |
| `ExtremeAirSnowboarding3D` | `d Z` | — (`f_ExtremeAirSnowboarding3D_15`) |
| `ExtremeAirSnowboarding3D` | `e I` | — (`f_ExtremeAirSnowboarding3D_10`) |
| `ExtremeAirSnowboarding3D` | `e Ljavax/microedition/lcdui/Image;` | — (`f_ExtremeAirSnowboarding3D_4`) |
| `ExtremeAirSnowboarding3D` | `f Z` | — (`f_ExtremeAirSnowboarding3D_14`) |
| `ExtremeAirSnowboarding3D` | `h I` | — (`f_ExtremeAirSnowboarding3D_1`) |
| `ExtremeAirSnowboarding3D` | `i Z` | — (`f_ExtremeAirSnowboarding3D_9`) |
| `ExtremeAirSnowboarding3D` | `l I` | — (`f_ExtremeAirSnowboarding3D_2`) |
| `ExtremeAirSnowboarding3D` | `o Z` | — (`f_ExtremeAirSnowboarding3D_3`) |
| `ExtremeAirSnowboarding3D` | `q Z` | — (`f_ExtremeAirSnowboarding3D_16`) |
| `GameMIDlet` | `a I` | `startupPhase` |
| `GameMIDlet` | `a J` | `lastFrameTimeMs` |
| `GameMIDlet` | `a LGameMIDlet;` | `instance` |
| `GameMIDlet` | `a LSumeaVibra;` | `vibra` |
| `GameMIDlet` | `a LHighScoreService;` | `highScores` |
| `GameMIDlet` | `a LSoundPlayer;` | `sound` |
| `GameMIDlet` | `a LGameState;` | `activeState` |
| `GameMIDlet` | `a LMenuState;` | `menu` |
| `GameMIDlet` | `a Ljava/lang/Thread;` | `gameThread` |
| `GameMIDlet` | `a Ljavax/microedition/lcdui/Command;` | — (`f_GameMIDlet_21`) |
| `GameMIDlet` | `a LScreen;` | `screen` |
| `GameMIDlet` | `a Z` | — (`f_GameMIDlet_13`) |
| `GameMIDlet` | `b I` | `frameTimeSum` |
| `GameMIDlet` | `b Ljavax/microedition/lcdui/Command;` | — (`f_GameMIDlet_24`) |
| `GameMIDlet` | `c Z` | — (`f_GameMIDlet_18`) |
| `GameMIDlet` | `c [I` | `frameTimes` |
| `GameMIDlet` | `d I` | — (`f_GameMIDlet_26`) |
| `GameMIDlet` | `d Ljavax/microedition/lcdui/Command;` | — (`f_GameMIDlet_23`) |
| `GameMIDlet` | `e Z` | — (`f_GameMIDlet_16`) |
| `GameMIDlet` | `f I` | `screenWidth` |
| `GameMIDlet` | `g I` | `clockMs` |
| `GameMIDlet` | `g Z` | — (`f_GameMIDlet_22`) |
| `GameMIDlet` | `h Z` | — (`f_GameMIDlet_17`) |
| `GameMIDlet` | `i I` | `frameTimeIndex` |
| `GameMIDlet` | `j I` | — (`f_GameMIDlet_25`) |
| `GameMIDlet` | `j Z` | — (`f_GameMIDlet_27`) |
| `GameMIDlet` | `k I` | `screenHeight` |
| `GameMIDlet` | `k Z` | — (`f_GameMIDlet_11`) |
| `GameMIDlet` | `l Z` | — (`f_GameMIDlet_14`) |
| `GameMIDlet` | `m Z` | — (`f_GameMIDlet_15`) |
| `GameMIDlet` | `n Z` | — (`f_GameMIDlet_19`) |
| `GameMIDlet` | `p Z` | — (`f_GameMIDlet_12`) |
| `GameSession` | `a I` | `mission` |
| `GameSession` | `a Ljavax/microedition/lcdui/Font;` | `hudFont` |
| `GameSession` | `a Ljavax/microedition/lcdui/Image;` | `countdownImage` |
| `GameSession` | `a LWorld;` | `world` |
| `GameSession` | `a LPlayer;` | `player` |
| `GameSession` | `a Z` | `dialogOpen` |
| `GameSession` | `b I` | `multiplayerTurn` |
| `GameSession` | `b Ljavax/microedition/lcdui/Image;` | `balanceMarker` |
| `GameSession` | `b Z` | `finished` |
| `GameSession` | `c I` | `phase` |
| `GameSession` | `c Ljavax/microedition/lcdui/Image;` | `digitsImage` |
| `GameSession` | `d I` | `countdownMs` |
| `GameSession` | `d Ljavax/microedition/lcdui/Image;` | `tutorialIcon` |
| `GameSession` | `e I` | `phaseTimeMs` |
| `GameSession` | `f I` | `countdownStep` |
| `HighScores` | `a I` | — (`f_o_11`) |
| `HighScores` | `a LGameMIDlet;` | — (`f_o_7`) |
| `HighScores` | `a LMenuState;` | — (`f_o_8`) |
| `HighScores` | `a Ljava/lang/String;` | — (`f_o_3`) |
| `HighScores` | `a Ljavax/microedition/lcdui/Command;` | — (`f_o_19`) |
| `HighScores` | `a Ljavax/microedition/lcdui/Display;` | — (`f_o_0`) |
| `HighScores` | `a LScreen;` | — (`f_o_15`) |
| `HighScores` | `a Z` | — (`f_o_17`) |
| `HighScores` | `a [I` | — (`f_o_18`) |
| `HighScores` | `a [Ljavax/microedition/lcdui/Command;` | — (`f_o_13`) |
| `HighScores` | `a [[I` | `scores` |
| `HighScores` | `a [[Ljava/lang/String;` | `names` |
| `HighScores` | `b I` | — (`f_o_9`) |
| `HighScores` | `b Ljavax/microedition/lcdui/Command;` | — (`f_o_20`) |
| `HighScores` | `b Z` | — (`f_o_12`) |
| `HighScores` | `c I` | — (`f_o_5`) |
| `HighScores` | `c Ljavax/microedition/lcdui/Command;` | — (`f_o_21`) |
| `HighScores` | `c Z` | — (`f_o_16`) |
| `HighScores` | `d I` | — (`f_o_10`) |
| `HighScores` | `e I` | — (`f_o_4`) |
| `HighScores` | `f I` | — (`f_o_14`) |
| `HighScores` | `g I` | — (`f_o_6`) |
| `MenuState` | `a I` | — (`f_i_5`) |
| `MenuState` | `a Ljava/io/DataInputStream;` | `menuData` |
| `MenuState` | `a Ljava/lang/String;` | — (`f_i_0`) |
| `MenuState` | `a LScreen;` | `screen` |
| `MenuState` | `a Z` | — (`f_i_16`) |
| `MenuState` | `a [I` | — (`f_i_1`) |
| `MenuState` | `a [Ljava/lang/String;` | — (`f_i_3`) |
| `MenuState` | `a [Ljavax/microedition/lcdui/Command;` | `softKeys` |
| `MenuState` | `a [[I` | — (`f_i_2`) |
| `MenuState` | `b I` | — (`f_i_6`) |
| `MenuState` | `b Z` | `pendingBack` |
| `MenuState` | `b [I` | — (`f_i_4`) |
| `MenuState` | `c I` | — (`f_i_7`) |
| `MenuState` | `c Z` | `pendingSelect` |
| `MenuState` | `d I` | — (`f_i_17`) |
| `MenuState` | `d Z` | — (`f_i_10`) |
| `MenuState` | `e I` | `pendingScroll` |
| `MenuState` | `f I` | `pageType` |
| `MidiSoundPlayer` | `a Ljavax/microedition/media/Player;` | `player` |
| `MidiSoundPlayer` | `a Z` | `enabled` |
| `MidiSoundPlayer` | `b Z` | `playing` |
| `Missions` | `a I` | — (`f_h_12`) |
| `Missions` | `a LHighScoreService;` | — (`f_h_25`) |
| `Missions` | `a Z` | — (`f_h_8`) |
| `Missions` | `a [B` | — (`f_h_24`) |
| `Missions` | `a [I` | — (`f_h_28`) |
| `Missions` | `a [Ljava/lang/String;` | — (`f_h_6`) |
| `Missions` | `a [Z` | — (`f_h_3`) |
| `Missions` | `b I` | — (`f_h_10`) |
| `Missions` | `b Z` | — (`f_h_7`) |
| `Missions` | `b [I` | — (`f_h_16`) |
| `Missions` | `b [Ljava/lang/String;` | — (`f_h_23`) |
| `Missions` | `c I` | — (`f_h_20`) |
| `Missions` | `c Z` | — (`f_h_4`) |
| `Missions` | `c [I` | — (`f_h_22`) |
| `Missions` | `d I` | — (`f_h_18`) |
| `Missions` | `d Z` | — (`f_h_11`) |
| `Missions` | `d [I` | — (`f_h_29`) |
| `Missions` | `e I` | — (`f_h_2`) |
| `Missions` | `e Z` | — (`f_h_26`) |
| `Missions` | `f I` | — (`f_h_17`) |
| `Missions` | `f Z` | — (`f_h_9`) |
| `Missions` | `g I` | — (`f_h_0`) |
| `Missions` | `g Z` | — (`f_h_5`) |
| `Missions` | `h I` | — (`f_h_14`) |
| `Missions` | `i I` | — (`f_h_1`) |
| `Missions` | `j I` | — (`f_h_15`) |
| `Missions` | `k I` | — (`f_h_19`) |
| `Missions` | `l I` | — (`f_h_27`) |
| `Missions` | `m I` | — (`f_h_21`) |
| `Missions` | `n I` | — (`f_h_13`) |
| `Player` | `a F` | `crashTimer` |
| `Player` | `a I` | `steerInput` |
| `Player` | `a Lcom/mascotcapsule/micro3d/v3/Figure;` | `bodyFigure` |
| `Player` | `a LWorld;` | `world` |
| `Player` | `a LVec3f;` | — (`f_n_12`) |
| `Player` | `a Z` | `grabReleased` |
| `Player` | `a [Lcom/mascotcapsule/micro3d/v3/ActionTable;` | `animations` |
| `Player` | `b F` | `maxSpeed` |
| `Player` | `b I` | `animation` |
| `Player` | `b Lcom/mascotcapsule/micro3d/v3/AffineTrans;` | `savedTransform` |
| `Player` | `b Lcom/mascotcapsule/micro3d/v3/Figure;` | `secondaryFigure` |
| `Player` | `b LVec3f;` | — (`f_n_17`) |
| `Player` | `b Z` | `spinMirrored` |
| `Player` | `c F` | `railDriftTimer` |
| `Player` | `c Lcom/mascotcapsule/micro3d/v3/AffineTrans;` | `savedTrickRotation` |
| `Player` | `c LVec3f;` | — (`f_n_16`) |
| `Player` | `c Z` | `animLoops` |
| `Player` | `d F` | `trickProgress` |
| `Player` | `d Lcom/mascotcapsule/micro3d/v3/AffineTrans;` | `secondaryTransform` |
| `Player` | `d LVec3f;` | — (`f_n_13`) |
| `Player` | `e F` | `animFrame` |
| `Player` | `e I` | `savedPosY` |
| `Player` | `e Lcom/mascotcapsule/micro3d/v3/AffineTrans;` | `trickRotation` |
| `Player` | `e LVec3f;` | — (`f_n_10`) |
| `Player` | `f F` | `savedAnimFrame` |
| `Player` | `f Lcom/mascotcapsule/micro3d/v3/AffineTrans;` | `renderTransform` |
| `Player` | `f LVec3f;` | `groundNormal` |
| `Player` | `g F` | `boost` |
| `Player` | `g I` | `railDrift` |
| `Player` | `g LVec3f;` | `acceleration` |
| `Player` | `h I` | `railBalance` |
| `Player` | `h LVec3f;` | — (`f_n_11`) |
| `Player` | `i I` | `state` |
| `Player` | `i LVec3f;` | — (`f_n_15`) |
| `Player` | `j I` | `savedPosX` |
| `Player` | `j LVec3f;` | `smoothedNormal` |
| `Player` | `k I` | — (`f_n_37`) |
| `Player` | `k LVec3f;` | — (`f_n_19`) |
| `Player` | `l I` | `savedPosZ` |
| `Player` | `l LVec3f;` | `velocity` |
| `Player` | `m LVec3f;` | `tmpVec` |
| `Rail` | `a F` | — (`f_u_2`) |
| `Rail` | `a LVec3f;` | — (`f_u_6`) |
| `Rail` | `b F` | — (`f_u_3`) |
| `Rail` | `c F` | — (`f_u_1`) |
| `Rail` | `d F` | — (`f_u_5`) |
| `Rail` | `e F` | — (`f_u_0`) |
| `Rail` | `f F` | — (`f_u_4`) |
| `Resources` | `a I` | `packCursor` |
| `Resources` | `a Ljava/io/DataInputStream;` | `packStream` |
| `Resources` | `a Ljava/lang/String;` | `packName` |
| `Resources` | `a LResources;` | `self` |
| `Resources` | `a S` | `languageCount` |
| `Resources` | `a [I` | `stringOffsets` |
| `Resources` | `a [Ljava/lang/String;` | `stringCache` |
| `Resources` | `a [Ljavax/microedition/lcdui/Image;` | — (`f_p_8`) |
| `Resources` | `b I` | `stringCursor` |
| `Resources` | `b Ljava/io/DataInputStream;` | `stringStream` |
| `Resources` | `b [I` | `packOffsets` |
| `ScreenCanvas` | `a I` | `softKeyColor` |
| `ScreenCanvas` | `a LGameMIDlet;` | `midlet` |
| `ScreenCanvas` | `a Ljavax/microedition/lcdui/Command;` | `rightCommand` |
| `ScreenCanvas` | `a Ljavax/microedition/lcdui/Font;` | `softKeyFont` |
| `ScreenCanvas` | `a Ljavax/microedition/lcdui/Image;` | `rightIcon` |
| `ScreenCanvas` | `a Z` | `ignoreNextShow` |
| `ScreenCanvas` | `b I` | `rightLabelY` |
| `ScreenCanvas` | `b Ljavax/microedition/lcdui/Command;` | `leftCommand` |
| `ScreenCanvas` | `b Ljavax/microedition/lcdui/Image;` | `leftIcon` |
| `ScreenCanvas` | `b Z` | `ignoreNextHide` |
| `ScreenCanvas` | `c I` | `leftLabelY` |
| `Settings` | `a I` | `recordId` |
| `Settings` | `a Ljava/io/ByteArrayOutputStream;` | `recordBytes` |
| `Settings` | `a Ljava/io/DataInputStream;` | `recordIn` |
| `Settings` | `a Ljava/io/DataOutputStream;` | `recordOut` |
| `Settings` | `a Ljavax/microedition/rms/RecordStore;` | `recordStore` |
| `Settings` | `a Z` | — (`f_f_6`) |
| `Settings` | `a [I` | `menuSelectionPerPage` |
| `Settings` | `a [[I` | `flagValues` |
| `Settings` | `b I` | `menuSelection` |
| `Settings` | `b Z` | `uiNeedsRepaint` |
| `Settings` | `b [[I` | `persistentValues` |
| `Settings` | `c I` | `appState` |
| `Settings` | `c Z` | `backgroundNeedsRepaint` |
| `Settings` | `d I` | — (`f_f_7`) |
| `Settings` | `d Z` | `firstLaunch` |
| `Settings` | `e I` | `menuPage` |
| `TerrainMesh` | `a I` | `lastX` |
| `TerrainMesh` | `a [F` | `planes` |
| `TerrainMesh` | `a [I` | `vertices` |
| `TerrainMesh` | `a [S` | `triangles` |
| `TerrainMesh` | `a [[I` | `grid` |
| `TerrainMesh` | `b I` | `minY` |
| `TerrainMesh` | `c I` | `maxY` |
| `TerrainMesh` | `d I` | `gridRows` |
| `TerrainMesh` | `e I` | `sizeY` |
| `TerrainMesh` | `f I` | `sizeX` |
| `TerrainMesh` | `g I` | `minX` |
| `TerrainMesh` | `h I` | `lastY` |
| `TerrainMesh` | `i I` | `maxX` |
| `TerrainMesh` | `j I` | `gridCols` |
| `TrackObject` | `a I` | — (`f_v_2`) |
| `TrackObject` | `b I` | — (`f_v_0`) |
| `TrackObject` | `e I` | — (`f_v_3`) |
| `TrackObject` | `h I` | — (`f_v_1`) |
| `TrackSection` | `b [I` | — (`f_g_1`) |
| `TrackSection` | `g I` | — (`f_g_0`) |
| `Ui` | `a I` | — (`f_q_5`) |
| `Ui` | `a J` | — (`f_q_21`) |
| `Ui` | `a Ljava/lang/String;` | — (`f_q_12`) |
| `Ui` | `a Ljavax/microedition/lcdui/Font;` | `textFont` |
| `Ui` | `a Ljavax/microedition/lcdui/Image;` | — (`f_q_1`) |
| `Ui` | `a Z` | — (`f_q_14`) |
| `Ui` | `a [I` | `itemStates` |
| `Ui` | `a [Ljava/lang/String;` | — (`f_q_2`) |
| `Ui` | `a [Ljavax/microedition/lcdui/Image;` | `itemIcons` |
| `Ui` | `a [[Ljava/lang/String;` | `textPages` |
| `Ui` | `b I` | — (`f_q_7`) |
| `Ui` | `b Ljavax/microedition/lcdui/Font;` | `titleFont` |
| `Ui` | `b Ljavax/microedition/lcdui/Image;` | — (`f_q_17`) |
| `Ui` | `b Z` | — (`f_q_4`) |
| `Ui` | `b [I` | `palette` |
| `Ui` | `b [[Ljava/lang/String;` | `itemLines` |
| `Ui` | `c I` | — (`f_q_11`) |
| `Ui` | `c Z` | `atLastPage` |
| `Ui` | `d I` | — (`f_q_16`) |
| `Ui` | `d Z` | — (`f_q_37`) |
| `Ui` | `e I` | `boxHeight` |
| `Ui` | `f I` | — (`f_q_6`) |
| `Ui` | `g I` | — (`f_q_10`) |
| `Ui` | `h I` | — (`f_q_28`) |
| `Ui` | `i I` | `textPage` |
| `Ui` | `j I` | `mode` |
| `Ui` | `k I` | — (`f_q_13`) |
| `Ui` | `l I` | `selectedItem` |
| `Ui` | `m I` | — (`f_q_9`) |
| `Ui` | `n I` | `boxY` |
| `Ui` | `o I` | `itemCount` |
| `Ui` | `p I` | — (`f_q_33`) |
| `Ui` | `q I` | — (`f_q_25`) |
| `Ui` | `r I` | `boxX` |
| `Ui` | `s I` | — (`f_q_34`) |
| `Ui` | `t I` | `boxWidth` |
| `Ui` | `u I` | — (`f_q_26`) |
| `Ui` | `v I` | — (`f_q_8`) |
| `Vec3f` | `a F` | `y` |
| `Vec3f` | `b F` | `z` |
| `Vec3f` | `c F` | `x` |
| `World` | `a I` | `particleCursor` |
| `World` | `a Lcom/mascotcapsule/micro3d/v3/AffineTrans;` | — (`f_l_29`) |
| `World` | `a Lcom/mascotcapsule/micro3d/v3/Effect3D;` | `effect` |
| `World` | `a Lcom/mascotcapsule/micro3d/v3/FigureLayout;` | `layout` |
| `World` | `a Lcom/mascotcapsule/micro3d/v3/Graphics3D;` | `g3d` |
| `World` | `a Lcom/mascotcapsule/micro3d/v3/Light;` | `light` |
| `World` | `a Lcom/mascotcapsule/micro3d/v3/Texture;` | `worldTexture` |
| `World` | `a Lcom/mascotcapsule/micro3d/v3/Vector3D;` | `lightDirectionView` |
| `World` | `a LCamera;` | `menuCamera` |
| `World` | `a LEntity;` | `cameraTarget` |
| `World` | `a Ljava/io/DataInputStream;` | `levelStream` |
| `World` | `a Ljava/util/Random;` | `random` |
| `World` | `a Ljavax/microedition/lcdui/Image;` | `skyImage` |
| `World` | `a LPlayer;` | `player` |
| `World` | `a LVec3f;` | — (`f_l_27`) |
| `World` | `a LTerrainMesh;` | `terrain` |
| `World` | `a [F` | — (`f_l_22`) |
| `World` | `a [I` | — (`f_l_20`) |
| `World` | `a [Lcom/mascotcapsule/micro3d/v3/Figure;` | `figures` |
| `World` | `a [LCamera;` | `cameras` |
| `World` | `a [LTrackSection;` | `sections` |
| `World` | `a [LRail;` | `rails` |
| `World` | `a [LTrackObject;` | `objects` |
| `World` | `b I` | `menuSpinAngle` |
| `World` | `b Lcom/mascotcapsule/micro3d/v3/AffineTrans;` | — (`f_l_28`) |
| `World` | `b Lcom/mascotcapsule/micro3d/v3/Effect3D;` | `particleEffect` |
| `World` | `b Lcom/mascotcapsule/micro3d/v3/Vector3D;` | `lightDirection` |
| `World` | `b LCamera;` | `activeCamera` |
| `World` | `b LVec3f;` | — (`f_l_26`) |
| `World` | `b [I` | — (`f_l_21`) |
| `World` | `c I` | `currentSection` |
| `World` | `c Lcom/mascotcapsule/micro3d/v3/AffineTrans;` | `menuSpin` |
| `World` | `c LCamera;` | `chaseCamera` |
| `World` | `c [I` | — (`f_l_34`) |
| `World` | `d I` | `cameraPathIndex` |
| `World` | `d [I` | `particleVertices` |
| `World` | `e I` | — (`f_l_0`) |
| `World` | `e [I` | — (`f_l_25`) |
| `World` | `f I` | — (`f_l_23`) |
| `World` | `f [I` | — (`f_l_19`) |
| `World` | `g [I` | `particleTexCoords` |
| `World` | `h [I` | — (`f_l_24`) |

## Métodos

| Classe | Original | Reescrito |
|---|---|---|
| `Camera` | `a(III)V` | `setPerspective` |
| `Camera` | `a(Ljava/io/DataInputStream;)V` | `read` |
| `Entity` | `a()I` | `pathLength` |
| `Entity` | `a()Lcom/mascotcapsule/micro3d/v3/AffineTrans;` | `getTransform` |
| `Entity` | `a(I)V` | `moveToPathPoint` |
| `Entity` | `a(IF[I)V` | `getPathPointLerp` |
| `Entity` | `a(IIII)V` | `setRotation` |
| `Entity` | `a(I[I)V` | `getPathPoint` |
| `Entity` | `a(LEntity;)I` | `distanceTo` |
| `Entity` | `a(LEntity;III)V` | `lookAt` |
| `Entity` | `a(Ljava/io/DataInputStream;)V` | `read` |
| `Entity` | `a([I)V` | `getPosition` |
| `Entity` | `b(III)V` | `setPosition` |
| `Entity` | `b(LEntity;)I` | `distanceTo2D` |
| `Entity` | `b(Ljava/io/DataInputStream;)V` | `readPath` |
| `ExtremeAirSnowboarding3D` | `a()V` | `applyPendingStateChange` |
| `ExtremeAirSnowboarding3D` | `a()[I` | `getHighScoreTableTitles` |
| `ExtremeAirSnowboarding3D` | `a(II)Z` | — (`m_ExtremeAirSnowboarding3D_1`) |
| `ExtremeAirSnowboarding3D` | `a(Ljavax/microedition/lcdui/Command;)V` | `commandAction` |
| `ExtremeAirSnowboarding3D` | `a(Ljavax/microedition/lcdui/Graphics;Z)V` | `paint` |
| `ExtremeAirSnowboarding3D` | `b(II)V` | `keyReleased` |
| `ExtremeAirSnowboarding3D` | `b(Ljavax/microedition/lcdui/Graphics;)V` | — (`m_ExtremeAirSnowboarding3D_2`) |
| `ExtremeAirSnowboarding3D` | `c()V` | `onEnter` |
| `ExtremeAirSnowboarding3D` | `c(II)V` | `keyPressed` |
| `ExtremeAirSnowboarding3D` | `c(Ljavax/microedition/lcdui/Graphics;)V` | — (`m_ExtremeAirSnowboarding3D_3`) |
| `ExtremeAirSnowboarding3D` | `d(II)V` | `keyRepeated` |
| `ExtremeAirSnowboarding3D` | `e(II)V` | `update` |
| `ExtremeAirSnowboarding3D` | `f()V` | — (`m_ExtremeAirSnowboarding3D_4`) |
| `ExtremeAirSnowboarding3D` | `f(II)V` | — (`m_ExtremeAirSnowboarding3D_5`) |
| `ExtremeAirSnowboarding3D` | `h()V` | — (`m_ExtremeAirSnowboarding3D_6`) |
| `ExtremeAirSnowboarding3D` | `i()V` | — (`m_ExtremeAirSnowboarding3D_7`) |
| `ExtremeAirSnowboarding3D` | `j()V` | — (`m_ExtremeAirSnowboarding3D_8`) |
| `ExtremeAirSnowboarding3D` | `k()V` | — (`m_ExtremeAirSnowboarding3D_9`) |
| `ExtremeAirSnowboarding3D` | `l()V` | — (`m_ExtremeAirSnowboarding3D_10`) |
| `ExtremeAirSnowboarding3D` | `m()V` | — (`m_ExtremeAirSnowboarding3D_11`) |
| `ExtremeAirSnowboarding3D` | `n()V` | — (`m_ExtremeAirSnowboarding3D_12`) |
| `ExtremeAirSnowboarding3D` | `o()V` | — (`m_ExtremeAirSnowboarding3D_13`) |
| `ExtremeAirSnowboarding3D` | `q()V` | — (`m_ExtremeAirSnowboarding3D_14`) |
| `GameMIDlet` | `a()I` | `smoothedFrameTime` |
| `GameMIDlet` | `a()LGameMIDlet;` | `getInstance` |
| `GameMIDlet` | `a()LGameState;` | `currentState` |
| `GameMIDlet` | `a()[I` | `getHighScoreTableTitles` |
| `GameMIDlet` | `a(I)V` | `keyRepeated` |
| `GameMIDlet` | `a(II)V` | `startupKeyPressed` |
| `GameMIDlet` | `a(II)Z` | — (`m_ExtremeAirSnowboarding3D_1`) |
| `GameMIDlet` | `a(Ljavax/microedition/lcdui/Graphics;)V` | `paintStartup` |
| `GameMIDlet` | `b()V` | — (`m_GameMIDlet_6`) |
| `GameMIDlet` | `b(I)V` | `keyPressed` |
| `GameMIDlet` | `b(II)Z` | `updateStartup` |
| `GameMIDlet` | `b(Ljavax/microedition/lcdui/Graphics;)V` | — (`m_ExtremeAirSnowboarding3D_2`) |
| `GameMIDlet` | `c(I)V` | `keyReleased` |
| `GameMIDlet` | `c(II)V` | `keyPressed` |
| `GameMIDlet` | `c(Ljavax/microedition/lcdui/Graphics;)V` | — (`m_ExtremeAirSnowboarding3D_3`) |
| `GameMIDlet` | `d()V` | — (`m_GameMIDlet_10`) |
| `GameMIDlet` | `d(Ljavax/microedition/lcdui/Graphics;)V` | `paintFrame` |
| `GameMIDlet` | `e()V` | — (`m_GameMIDlet_12`) |
| `GameMIDlet` | `f()V` | — (`m_ExtremeAirSnowboarding3D_4`) |
| `GameMIDlet` | `f(II)V` | — (`m_ExtremeAirSnowboarding3D_5`) |
| `GameMIDlet` | `g()V` | — (`m_GameMIDlet_13`) |
| `GameMIDlet` | `h()V` | — (`m_ExtremeAirSnowboarding3D_6`) |
| `GameMIDlet` | `i()V` | — (`m_ExtremeAirSnowboarding3D_7`) |
| `GameMIDlet` | `j()V` | — (`m_ExtremeAirSnowboarding3D_8`) |
| `GameMIDlet` | `k()V` | — (`m_ExtremeAirSnowboarding3D_9`) |
| `GameMIDlet` | `l()V` | — (`m_ExtremeAirSnowboarding3D_10`) |
| `GameMIDlet` | `m()V` | — (`m_ExtremeAirSnowboarding3D_11`) |
| `GameMIDlet` | `n()V` | — (`m_ExtremeAirSnowboarding3D_12`) |
| `GameMIDlet` | `o()V` | — (`m_ExtremeAirSnowboarding3D_13`) |
| `GameMIDlet` | `p()V` | — (`m_GameMIDlet_14`) |
| `GameMIDlet` | `q()V` | — (`m_ExtremeAirSnowboarding3D_14`) |
| `GameMIDlet` | `r()V` | — (`m_GameMIDlet_15`) |
| `GameSession` | `a()V` | `restoreSnapshot` |
| `GameSession` | `a()Z` | `isFinished` |
| `GameSession` | `a(I)V` | `updateCareer` |
| `GameSession` | `a(I)Z` | `loadStep` |
| `GameSession` | `a(II)V` | `keyPressed` |
| `GameSession` | `a(Ljava/lang/String;Z)V` | `showDialog` |
| `GameSession` | `a(Ljavax/microedition/lcdui/Graphics;)V` | `paint` |
| `GameSession` | `a(Ljavax/microedition/lcdui/Graphics;II)V` | `paintCountdown` |
| `GameSession` | `a(Ljavax/microedition/lcdui/Graphics;IIII)V` | `paintScore` |
| `GameSession` | `a(Ljavax/microedition/lcdui/Graphics;IIIIIIZZ)V` | `paintBar` |
| `GameSession` | `b()V` | `saveSnapshot` |
| `GameSession` | `b(I)V` | `updateMultiplayer` |
| `GameSession` | `b(II)V` | `keyReleased` |
| `GameSession` | `b(Ljavax/microedition/lcdui/Graphics;)V` | `paintHud` |
| `GameSession` | `c()V` | `start` |
| `GameSession` | `c(I)V` | `updateFreeRide` |
| `GameSession` | `c(Ljavax/microedition/lcdui/Graphics;)V` | `paintMenuScene` |
| `GameSession` | `d(I)V` | `update` |
| `GameSession` | `e(I)V` | `updateTutorial` |
| `GameSession` | `f(I)V` | `updateMenuScene` |
| `GameState` | `a()V` | `applyPendingStateChange` |
| `GameState` | `a(Ljavax/microedition/lcdui/Command;)V` | `commandAction` |
| `GameState` | `a(Ljavax/microedition/lcdui/Graphics;Z)V` | `paint` |
| `GameState` | `b(II)V` | `keyReleased` |
| `GameState` | `c()V` | `onEnter` |
| `GameState` | `c(II)V` | `keyPressed` |
| `GameState` | `d(II)V` | `keyRepeated` |
| `GameState` | `e(II)V` | `update` |
| `HighScoreService` | `a(II)I` | `submitScore` |
| `HighScoreService` | `a(LGameMIDlet;LMenuState;LScreen;)V` | `init` |
| `HighScoreService` | `f()V` | `dispose` |
| `HighScoreService` | `g()V` | `showTables` |
| `HighScores` | `a()Ljava/lang/String;` | `tableText` |
| `HighScores` | `a()V` | `applyPendingStateChange` |
| `HighScores` | `a(I)Ljava/lang/String;` | `formatScore` |
| `HighScores` | `a(II)I` | `submitScore` |
| `HighScores` | `a(ILjava/lang/String;)V` | `insertScore` |
| `HighScores` | `a(LGameMIDlet;LMenuState;LScreen;)V` | `init` |
| `HighScores` | `a(Ljavax/microedition/lcdui/Command;)V` | `commandAction` |
| `HighScores` | `a(Ljavax/microedition/lcdui/Graphics;Z)V` | `paint` |
| `HighScores` | `b()V` | `load` |
| `HighScores` | `b(II)V` | `keyReleased` |
| `HighScores` | `c()V` | `onEnter` |
| `HighScores` | `c(II)V` | `keyPressed` |
| `HighScores` | `d()V` | `onSelect` |
| `HighScores` | `d(II)V` | `keyRepeated` |
| `HighScores` | `e()V` | `buildScreen` |
| `HighScores` | `e(II)V` | `update` |
| `HighScores` | `f()V` | `dispose` |
| `HighScores` | `g()V` | `showTables` |
| `HighScores` | `h()V` | `save` |
| `MenuState` | `a()V` | `applyPendingStateChange` |
| `MenuState` | `a()[I` | `getPalette` |
| `MenuState` | `a(I)I` | `readMenuData` |
| `MenuState` | `a(I)V` | `leaveSubState` |
| `MenuState` | `a(II)V` | `setExternalPage` |
| `MenuState` | `a(Ljavax/microedition/lcdui/Command;)V` | `commandAction` |
| `MenuState` | `a(Ljavax/microedition/lcdui/Graphics;Z)V` | `paint` |
| `MenuState` | `b()V` | `buildPage` |
| `MenuState` | `b(I)V` | `openPage` |
| `MenuState` | `b(II)V` | `keyReleased` |
| `MenuState` | `c()V` | `onEnter` |
| `MenuState` | `c(I)V` | `runItemActions` |
| `MenuState` | `c(II)V` | `keyPressed` |
| `MenuState` | `d(II)V` | `keyRepeated` |
| `MenuState` | `e(II)V` | `update` |
| `MidiSoundPlayer` | `a()V` | `stopCurrent` |
| `MidiSoundPlayer` | `a(I)V` | `preload` |
| `MidiSoundPlayer` | `a(II)V` | `play` |
| `MidiSoundPlayer` | `a(Z)V` | `setEnabled` |
| `MidiSoundPlayer` | `b()V` | `closePlayer` |
| `MidiSoundPlayer` | `b(II)V` | `startPlayer` |
| `MidiSoundPlayer` | `c()V` | `stopAll` |
| `MidiSoundPlayer` | `d()V` | `stopBackground` |
| `Missions` | `a()I` | `getScore` |
| `Missions` | `a()Ljava/lang/String;` | `buildSummaryText` |
| `Missions` | `a()V` | `checkObjectives` |
| `Missions` | `a()Z` | `isCompleted` |
| `Missions` | `a(I)Ljava/lang/String;` | `getHudMessage` |
| `Missions` | `a(I)V` | `completeObjective` |
| `Missions` | `a(Ljava/lang/String;I)V` | `showHudMessage` |
| `Missions` | `a([BLHighScoreService;)V` | `init` |
| `Missions` | `b()I` | — (`m_h_8`) |
| `Missions` | `b()V` | `resetRun` |
| `Missions` | `b(I)V` | `update` |
| `Missions` | `c()I` | — (`m_h_11`) |
| `Missions` | `c()V` | `onActionFinished` |
| `Missions` | `c(I)V` | `onPlayerAction` |
| `Missions` | `d()I` | `getComboScore` |
| `Missions` | `d()V` | — (`m_h_15`) |
| `Missions` | `d(I)V` | `startMission` |
| `Missions` | `e()I` | `getComboMeter` |
| `Missions` | `e()V` | `resetCombo` |
| `Missions` | `e(I)V` | — (`m_h_19`) |
| `Missions` | `f()V` | `bankCombo` |
| `Missions` | `g()V` | `buildObjectiveTexts` |
| `PlatformFactory` | `a()LHighScoreService;` | `createHighScores` |
| `PlatformFactory` | `a()LSoundPlayer;` | `createSoundPlayer` |
| `PlatformFactory` | `a()LScreen;` | `createScreen` |
| `Player` | `a()Lcom/mascotcapsule/micro3d/v3/AffineTrans;` | `getTransform` |
| `Player` | `a()LVec3f;` | `getVelocity` |
| `Player` | `a()V` | `releaseGrab` |
| `Player` | `a(F)V` | `updateCrash` |
| `Player` | `a(IF)V` | `updateRailBalance` |
| `Player` | `a(II)V` | `keyPressed` |
| `Player` | `a(LVec3f;)V` | `launch` |
| `Player` | `a(LVec3f;LVec3f;)V` | — (`m_n_7`) |
| `Player` | `a(Z)V` | `updateGrab` |
| `Player` | `a([I[F)V` | `followGround` |
| `Player` | `b()I` | `getState` |
| `Player` | `b()Lcom/mascotcapsule/micro3d/v3/AffineTrans;` | `getSecondaryTransform` |
| `Player` | `b()V` | `finishTrick` |
| `Player` | `b(F)V` | `updateAnimation` |
| `Player` | `b(I)V` | `setAnimation` |
| `Player` | `b(II)V` | `keyReleased` |
| `Player` | `b([I)V` | `hitObstacle` |
| `Player` | `b([I[F)V` | `snapToGround` |
| `Player` | `c()I` | `getRailBalance` |
| `Player` | `c()V` | `celebrateTutorial` |
| `Player` | `c(F)V` | `updateRideLean` |
| `Player` | `c(I)V` | `startTrick` |
| `Player` | `c([I)V` | `setSecondaryPosition` |
| `Player` | `d()V` | `celebrate` |
| `Player` | `d(F)V` | `update` |
| `Player` | `d(I)V` | `setSteer` |
| `Player` | `e()V` | `restoreSnapshot` |
| `Player` | `e(F)V` | `updateRailLean` |
| `Player` | `e(I)V` | `enterRail` |
| `Player` | `f()V` | `addBoost` |
| `Player` | `f(F)V` | `updateHelicopter` |
| `Player` | `g()V` | `leaveGround` |
| `Player` | `g(F)V` | `updateFinished` |
| `Player` | `h()V` | `removeNormalVelocity` |
| `Player` | `h(F)V` | `updateBackFlip` |
| `Player` | `i()V` | `loadModels` |
| `Player` | `i(F)V` | `updateOrientation` |
| `Player` | `j()V` | — (`m_n_37`) |
| `Player` | `j(F)V` | `steer` |
| `Player` | `k()V` | `crash` |
| `Player` | `k(F)V` | `brake` |
| `Player` | `l()V` | `jump` |
| `Player` | `m()V` | `saveSnapshot` |
| `Player` | `n()V` | `fillBoost` |
| `Player` | `o()V` | `clampSpeed` |
| `Player` | `p()V` | `showDefeat` |
| `Player` | `q()V` | `touchGround` |
| `Player` | `r()V` | `releaseAllInput` |
| `Rail` | `a([ILVec3f;)V` | `projectOnto` |
| `Resources` | `a()I` | `deviceLanguageIndex` |
| `Resources` | `a()V` | `init` |
| `Resources` | `a()[Ljava/lang/String;` | `languageNames` |
| `Resources` | `a(I)Ljava/lang/String;` | `getString` |
| `Resources` | `a(I)V` | `setLanguage` |
| `Resources` | `a(ILjava/lang/String;)I` | `sizeOf` |
| `Resources` | `a(ILjava/lang/String;)Ljava/io/DataInputStream;` | `openStream` |
| `Resources` | `a(ILjava/lang/String;)Ljavax/microedition/lcdui/Image;` | `loadImage` |
| `Resources` | `a(ILjava/lang/String;)[B` | `loadBytes` |
| `Resources` | `a(I[Ljava/lang/String;)Ljava/lang/String;` | `getStringWithArgs` |
| `Resources` | `a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;` | `replaceFirst` |
| `Resources` | `b()V` | `close` |
| `Screen` | `a(I)V` | `setSoftKeyColor` |
| `Screen` | `a(LGameMIDlet;)V` | `setMidlet` |
| `Screen` | `a(Ljavax/microedition/lcdui/Command;)V` | `removeSoftKey` |
| `Screen` | `a(Ljavax/microedition/lcdui/Command;Ljavax/microedition/lcdui/Image;)V` | `addSoftKey` |
| `Screen` | `a(Z)V` | `setVisible` |
| `ScreenCanvas` | `a(I)V` | `setSoftKeyColor` |
| `ScreenCanvas` | `a(LGameMIDlet;)V` | `setMidlet` |
| `ScreenCanvas` | `a(Ljavax/microedition/lcdui/Command;)V` | `removeSoftKey` |
| `ScreenCanvas` | `a(Ljavax/microedition/lcdui/Command;Ljavax/microedition/lcdui/Image;)V` | `addSoftKey` |
| `ScreenCanvas` | `a(Ljavax/microedition/lcdui/Graphics;)V` | `paintSoftKeys` |
| `ScreenCanvas` | `a(Z)V` | `setVisible` |
| `Settings` | `a()I` | `getAppState` |
| `Settings` | `a()V` | `load` |
| `Settings` | `a(I)I` | `getFlag` |
| `Settings` | `a(I)V` | `setAppState` |
| `Settings` | `a(II)V` | `setPersistent` |
| `Settings` | `a(I[[I)I` | `indexOfKey` |
| `Settings` | `a(Ljava/lang/String;I)Ljava/io/DataInputStream;` | `openRecordForRead` |
| `Settings` | `a(Ljava/lang/String;I)Ljava/io/DataOutputStream;` | `openRecordForWrite` |
| `Settings` | `b()V` | `closeRecord` |
| `Settings` | `b(I)I` | `getPersistent` |
| `Settings` | `b(II)V` | `setFlag` |
| `Settings` | `c()V` | `flushRecord` |
| `SoundPlayer` | `a(I)V` | `preload` |
| `SoundPlayer` | `a(II)V` | `play` |
| `SoundPlayer` | `a(Z)V` | `setEnabled` |
| `SoundPlayer` | `c()V` | `stopAll` |
| `TerrainMesh` | `a()V` | `computePlanes` |
| `TerrainMesh` | `a(II)I` | `gridCell` |
| `TerrainMesh` | `a(I[I[F)I` | `sampleSurface` |
| `TerrainMesh` | `a([I)I` | `findTriangle` |
| `TerrainMesh` | `b()V` | `readGrid` |
| `TerrainMesh` | `c()V` | `load` |
| `TerrainMesh` | `d()V` | `readGeometry` |
| `TrackObject` | `a(I)I` | — (`m_v_0`) |
| `TrackObject` | `a(Ljava/io/DataInputStream;)V` | `read` |
| `TrackSection` | `a(Ljava/io/DataInputStream;)V` | `read` |
| `Ui` | `a()V` | `close` |
| `Ui` | `a()Z` | `isAtEnd` |
| `Ui` | `a(I)V` | `scroll` |
| `Ui` | `a(IIIIII)V` | — (`m_q_3`) |
| `Ui` | `a(IIIIIII)V` | `openTextBox` |
| `Ui` | `a(ILjavax/microedition/lcdui/Image;IIIIII)V` | `openList` |
| `Ui` | `a(ILjavax/microedition/lcdui/Image;Ljava/lang/String;I)V` | `setListItem` |
| `Ui` | `a(Ljava/lang/String;)V` | `setText` |
| `Ui` | `a(Ljava/lang/String;IILjavax/microedition/lcdui/Font;)[[Ljava/lang/String;` | `wrapTextPages` |
| `Ui` | `a(Ljava/lang/String;ILjavax/microedition/lcdui/Font;)[Ljava/lang/String;` | `wrapText` |
| `Ui` | `a(Ljavax/microedition/lcdui/Graphics;)V` | `paintBackground` |
| `Ui` | `a(Ljavax/microedition/lcdui/Graphics;IIZ)V` | `paintArrowDown` |
| `Ui` | `a(Ljavax/microedition/lcdui/Graphics;Z)V` | `paintTextLines` |
| `Ui` | `a(Ljavax/microedition/lcdui/Image;I)V` | — (`m_q_13`) |
| `Ui` | `a(Ljavax/microedition/lcdui/Image;IIIIII)V` | `openTextPage` |
| `Ui` | `a([I)V` | `init` |
| `Ui` | `b()V` | `reset` |
| `Ui` | `b(Ljavax/microedition/lcdui/Graphics;)V` | `paintList` |
| `Ui` | `b(Ljavax/microedition/lcdui/Graphics;IIZ)V` | `paintArrowUp` |
| `Ui` | `c(Ljavax/microedition/lcdui/Graphics;)V` | `paint` |
| `Ui` | `d(Ljavax/microedition/lcdui/Graphics;)V` | `paintTextPage` |
| `Ui` | `e(Ljavax/microedition/lcdui/Graphics;)V` | `paintTextBox` |
| `Vec3f` | `a()F` | `length` |
| `Vec3f` | `a()V` | `normalize` |
| `Vec3f` | `a(F)V` | `scale` |
| `Vec3f` | `a(FFF)V` | `set` |
| `Vec3f` | `a(LVec3f;)F` | `dot` |
| `Vec3f` | `a(LVec3f;)V` | `add` |
| `Vec3f` | `b()V` | `normalizeCoarse` |
| `Vec3f` | `b(LVec3f;)V` | `copyFrom` |
| `Vec3f` | `c(LVec3f;)V` | `sub` |
| `Vec3f` | `d(LVec3f;)V` | `cross` |
| `World` | `a()I` | `loadStepCount` |
| `World` | `a()LPlayer;` | `getPlayer` |
| `World` | `a()V` | `resetLevel` |
| `World` | `a()Z` | `reachedFinish` |
| `World` | `a(F)F` | `acosApprox` |
| `World` | `a(FLVec3f;)F` | `skyOffset` |
| `World` | `a(I)I` | `randomBits` |
| `World` | `a(I)V` | `updateMenuScene` |
| `World` | `a(ILjava/io/DataInputStream;)V` | `readLevelChunk` |
| `World` | `a(Lcom/mascotcapsule/micro3d/v3/AffineTrans;)V` | `paintParticles` |
| `World` | `a(LCamera;LEntity;)I` | `nearestPathPoint` |
| `World` | `a(LCamera;LEntity;I)I` | `updateChaseCamera` |
| `World` | `a(LEntity;)I` | `nearestSection` |
| `World` | `a(LEntity;I)I` | `nearestSectionAround` |
| `World` | `a(Ljava/io/DataInputStream;)V` | `readFigures` |
| `World` | `a(Ljavax/microedition/lcdui/Graphics;)V` | `paintSky` |
| `World` | `a(LVec3f;LVec3f;)V` | — (`m_l_16`) |
| `World` | `b()V` | `respawnPlayer` |
| `World` | `b(I)V` | `update` |
| `World` | `b(Ljavax/microedition/lcdui/Graphics;)V` | `paint` |
| `World` | `c()V` | `initParticles` |
| `World` | `c(I)V` | `selectCamera` |
| `World` | `c(Ljavax/microedition/lcdui/Graphics;)V` | `paintMenuScene` |
| `World` | `d(I)V` | `placePlayerAt` |
| `World` | `e(I)V` | `loadStep` |
| `World` | `f(I)V` | — (`m_l_25`) |

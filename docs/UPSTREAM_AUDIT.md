# Upstream Source Audit

Audited public upstream repository: https://github.com/DANG-PH/ngoc-rong-online
Audited branch: `master`

## Repository shape observed
- 2,469 tracked tree entries at audit time.
- 131 Java source files under `core/src/main/java/com/dang/dragonboy/`.
- 2,279 files under `assets/`.
- Existing Gradle modules: `core`, `lwjgl3`, `html`, and `android`.
- Android application module uses Java 17, compile/target SDK 35, min SDK 21, and packages LibGDX native libraries for ARM and x86 ABIs.
- Upstream contains `Android-Port.md`, a detailed technical diary describing the Android module creation, touch controls, desktop assumptions, and real-device bug fixes. This means Android support is not merely a theoretical Gradle module; the upstream author documents a completed Android port effort.

## Offline blockers found in source
- `he_thong/Main.java` enters `ManHinhKhoiDong`, reads a saved username/token, and calls `ApiService.getProfile(token)` at startup.
- `network/ApiService.java` reads the API base URL from `AppConfig` and performs remote HTTP calls for authentication/profile/game data.
- `websocket/GameSocket.java` opens a Socket.IO connection using configured server URLs and token/session data; it also reconnects and calls the remote `/game/play` endpoint.
- `du_lieu/LocalStorage.java` persists only the last username and access token in a local JSON file. It is not a complete offline character-save system.
- `du_lieu/DuLieuNguoiChoi.java` loads key player data and currency from `State_Management.getUserResponse()`; it includes inventory and equipment state but also calls network save methods in the broader class.
- `nhan_vat/NhanVat.java` contains default starter stats and equipment/costume fields, but actual game data is initialized through the player data model. Directly changing field defaults alone would not reliably apply the requested buffs.

## Implementation implications
1. Keep the existing LibGDX Android port and mobile controls; do not rebuild Android support from scratch.
2. Add a dedicated offline game mode before startup attempts profile/login/API calls.
3. Implement a local player profile/save model that owns character stats, currencies, inventory, equipment, map/progression and save version.
4. Route API/WebSocket calls through an explicit online-mode boundary; offline mode must not start sockets, retry loops, login, or remote saves.
5. Apply the starter profile to a genuinely new save only; preserve an existing local save.
6. Use safe currency semantics (an explicit unlimited flag or checked arithmetic), not `Long.MAX_VALUE` blindly in every calculation.
7. Wire combat stats into the actual damage, healing, lifesteal, XP and mitigation formulas; test each path.
8. Map the costume and 9-star cloth set to valid upstream item IDs and actual assets after inspecting item data. Do not invent item IDs.

## Build baseline
A GitHub Actions workflow in this repository checks out the upstream source, supplies only the upstream example placeholder config (no credentials), and runs `:android:assembleDebug`. A successful baseline build proves only that the upstream Android client compiles; it does not prove offline functionality or the solo buffs.


## Android compatibility patch (2026-12-22)

The first runtime-oriented source patch is stored at `patches/core/src/main/java/com/dang/dragonboy/he_thong/Main.java` and is overlaid onto the upstream checkout by GitHub Actions before compilation.

- Removed the startup call to `savePid()` and the helper that used `java.nio.file` and `ProcessHandle.current()`.
- The upstream Android module declares minSdk 21. The PID helper relies on Java APIs that are not available across that minimum Android API level (notably `ProcessHandle`, and `java.nio.file` is not available on older Android releases). Calling it unconditionally from `Main.create()` risks a startup crash on supported older devices.
- This patch only removes a development-only PID file side effect. It does not implement offline login, local progression, or buff application.
- The updated workflow copies the patch into the upstream checkout and builds the patched APK. A successful compile confirms patch integration at compile time only; device startup still needs testing.

## Offline architecture blockers confirmed in source

- `Main.create()` restores only username/token and immediately calls `ApiService.getProfile(token)`; without a successful profile response, it never populates `State_Management.userResponse`.
- `DuLieuNguoiChoi` constructor reads identity, currencies and related state from `State_Management.getUserResponse()`, so a valid local `UserResponse` and a deliberate offline initialization path are prerequisites.
- `Main.dispose()` currently performs remote item and player saves. Offline mode must branch before these calls and persist the complete player state locally instead.
- `ManHinhKhoiDong.checkUpdate()` makes a network request, but has an 8-second transition timeout; this is not the primary offline blocker. Login/profile and gameplay state are.

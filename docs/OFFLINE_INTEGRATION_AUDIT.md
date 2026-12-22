# Offline integration audit — 2026-12-22

## Verified upstream startup path

The upstream Android debug build succeeds, but the client is not an offline game.

- `Main.create()` displays `ManHinhKhoiDong`, then reads `LocalStorage.loadLastUser()`.
- If a saved user exists, startup calls `ApiService.getProfile(token)`. A missing network response does not create a local player; the client only logs that login must be retried.
- `ManHinhKhoiDong.show()` starts `checkUpdate()` on a background thread. This is an update check and must be separately gated in an offline build.
- `State_Management` stores a `UserResponse`; multiple gameplay constructors depend on it being non-null.
- `DuLieuNguoiChoi` constructor reads currency and identity from `State_Management.getUserResponse()`, not solely from its constructor arguments.
- `DuLieuNguoiChoi` periodically builds a `UserResponse` and calls remote save methods. Its persistence path is not an offline save system.
- `GameSocket.connect(token)` creates Socket.IO connections and then connects the Go game socket. Reconnect is controlled separately.
- `Main.dispose()` calls remote save logic and disconnects sockets. Offline mode must bypass the remote save path, not merely skip login.

## Player data and buff integration risks

The DTO `UserResponse` currently contains identity, currency, position, map, planet, character, disciple and web-item fields. It does not define a complete standalone local-save schema for equipment, stats, inventory and progression.

The `NhanVat` class contains gameplay stat fields, but its constructor reads coordinates from `State_Management.getUserResponse()`. `DuLieuNguoiChoi` also reads the global user response during construction. Therefore, simply setting default fields or creating a JSON buff profile does not apply the requested buffs to the live player.

The current solo profile config is a specification only. It is not yet connected to the player construction, combat calculations, XP award path, damage mitigation, lifesteal, or item/equipment loading.

## Required implementation order

1. Add an explicit offline/solo runtime mode before any login, profile, update-check or socket initialization.
2. Create a versioned local save DTO with identity, map/position, currency, stats, inventory, equipment, skills, disciple and progression.
3. Initialize the global `UserResponse` compatibility object before constructing existing gameplay objects, then refactor constructors away from server-only assumptions.
4. Route all save operations to atomic local persistence in solo mode; guard every socket connect/reconnect/trade/chat action.
5. Apply the buff profile exactly once to a new solo save and preserve it on subsequent loads.
6. Resolve actual asset/item identifiers for the costume and 9-star cloth set; verify their texture paths and stat schema.
7. Wire lifesteal, 500% experience, 50% armor and damage/HP/KI to the actual combat and progression formulas.
8. Build and test on Android in airplane mode: cold start, create/load save, enter map, move, fight, gain XP, collect/drop items, equip gear, quit/relaunch and verify persistence.

## Current verified status

- Upstream Android debug APK compilation: passed in GitHub Actions.
- Artifact upload: passed.
- Offline boot: not implemented or tested.
- Local gameplay save: not implemented or tested.
- Requested buffs and gear: configuration exists, but not wired into live gameplay.
- On-device test: not performed.

Do not describe the upstream baseline APK as the completed solo game.

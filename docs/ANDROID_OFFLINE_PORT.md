# Android Offline Port Plan

## Non-negotiable behavior
- Playable without login, remote API, WebSocket, or game server.
- Persist character, inventory, progression, and settings locally.
- New saves receive the profile in `config/solo_profile.json`.
- Existing saves must not be overwritten when the profile is applied.
- Missing or broken optional content must not crash the base game.

## Upstream assessment
The selected upstream project is Java + LibGDX and contains an Android Gradle module. Its documented architecture depends on a NestJS API gateway, a Go real-time game service, and MySQL. Its README describes a multiplayer game, not an offline single-player release.

## Porting sequence
1. Import the complete upstream client and preserve MIT copyright/license notices.
2. Build the unmodified Android target first to establish a baseline.
3. Trace login, API, WebSocket, persistence, map loading, combat, inventory, and NPC dependencies.
4. Replace account/server persistence with local save storage.
5. Disable multiplayer-only flows without suppressing core game errors.
6. Apply the solo starter profile once to new characters and on load where appropriate.
7. Verify combat calculations, lifesteal, XP multiplier, armor, currency handling, and equipment stats.
8. Build debug and release APKs; test install, cold start, offline launch, save/load, map transitions, combat, and restart persistence.

## Current blocker
The upstream source archive could not be downloaded into the build workspace in this session. GitHub API inspection is available, but it is not a substitute for importing the complete source tree. Therefore no APK build or runtime test is claimed yet.

# Test Plan and Acceptance Criteria

This checklist separates verified repository setup from unverified game behavior.

## Repository/config checks
- [x] Solo profile committed to GitHub.
- [x] JSON Schema committed.
- [ ] Validate profile against schema in CI.
- [ ] Profile values wired into actual character creation and load paths.

## Android baseline
- [ ] Upstream source checked out by CI.
- [ ] `:android:assembleDebug` succeeds.
- [ ] APK installs on Android 5.0+ (API 21+) and starts without crashing.

## Offline conversion
- [ ] Fresh install starts without network access.
- [ ] Login, account registration, remote API and WebSocket are not required.
- [ ] Character save/load works across force-stop and restart.
- [ ] Currency values do not overflow and remain unlimited through purchases.
- [ ] Combat, NPC interaction, map changes and enemy spawning work offline.

## Buff verification
- [ ] Attack = 250,000.
- [ ] HP = 1,000,000 and KI = 1,000,000.
- [ ] Lifesteal = 100%.
- [ ] Experience multiplier = 500%.
- [ ] Armor = 50%.
- [ ] Gold, green gems and red gems are unlimited.
- [ ] Costume and 9-star cloth set are present and visible.
- [ ] Buffs persist after saving, closing and reopening the game.

Do not mark an item complete until it has been exercised in a build or runtime test.

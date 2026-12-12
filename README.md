# AINOTE 2 Side Tab

A compact, monochrome Android launcher panel designed for the AINOTE 2 e-ink tablet. Requires Android 13 or newer.

- All Apps, three pinned apps, and the tablet's default Home screen.
- Five Favorites above the five most recent apps.
- A fifteen-app grid that scrolls inside the same fixed-size card, with Back navigation.
- Dark backgrounds, larger text, and no slide/fade transitions.
- No notification-reading feature or notification-access request.

Tap an empty slot to choose an installed app. Hold a chosen app to replace or remove it. The draggable edge tab keeps the panel within reach.

## Interface preview

Rendered from the current app with example app selections.

| Launcher | All Apps |
| --- | --- |
| ![Launcher with three pinned apps, Favorites and Recent Apps](docs/images/launcher.png) | ![All Apps showing fifteen apps with Back navigation](docs/images/all-apps.png) |

## Build

Install JDK 17, Python 3, zsh, zip, Android SDK platform 36 and Android build-tools 36.0.0. Set `ANDROID_SDK_ROOT` and `JAVA_HOME` if they are not already configured.

```sh
./build.sh
```

Output: `release/SideTab-AINOTE2.apk`.

By default, the build generates a local debug key in ignored `.local/`. To update an existing installation, use its original signing key through `SIDE_TAB_KEYSTORE`, `SIDE_TAB_KEY_ALIAS`, `SIDE_TAB_STORE_PASSWORD`, and `SIDE_TAB_KEY_PASSWORD`. Signing keys are never stored in Git.

## Use

Install the APK, open Side Tab AINOTE 2, allow Display over other apps and start the tab. Optional Usage Access supplies recent apps. Optional Accessibility supplies the lock-screen handle; normal device unlocking is still required. Android's own foreground-service indicator is separate from notification-reading access.

## Checks

```sh
./tests/run.sh
./build.sh
./checks/build.sh
```

The instrumentation checks are intended for a dedicated Android emulator and exercise app choices and navigation. Build and install the app and `checks/CardFlowCheck.apk` on that emulator, then run `LauncherCheck` and `LauncherSlotsCheck` under the `dev.vlad.ainote2sidetab.tests` package.

Verified on Android 15 in portrait and landscape: fixed card bounds, fifteen visible apps, scrolling, Back, independent slots, upgrade preference keys, recreation, default Home navigation and absence of a notification listener. Physical e-ink panel refresh and manufacturer battery policies may differ.

Personal wallpapers, device backups, notification history, private device screenshots and signing keys are excluded from this repository.

## License

Copyright (C) 2026 Vladimyr Merci. Licensed under the GNU General Public License v3.0 (GPL-3.0-only). See [LICENSE](LICENSE).

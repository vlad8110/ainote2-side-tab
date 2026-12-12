# AINOTE 2 Side Tab

A compact, monochrome Android launcher panel designed for the AINOTE 2 e-ink tablet. Requires Android 13 or newer.

- All Apps, three pinned apps, and the tablet's default Home screen.
- Five Favorites above the five most recent apps.
- A fifteen-app grid that scrolls inside the same fixed-size card, with Back navigation.
- White background by default, black text and icons, larger text, and no slide/fade transitions.
- An optional black background with an e-ink ghosting warning in the setup screen.
- No notification-reading feature or notification-access request.

Tap an empty slot to choose an installed app. Hold a chosen app to replace or remove it. The draggable edge tab keeps the panel within reach.

## Interface preview

Side Tab running on the AINOTE 2 tablet with the optional dark background. New installations default to white.

![Side Tab AINOTE 2 on the tablet, showing All Apps, pinned apps, Home, Favorites and Recent Apps](docs/images/ainote2-tablet.png)

## Build

Install JDK 17, Python 3, zsh, zip, Android SDK platform 36 and Android build-tools 36.0.0. Set `ANDROID_SDK_ROOT` and `JAVA_HOME` if they are not already configured.

```sh
./build.sh
```

Output: `release/SideTab-AINOTE2.apk`.

By default, the build generates a local debug key in ignored `.local/`. To update an existing installation, use its original signing key through `SIDE_TAB_KEYSTORE`, `SIDE_TAB_KEY_ALIAS`, `SIDE_TAB_STORE_PASSWORD`, and `SIDE_TAB_KEY_PASSWORD`. Signing keys are never stored in Git.

## Use

Install the APK, open Side Tab AINOTE 2, allow Display over other apps and start the tab. Optional Usage Access supplies recent apps. Optional Accessibility supplies the lock-screen handle; normal device unlocking is still required. Android's own foreground-service indicator is separate from notification-reading access.

### Appearance

Before starting the tab, choose **White background (recommended)** or **Black background** on the app's setup screen. White is the default, including when updating from an older version that had no theme setting. Your selection is saved and applies to the launcher, All Apps, app chooser and setup screen. Both themes use contrasting text, monochrome icons and a visible card border.

Black backgrounds can leave ghosting or artifacts on e-ink screens. You may need to refresh the display after using the tab. White does not guarantee that the physical display will never need a refresh.

### AINOTE 2 per-app overlay settings

Granting **Display over other apps** to Side Tab may not be enough on the AINOTE 2. The tablet also has per-app controls for whether the floating tab can appear over an app. Some apps default to **Not allowed**, even after Side Tab's main overlay permission has been enabled.

1. Open the tablet's **Settings** and find its draw-over/overlay controls for individual apps.
2. Check each app where you want the tab to remain available.
3. Change **Not allowed** to **Allowed** for each supported app. Repeat this check for newly installed apps if the tab disappears when you open them.

The wording and location of these controls can vary with the tablet's firmware.

### Built-in Files app

On the reported AINOTE 2 setup, the built-in **Files** app blocks the floating tab and does not offer a working option to allow it. The tab will not be visible while that app is open.

Use an alternative file manager that allows overlays instead. Enable its per-app overlay setting if needed, then pin that file manager or add it to Favorites so you can open it directly instead of the built-in Files app.

## Checks

```sh
./tests/run.sh
./build.sh
./checks/build.sh
```

The instrumentation checks are intended for a dedicated Android emulator and exercise app choices and navigation. Build and install the app and `checks/CardFlowCheck.apk` on that emulator, then run `ThemeCheck`, `LauncherCheck` and `LauncherSlotsCheck` under the `dev.vlad.ainote2sidetab.tests` package.

Verified on Android 15 in portrait and landscape: fixed card bounds, fifteen visible apps, scrolling, Back, independent slots, upgrade preference keys, recreation, default Home navigation and absence of a notification listener. Physical e-ink panel refresh and manufacturer battery policies may differ.

Personal wallpapers, device backups, notification history, private device screenshots and signing keys are excluded from this repository.

## License

Copyright (C) 2026 Vladimyr Merci. Licensed under the GNU General Public License v3.0 (GPL-3.0-only). See [LICENSE](LICENSE).

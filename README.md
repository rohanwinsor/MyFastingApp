# MyFastingApp

MyFastingApp is a fully offline, GPLv3 Android fasting tracker. It has no accounts, no ads, no analytics, no cloud sync, no proprietary SDKs, and no network permission.

[<img src="https://f-droid.org/badge/get-it-on.png" alt="Get it on F-Droid" height="80">](https://f-droid.org/packages/org.myfastingapp.app/)

From 1.0.2, F-Droid builds MyFastingApp from source and signs it with F-Droid's own key.

> **Upgrading from 1.0.1:** the key that signed 1.0.0 and 1.0.1 was lost, so 1.0.2 and later cannot install over 1.0.1. 1.0.1 keeps working, so updating is optional. To update without losing data: open **Settings → Export** in the app, uninstall MyFastingApp, install the new version, then use **Settings → Import**.

## Screenshots

<p>
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/1.png" alt="Timer" width="180">
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/2.png" alt="Trends" width="180">
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/3.png" alt="History" width="180">
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/4.png" alt="Fasts" width="180">
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/5.png" alt="Settings" width="180">
</p>

## Features

- Active fasting timer with built-in plans: 13:11, 16:8, 18:6, 20:4, OMAD, 24h, and custom duration.
- One active fast at a time, editable start/end times, editable history, streaks, totals, average duration, and longest fast.
- Evidence-based fasting phase labels shown on the main timer, with short text and phase-specific colors. Past 24 hours the label only says you are past your target once your own target is reached.
- Local weight logging, target weight, kg/lb setting, trend graph, and simple on-device projection.
- Week, month, and year trend views for fasting and weight.
- Home-screen widget with idle and active states, progress ring, and start/end/open controls.
- Low-power local status notification while fasting plus milestone notifications at 25%, 50%, 75%, 90%, 95%, and 100%.
- Local JSON backup import/export and CSV session export through Android's Storage Access Framework.

## Build

Install JDK 17 or newer (JDK 21 also works) and Android SDK Platform 36 with Build-Tools 36.0.0. Android Studio can provide both. If you use the command-line SDK instead, point Gradle at it with `sdk.dir` in an ignored `local.properties` file. From the repository root:

```powershell
.\gradlew.bat check assembleDebug assembleRelease bundleRelease
.\gradlew.bat connectedDebugAndroidTest
```

Current release outputs:

- Debug APK: `app/build/outputs/apk/debug/app-debug.apk`
- Release APK: `app/build/outputs/apk/release/app-release-unsigned.apk`
- Release bundle: `app/build/outputs/bundle/release/app-release.aab`

The release build enables code minification and resource shrinking. It is unsigned by default; F-Droid signs the published APK. For a local signed build you can still provide an ignored `keystore.properties` (with `storeFile`, `storePassword`, `keyAlias`, `keyPassword`), but such an APK will not update an F-Droid install.

## Store Listing

The F-Droid listing text, changelogs, icon, and screenshots live in `fastlane/metadata/android/en-US/`. F-Droid reads them from the latest tagged release, so changes there appear after the next release.

## Offline And Privacy Guarantees

The manifest intentionally omits `INTERNET` and `ACCESS_NETWORK_STATE`. App data stays in the local Room database and DataStore preferences unless the user explicitly exports a backup.

The only declared app permissions are local notification support and reboot handling for local reminders/widget refresh. MyFastingApp does not use Google Play Services, Firebase, analytics, crash reporting, ads, remote config, or health/cloud integrations.

## Project Docs

- `docs/APP_REFERENCE.md` explains architecture, data model, backup format, notifications, widget behavior, and release invariants.
- `docs/TEST_REPORT.md` records the current release-hardening test pass and screenshot walkthrough.
- `docs/RELEASE_CHECKLIST.md` documents the F-Droid release flow.

## License

GPL-3.0-only. See `LICENSE`.

# MyFastingApp F-Droid Release Checklist

MyFastingApp is distributed through F-Droid. From 1.0.2, F-Droid builds each
release from source and signs it with F-Droid's own key. There is no
developer signing key to keep, and no APK needs to be uploaded.

## Before Tagging

Run from the repository root:

```powershell
.\gradlew.bat check lint assembleRelease --stacktrace
```

Confirm:

- `versionName` and `versionCode` increased.
- Fastlane metadata and the matching changelog
  (`fastlane/metadata/android/en-US/changelogs/<versionCode>.txt`, at most 500
  characters) are current.
- The manifest has no `INTERNET` or `ACCESS_NETWORK_STATE` permission.
- The APK signing block contains no opaque Google Play dependency metadata.
- The working tree is clean and the release commit is pushed.

## Publish

1. Tag the exact release commit as `v<versionName>` and push the tag.
2. Optionally create a matching GitHub release with the changelog text. Do not
   attach an APK: F-Droid's APK is the published build.

F-Droid's update bot watches tags (`UpdateCheckMode: Tags`,
`AutoUpdateMode: Version`) and adds the new build entry to fdroiddata. If a
release has not appeared about a week after tagging, open an fdroiddata merge
request that adds only the new `Builds` entry.

## F-Droid Metadata

The fdroiddata entry (`metadata/org.myfastingapp.app.yml`) must not contain
`Binaries` or `AllowedAPKSigningKeys`. Each `Builds` entry must use the full
source commit hash, not a tag or branch. Leave `Categories` as they are
(`Habit Tracker`, `Sports & Health`); they were agreed during review. After
editing metadata, run:

```powershell
fdroid rewritemeta org.myfastingapp.app
fdroid lint org.myfastingapp.app
```

## Signing History

1.0.0 and 1.0.1 were reproducible builds published with the developer's
signature:

- Owner: `CN=MyFastingApp Upload, O=MyFastingApp, C=US`
- SHA-256: `c2dc03fb3f5b1993a0eb986c9b9f5bbdc1bf2ed125e15aa0f18d9286b327e403`

That key was lost in 2026. The 1.0.1 build entry is disabled
(`disable: developer signing key lost`), and 1.0.2 onward is signed by F-Droid.
Users upgrading from 1.0.1 must export a backup, uninstall, reinstall, and
import; the 1.0.2 changelog explains this.

If developer signing is ever brought back, keep at least two encrypted backups
of the new key in separate locations and the passwords in a password manager.

## Release Notes

Version 1.0.2:

- First release signed by F-Droid instead of the lost developer key. It cannot
  install over 1.0.1; users export, reinstall, and import.
- Extended fasts say "Past your target" only once the fast's own target is
  reached; before that they say "Over a day in." (#2)
- Adds the F-Droid listing icon and phone screenshots under
  `fastlane/metadata/android/en-US/images/` (#1).

Version 1.0.1:

- Stops the visible timer when the app is backgrounded.
- Removes ten-minute background polling and continuous background chronometers.
- Keeps milestone alerts while making phase refreshes non-waking.
- Reduces duplicate widget rendering work.

## References

- F-Droid build metadata: https://f-droid.org/docs/Build_Metadata_Reference/
- F-Droid reproducible builds: https://f-droid.org/docs/Reproducible_Builds/
- Android app signing: https://developer.android.com/studio/publish/app-signing

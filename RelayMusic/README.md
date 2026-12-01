# Relay Music

Relay Music is a redesign of Echo Music for Android. The home screen surfaces Search, music recognition and Library next to the existing recommendations and category filters. Relay adds a teal light and dark theme, Plus Jakarta Sans, updated navigation indicators and a waveform launcher icon.

The source is based on [Echo Music revision 09570f0](https://github.com/EchoMusicApp/Echo-Music/tree/09570f0cf638fd732d122b63c6683ef261b6f99b), recorded in the supplied APK's build metadata. Relay modifies the UI and distribution configuration as of December 1, 2026. It keeps the upstream music fetching and playback implementation, catalog, library, queue, playlists, local files, downloads, lyrics, equalizer, recognition, listening history, Spotify import, group listening and widget source. Existing player layouts and most deeper screens use the upstream layouts with Relay's theme. Third-party integrations can require credentials, accounts or services operated by others.

## Build on GitHub

1. Unpack this ZIP. Push the **contents** of the `RelayMusic` folder to the root of a GitHub repository, including the hidden `.github` directory and the Gradle wrapper files.
2. On the repository's **Actions** tab, open **Android build**. A push to `main` or `master` triggers the debug build. You can also run it manually.
3. After the workflow succeeds, download and unpack the `relay-music-android` artifact. The universal debug APK is suitable for device testing.
4. For a signed build, add repository Actions secrets named `KEYSTORE_BASE64`, `STORE_PASSWORD`, `KEY_ALIAS`, and `KEY_PASSWORD`. Encode the keystore file itself to Base64. Run **Android build** manually with **Build a signed release APK and AAB** selected. The workflow returns the signed APK and app bundle as artifacts. Publish the signed APK to GitHub Releases or use the AAB for Play Console distribution after you have verified content rights, store requirements and runtime behavior.

The release application ID is `com.relaymusic.player`. It can be changed in `app/build.gradle.kts` before you publish. The debug build uses the additional `.debug` suffix. Because it is a separate app, the original APK can coexist with it, and original app data does not migrate automatically.

To enable release checks, set the Actions repository variable `RELAY_RELEASE_REPOSITORY` to your public GitHub `owner/repository`. Attach one signed universal APK to each tagged release and increment `versionCode` and `versionName` for every update. Omit the variable to leave automatic checks off.

## Build locally

Use JDK 21, Android SDK Platform 37, Android NDK 28.2.13676358 and CMake 3.22.1. Set `ANDROID_HOME` or add the SDK path to `local.properties`. Accept Android SDK licenses.

```sh
sdkmanager --channel=3 'platforms;android-37'
sdkmanager 'ndk;28.2.13676358' 'cmake;3.22.1'
./gradlew :app:assembleUniversalGmsDebug
```

The debug APK is under `app/build/outputs/apk/universalGms/debug/`. The `universalFoss` variant is available for testing without the GMS-only integrations.

Configure your own optional Firebase project with `app/google-services.json` locally or `FIREBASE_CONFIG_BASE64` in release CI. If using Last.fm, provide `LASTFM_API_KEY` and `LASTFM_SECRET` as local Gradle inputs through `local.properties` or CI secrets. Values compiled into a client are visible to people who inspect the APK. See [upstream setup](SETUP.md) for additional integration details.

## Release verification

The supplied source and archive passed static checks. The local workspace could not download Gradle and had no Android SDK, so compilation, GitHub Actions execution and device verification are pending.

On a device, cover first launch, search-to-play, pause and seek, queue changes, playing with the screen locked, local-file playback, downloads in airplane mode, playlist edits, and the home shortcuts. Test lyrics, recognition, imports, cast and group playback on the intended network and accounts. Confirm recovery after a network drop and verify that a second signed build installs over the first using the same signing key.

## License and service rights

This project is derived from Echo Music under [GPL-3.0](LICENSE). See the [upstream README](UPSTREAM-README.md) for attribution and original project information. Distribute the applicable GPL notices and make the corresponding source available with distributed builds.

The code license grants rights to the code. Music, artwork, lyrics and third-party API access have independent terms. YouTube's developer policies limit audio separation, downloading and background playback through its API. Echo's availability does not establish permission to use its music source in a paid public app. Obtain applicable service and music rights before any public launch of a paid catalog. This repository contains no subscription billing or licensed commercial catalog.

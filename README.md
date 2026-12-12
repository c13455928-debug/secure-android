# PrivateGate

A minimal Android app that protects private local content and does not request
network or screen-capture permissions.

## Security behavior

- Enforces `FLAG_SECURE` for every app window.
- Hides app windows from overlays on Android 12+.
- Requires strong biometric authentication.
- Stores private values with AndroidX Security's `EncryptedSharedPreferences`.
- Locks and clears visible private fields when the activity leaves the foreground.
- Excludes the activity from recents and disables backup.
- Contains no internet permission, network client, service, receiver, or screen capture API.

## Build

Open the repository in Android Studio or use an Android SDK-equipped Gradle environment:

```sh
./gradlew assembleDebug
```

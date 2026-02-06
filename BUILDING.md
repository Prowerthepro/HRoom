# Building the HRoom APK

This project is a standard Android/Jetpack Compose app. To generate an APK locally, you need the Android SDK, a recent JDK (17+), and Gradle.

## Prerequisites
- **Android Studio** (recommended) or the **Android SDK** + **command line tools** installed
- **JDK 17** (Android Studio bundled JDK is fine)

## Build commands
From the repo root:

```bash
./gradlew assembleDebug
```

The debug APK will be output to:

```
app/build/outputs/apk/debug/app-debug.apk
```

For a release build:

```bash
./gradlew assembleRelease
```

> A release build will require signing configuration in `app/build.gradle.kts`.

## Why APKs are not produced in this environment
The current environment doesn’t ship with the Android SDK/command-line tools, so Gradle cannot download or invoke the Android build toolchain here. The app source and Gradle files are ready for local builds once the SDK is available.

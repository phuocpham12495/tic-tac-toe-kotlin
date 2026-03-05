# Tic Tac Toe Kotlin Android Setup Guide

## Persona: DevOps Engineer

This guide provides setup and local running instructions for the Tic Tac Toe Kotlin app.

### Prerequisites
- Android Studio (Giraffe | 2022.3.1 or newer recommended)
- Java Development Kit (JDK) 17
- Android SDK 34 (UpsideDownCake)

### Installation Steps
Due to the sheer volume of boilerplate required by Gradle, this project has been minimally scaffolded. The easiest way to run it is to **import the `tic-tac-toe-kotlin` folder directly into Android Studio**.

1. Open Android Studio -> `Open` -> Select `tic-tac-toe-kotlin`.
2. Allow Gradle Sync to complete. It will automatically download the necessary Compose UI libraries.

### CLI Compilation
Alternatively, if you possess the Android SDK command line tools and environment variables (`ANDROID_HOME`):

```bash
cd tic-tac-toe-kotlin
./gradlew assembleDebug
```
This generates an `.apk` located in `app/build/outputs/apk/debug/app-debug.apk`.

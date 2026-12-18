# SDU Connect (Android)

Campus chat for **Southern Delta University** — Kotlin Jetpack Compose UI with a Java demo store. Same student flow as the [web app](https://sdu-connect.vercel.app): onboarding, Gmail login, faculty setup, Campus / Messages / Profile.

## Download

**[sdu-connect.apk](https://github.com/empiretechlabs/sdu-connect-testapp/releases/latest/download/sdu-connect.apk)** · [All releases](https://github.com/empiretechlabs/sdu-connect-testapp/releases)

Install on Android 8+ (API 26). Allow installs from the browser if prompted. Demo login: any `@gmail.com` + any password.

## Features (demo mode)

- Onboarding carousel and Gmail-style auth (offline; no backend required)
- Faculty / department / level setup (SDU seed lists)
- **Campus** tab with nearby classmates and channel list
- **Messages** tab with Groups + Direct chats + People search
- Channel and DM threads with send
- **Profile** with dark mode toggle and logout
- Campus updates feed

## Stack

| Layer | Tech |
|-------|------|
| UI | Kotlin, Jetpack Compose, Material 3 |
| Domain / demo data | Java (`DemoRepository`, `SessionStore`) |
| CI | GitHub Actions → unit tests + debug APK |

## Run locally

1. Open this folder in **Android Studio** (Ladybug+ / AGP 9.x).
2. Let Gradle sync. JDK 17+ (project targets 17; CI uses 21).
3. Run the `app` configuration on an emulator or device (minSdk 26).

Or from the CLI:

```bash
export ANDROID_HOME=/path/to/Android/sdk
./gradlew test
./gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

Demo login: any `@gmail.com` address and any password. Register requires a `@gmail.com` address and 6+ character password.

## GitHub Actions

On every push to `main`, CI runs `./gradlew test` and `./gradlew assembleDebug`, then uploads the debug APK as an artifact named `sdu-connect-debug`.

## License

MIT — Empire Tech Labs.

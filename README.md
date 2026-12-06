# Buzzle Music

An open-source Android music player (`com.bujelqrt.music`), maintained by **paikynie** and built on top of [Mochy Music](https://github.com/realidkroo/Mochy-Music).

- **Author:** paikynie
- **Instagram:** [@buzzleqrt](https://www.instagram.com/buzzleqrt/)
- **Telegram:** [t.me/paikynie](https://t.me/paikynie)
- **Repository:** [github.com/bujelqrt/music-app](https://github.com/bujelqrt/music-app)
- **License:** [GNU General Public License v3.0](LICENSE)

## Install

1. Open the [Releases](https://github.com/bujelqrt/music-app/releases) page (or build via GitHub Actions).
2. Download the APK matching your device (`arm64` for most Android phones, or `universal` for all ABIs).
3. Install the APK on Android 8.0+ (minSdk 24).

## Build from Source

Requirements: JDK 21, Android SDK (`compileSdk 37`), NDK `27.0.12077973`, CMake `3.22.1`.

```bash
# Universal FOSS debug APK
./gradlew assembleUniversalFossDebug --no-configuration-cache

# ARM64 FOSS release APK
./gradlew assembleArm64FossRelease --no-configuration-cache
```

Available variants: `foss` (default, no Play Services), `fdroid` (strips install-packages permission), `gms` (adds Google Cast support).

## Credits & Upstream Projects

Buzzle Music is a fork and rebrand of open-source software and retains all upstream licenses and attributions:

- [Mochy Music](https://github.com/realidkroo/Mochy-Music) by realidkroo (GPL-3.0) — upstream base project
- [ViviMusic](https://github.com/vivizzz007/vivi-music) by vivizzz007 (GPL-3.0)
- [Metrolist](https://github.com/mostafaalagamy/Metrolist) by Mostafa Alagamy (GPL-3.0)
- [InnerTune](https://github.com/z-huang/InnerTune) by Zion Huang (GPL-3.0)

Full third-party notices and corresponding source links are bundled in [app/src/main/assets/licenses/third_party_notices.txt](app/src/main/assets/licenses/third_party_notices.txt).

## License

Licensed under the **GNU General Public License v3.0 (GPL-3.0)**. See [LICENSE](LICENSE) for full details.

# SUPRA NESX

Android WebView app with a Neo-Brutalism interface.

## Build APK
Push to `main` or run **Build SUPRA NESX APK** from GitHub Actions. Download the generated APK from the workflow run's Artifacts section.

- Application ID: `id.zora.supranesx`
- Version: `1.0.0` (versionCode 1)
- Minimum Android: 6.0 (API 23)

## Optional video assets
Place `splash.mp4` and `featured.mp4` in `app/src/main/assets/` to enable the splash and featured videos. The interface still opens if these files are not present.

## Current scope
The sign-in screen is a local UI demonstration, not secure server authentication. CPU usage is not exposed by Android WebView; battery percentage is shown only where the browser supports the Battery API.

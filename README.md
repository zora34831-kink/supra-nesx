# SUPRA NESX

Native Android application. The interface is built with Android views in Kotlin; it does not use WebView.

## Build APK
Push to `main` or run **Build SUPRA NESX APK** from GitHub Actions. Download the generated APK from the workflow run's Artifacts section.

- Application ID: `id.zora.supranesx`
- Version: `1.0.1` (versionCode 2)
- Minimum Android: 6.0 (API 23)

## Current scope
The sign-in screen is a local UI demonstration, not secure server authentication. Device battery percentage is read using Android's BatteryManager. CPU usage is not displayed because Android restricts reliable per-app CPU reporting.

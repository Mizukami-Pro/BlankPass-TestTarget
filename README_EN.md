# Blank Pass Test Target / 空白通行证检测器

[简体中文](README.md) | [English](README_EN.md)

[![License: GPL-3.0-only](https://img.shields.io/badge/License-GPL--3.0--only-blue.svg)](LICENSE)

A companion device-information verifier for [Blank Pass / 空白通行证](https://github.com/Mizukami-Pro/BlankPass). It presents the device identifiers and Build fields commonly collected by apps so you can compare the report before and after adding the app to the LSPosed scope.

> The screenshots show raw values from an Android 8.1 emulator. They do not contain real phone identifiers.

Author: **水上优择** · [Coolapk](https://www.coolapk.com/u/3814272) · [GitHub](https://github.com/Mizukami-Pro)

## What it reads

- Android ID
- Manufacturer, brand, model, device, product, board, and hardware
- Android version, SDK, security patch, Build ID, Display, and fingerprint
- `UUID.randomUUID()`
- `Build.SERIAL` and `Build.getSerial()`
- Telephony IMEI, MEID, and DeviceId
- Model, version, SDK, and fingerprint through `SystemProperties`
- OAID, VAID, AAID, and UDID from the built-in MSA test stub

## Screenshots

| 中文 | English |
|---|---|
| <img src="docs/screenshots/report-top-zh.png" width="340" alt="Chinese report" /> | <img src="docs/screenshots/report-top-en.png" width="340" alt="English report" /> |

The app provides “Refresh” and “Copy report” actions so the result can be pasted into an issue or debugging log.

## Usage

1. Download and install the verifier from [Releases](https://github.com/Mizukami-Pro/BlankPass-TestTarget/releases/latest).
2. Open it and record the raw report while it is outside the module scope.
3. Add `com.blankpass.testtarget` to the scope in LSPosed Manager or on Blank Pass's Apps page.
4. Force-stop and reopen the verifier.
5. Collect again and compare Android ID, Build fields, SystemProperties, and OAID with the previous report.

The verifier does not modify device information. It only reads and displays it.

## Build

```powershell
.\gradlew.bat :app:assembleDebug
.\gradlew.bat :app:assembleRelease
.\gradlew.bat :app:lintDebug
```

Requires JDK 21 and Android SDK 37. Release builds read `release-signing/keystore.properties`; that directory is not committed to Git.

## Compatibility

- Android 8.0 (API 26) or later
- The verifier runs standalone; it only sees Blank Pass virtual values after being added to the scope and restarted
- Telephony fields may show `SecurityException` when permission or platform restrictions apply; this is normal Android behavior and does not mean the module failed

## License

Copyright (C) 2026 水上优择

This project is licensed under the **GNU General Public License v3.0 only (GPL-3.0-only)**. See [LICENSE](LICENSE) for the full text.

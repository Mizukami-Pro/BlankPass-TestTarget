# Blank Pass Test Target / 空白通行证检测器

[简体中文](README.md) | [English](README_EN.md)

[![License: GPL-3.0-only](https://img.shields.io/badge/License-GPL--3.0--only-blue.svg)](LICENSE)

A companion device-information verifier for [Blank Pass / 空白通行证](https://github.com/Mizukami-Pro/BlankPass). It presents the device identifiers and Build fields commonly collected by apps so you can compare the report before and after adding the app to the LSPosed scope.

> The screenshots show raw values from an Android 8.1 emulator. They do not contain real phone identifiers.

Author: **水上优择** · [Coolapk](https://www.coolapk.com/u/3814272) · [GitHub](https://github.com/Mizukami-Pro)

## What it reads

- Android ID
- Secure Settings single-item URI / Bundle queries, comparing Cursor string, buffer, and blob reads
- Manufacturer, brand, model, device, product, board, and hardware
- Android version, SDK, security patch, Build ID, Display, and fingerprint
- Legacy SDK string, `SDK_INT_FULL`, preview display, and `ro.build.version.sdk_full` (older systems without these fields show a read error)
- `UUID.randomUUID()`
- Two UUID calls inside a named identity-generation method and a 100-call ordinary UUID uniqueness check. With protection enabled, the identity probes should match and ordinary UUIDs should show `100/100`. This probe does not establish coverage of obfuscated SDKs.
- `Build.SERIAL` and `Build.getSerial()`
- Telephony IMEI, MEID, and DeviceId
- Model, version, SDK, and fingerprint through `SystemProperties`
- `SystemProperties.getInt/getLong` SDK reads and default handling for a missing property
- OAID, VAID, AAID, and UDID from the built-in MSA test stub
- The previously cached MSA supplier, checked again on refresh after protection is disabled
- A local Google `AdvertisingIdClient.Info` stub to check advertising ID format; it does not include the real Google SDK or establish its end-to-end behavior

The current version is 1.0.1 (2), used for module 1.0.2 regression. Launching with `--ez force_gc true` requests GC before collection to observe preference-listener lifetime; this is not a sustained stress test.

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

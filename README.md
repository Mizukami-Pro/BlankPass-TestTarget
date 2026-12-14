# 空白通行证检测器 / Blank Pass Test Target

[简体中文](README.md) | [English](README_EN.md)

[![License: GPL-3.0-only](https://img.shields.io/badge/License-GPL--3.0--only-blue.svg)](LICENSE)

这是为 [空白通行证 / Blank Pass](https://github.com/Mizukami-Pro/BlankPass) 编写的配套设备信息检测器。它把目标应用常用的设备标识和构建字段集中显示出来，方便在加入 LSPosed 作用域前后对比采集结果。

> 截图来自 Android 8.1 模拟器，显示的是模拟器原始值；不含真实手机的身份信息。

作者：**水上优择** · [Coolapk](https://www.coolapk.com/u/3814272) · [GitHub](https://github.com/Mizukami-Pro)

## 检测内容

- Android ID
- 厂商、品牌、机型、设备代号、Product、Board、Hardware
- Android 版本、SDK、安全补丁、Build ID、Display、Fingerprint
- `UUID.randomUUID()`
- `Build.SERIAL`、`Build.getSerial()`
- Telephony IMEI、MEID、DeviceId
- `SystemProperties` 中的机型、版本、SDK 和指纹
- 内置 MSA OAID 测试桩提供的 OAID、VAID、AAID、UDID

## 截图

| 中文 | English |
|---|---|
| <img src="docs/screenshots/report-top-zh.png" width="340" alt="中文检测报告" /> | <img src="docs/screenshots/report-top-en.png" width="340" alt="English report" /> |

应用支持“重新采集”和“复制报告”，报告内容可以直接粘贴到问题反馈或调试记录中。

## 使用

1. 从 [Releases](https://github.com/Mizukami-Pro/BlankPass-TestTarget/releases/latest) 下载并安装检测器。
2. 打开检测器，先记录未加入作用域时的原始报告。
3. 在 LSPosed 管理器或 Blank Pass 的“应用”页面，把 `com.blankpass.testtarget` 加入作用域。
4. 强制停止检测器并重新打开。
5. 再次采集，对比 Android ID、Build、SystemProperties 和 OAID 等字段是否变为模块生成的虚拟身份。

检测器本身不会修改设备信息；它只负责读取和展示结果。

## 构建

```powershell
.\gradlew.bat :app:assembleDebug
.\gradlew.bat :app:assembleRelease
.\gradlew.bat :app:lintDebug
```

要求 JDK 21、Android SDK 37。Release 构建读取本地 `release-signing/keystore.properties`，该目录不会提交到 Git。

## 兼容性

- Android 8.0（API 26）或更高版本
- 检测器可以独立运行；只有加入 Blank Pass 作用域并重启后，才会读取到模块的虚拟值
- Telephony 字段在无权限或系统限制下会显示 `SecurityException`，这是 Android 的正常限制，不代表模块失败

## 许可证

Copyright (C) 2026 水上优择

本项目采用 **GNU General Public License v3.0 only（GPL-3.0-only）** 开源。完整条款见 [LICENSE](LICENSE)。

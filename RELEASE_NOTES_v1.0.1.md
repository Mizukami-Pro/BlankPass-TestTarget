# 空白通行证检测器 / Blank Pass Test Target v1.0.1

## 中文

本版配合空白通行证 1.0.2 扩展检测能力，保持独立仓库和应用。

- 对比具名安装身份入口两次 UUID，并验证普通 UUID 连续 100 次的唯一性。
- 增加 Android ID 单项 URI / Bundle 查询，比较 Cursor string、buffer、blob 的结果。
- 增加 SDK 字符串、SDK_INT_FULL、预览版本、sdk_full 属性及 SystemProperties 数值 getter / 默认值检测。
- 增加广告 ID 本地测试桩、缓存 OAID 供应器再次读取，以及 force_gc 启动参数。
- 修复 Android 17 状态栏遮挡标题。

Debug/Release 构建通过，Lint 0 errors / 9 warnings。Debug 已在 Xiaomi 13 / Android 17 配合模块 1.0.2 验证身份稳定、普通 UUID 100/100 唯一、字段开关与运行中身份更新。Release 已核对原签名，测试机保持 Debug 安装。

MSA 和 Google 广告 ID 类均为本地测试桩，不能证明真实厂商 SDK 或所有混淆入口都被覆盖。检测器只读取和显示信息，不修改设备身份。

## English

This release expands verification for Blank Pass 1.0.2 while remaining a separate repository and app.

- Compare two UUID calls from a named installation identity accessor and check uniqueness across 100 ordinary UUID calls.
- Add Android ID single-item URI / Bundle queries and compare Cursor string, buffer, and blob results.
- Add legacy SDK strings, SDK_INT_FULL, preview display, sdk_full properties, and SystemProperties numeric getter / default checks.
- Add a local advertising ID stub, cached OAID supplier reads, and the force_gc launch option.
- Fix the title being covered by the Android 17 status bar.

Debug and Release builds pass; Lint reports 0 errors / 9 warnings. Debug was verified with module 1.0.2 on Xiaomi 13 / Android 17 for stable identity UUIDs, 100/100 ordinary UUID uniqueness, field switches, and live identity regeneration. The original Release signing key was verified; the test device retained Debug.

MSA and Google advertising ID classes are local stubs. They do not establish coverage of real vendor SDKs or all obfuscated entry points. The verifier only reads and displays information and does not change device identifiers.

## Downloads / 下载

- `BlankPass-TestTarget-v1.0.1.apk` — versionCode 2, Android 8.0+.
- SHA-256: `5BB386166196BBC64063EE88741282464F55D10DA7769DA6F274C2CDC28C98B8`
- `SHA256.txt`
- Module / 模块: [BlankPass](https://github.com/Mizukami-Pro/BlankPass/releases/latest)
- License / 许可证: GPL-3.0-only.

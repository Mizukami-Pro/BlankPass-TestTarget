# Changelog

## 1.0.1 - 2026-12-14

### Added / 新增

- 具名安装身份 UUID 两次一致性与普通 UUID 的 100 次唯一性检查。
- Named installation UUID consistency and 100-call ordinary UUID uniqueness probes.
- Android ID Cursor 单项 URI / Bundle 的 string、buffer、blob 读取。
- Android ID Cursor string, buffer, and blob reads through single-item URI / Bundle queries.
- SDK 字符串、SDK_INT_FULL、预览显示、sdk_full 属性、getInt/getLong 默认值及广告 ID 本地测试桩。
- Legacy SDK strings, SDK_INT_FULL, preview display, sdk_full properties, getInt/getLong defaults, and a local advertising ID stub.
- 缓存 MSA 供应器再次读取与 force_gc 调试参数。
- Cached MSA supplier reads and the force_gc diagnostic launch option.

### Fixed / 修复

- 修复 Android 17 状态栏遮挡标题，按窗口 insets 留出空间。
- Apply window insets so Android 17 status bars do not cover the title.

### Validation / 验证

- Debug / Release 构建通过，Lint 0 errors / 9 warnings；原 Release 签名保持不变。
- Debug / Release builds pass; Lint reports 0 errors / 9 warnings; the Release signing key is unchanged.
- Debug 在 Xiaomi 13 / Android 17 与模块 1.0.2 配合完成核心回归；MSA / Google 类为测试桩，不能代表真实厂商 SDK。
- Debug core regression completed with module 1.0.2 on Xiaomi 13 / Android 17; MSA / Google classes are local stubs, not real vendor SDK validation.

## 1.0.0 - 2026-12-14

### Added

- 独立开源发布空白通行证检测器。
- 中文 / English 双语界面，支持通过 `locale` 启动参数切换。
- Android ID、Build 字段、UUID、Serial、Telephony、SystemProperties 和 MSA OAID 检测。
- “重新采集”和“复制报告”操作。
- 独立 Adaptive Icon 和圆形图标。
- GPL-3.0-only 许可证与第三方说明。

# 2026-12-14 UUID 与系统属性回归

本检测器是独立项目，与 `D:\空白通行证` 的模块配合验证，不合并仓库。

本次增加可见的用户行为检查：具名 `getInstallationUuid()` 两次生成相同虚拟安装身份；普通 UUID 连续 100 次保持唯一；系统属性公开 String/Int/Long getter 返回虚拟版本，未知属性保留默认值。身份入口为模拟探针，不能证明真实混淆 SDK 的覆盖。

构建使用本项目 Gradle wrapper、JDK 21、SDK 37.2；Debug 仅覆盖相同 Debug 签名安装，保留设备上的配置。任务不自动发布。

本次本地版本为 1.0.1 (2)。补充 Cursor 单项 URI/Bundle 的 string/buffer/blob、SDK 字符串/完整 SDK/预览显示、MEID、Google 广告 ID 本地测试桩，以及缓存 MSA 供应器再次读取。`force_gc=true` 在每次采集前请求 GC。MainActivity 使用窗口 insets 避免 Android 17 状态栏遮挡标题。

真机 Xiaomi 13 / Android 17 上，配合模块 1.0.2 Debug，验证虚拟字段、两组 OAID/UDID 开关、系统版本恢复以及同进程重新生成身份。普通 UUID 100/100 唯一，身份入口两次相同。MSA/Google 类是测试桩，不能宣传为真实厂商 SDK 验证。证据保存于主模块被忽略的 artifacts，不上传真实设备报告或截图。

检测器保持独立仓库，不修改其签名密钥，不随模块 1.0.2 改成同一版本号。用户已授权将新版推送 GitHub，本次配套版本为 v1.0.1。

发布准备：Debug/Release 构建通过，Lint 0 errors / 9 warnings；Release 证书与 v1.0.0 相同。正式包 `BlankPass-TestTarget-v1.0.1.apk` 的 SHA-256 为 `5BB386166196BBC64063EE88741282464F55D10DA7769DA6F274C2CDC28C98B8`。提交源码和标签后上传 APK、SHA256.txt 与双语说明，最后核对正式 Release 和下载资产。真实设备报告、Debug APK、签名私钥不作为公开资产。

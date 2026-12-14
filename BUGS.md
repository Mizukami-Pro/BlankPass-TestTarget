# BUG 记录

| 序号 | 严重等级 | 发现时间 | BUG 名称 | 现象 | 复现步骤 | 根因 | 当前状态 |
|---|---|---|---|---|---|---|---|
| BUG-001 | 中 | 2026-12-14 | 独立化后缺少 Build 导入 | 编译时报 `程序包 Build 不存在`，15 个字段引用全部失败 | 在独立检测器工程运行 `:app:assembleDebug` | 重写 MainActivity 时遗漏 `android.os.Build` import | 已修复：补充 import，Debug / Release 编译通过 |
| BUG-002 | 低 | 2026-12-14 | local.properties Lint 转义报错 | `lintDebug` 报 `PropertyEscape`，提示 Windows 盘符未转义；缓存报告仍显示旧内容 | 创建独立工程后运行 `:app:lintDebug` | 初次写入 `D:/Android SDK`，转义形式不符合 Lint 要求，随后 Lint 任务使用了缓存报告 | 已修复：改为 `D\:/Android SDK` 并使用 `--rerun-tasks` 重新分析，Lint 通过 |

> 当前无未修复 BUG。

# macOS 移植修改记录

修改日期：2026-12-03。发布者：DARKCARROTVP。基线：[BingYan001/Zayu-Desktop v1.3.6](https://github.com/BingYan001/Zayu-Desktop/releases/tag/v1.3.6)，提交 `2f60ec51566fbb53fcae743c1628d3718b4c3ec1`。

- 构建：按主机平台与架构选择 Compose、JavaFX、JCEF 原生库；SQLite 使用含 macOS 原生库的官方制品；补充 macOS 图标与 `build-macos.sh`，DMG 附带 Applications 链接、安装说明和许可证。
- 窗口与浏览器：使用系统窗框；在 Compose 首个窗口前初始化 JCEF；适配 JCEF 解包权限、浏览器退出与 ⌘Q；macOS 文件选择使用 Swing。
- 系统集成：Finder 打开与定位文件、AWT 托盘、`caffeinate` 防休眠及 `scutil --proxy` 系统代理读取；限制 Windows 专属 API 的调用范围。
- 下载与凭证：Gopeed 按 macOS 与 CPU 架构获取内核并设置执行权限；FFmpeg/FFplay 查找原生执行文件；普通档凭证保护适配 macOS 机器标识及密钥文件权限。
- 更新：仅匹配当前 Mac 架构的 DMG，补充平台筛选回归测试。
- 解析：城通分享解析增加域名检查，防止把普通网站 `/s/...` 误判为城通分享。
- 文档：保留原始介绍为 `README-UPSTREAM.md`，新增 macOS 安装、构建、验证及实验版限制说明。

许可沿用上游 AGPL-3.0。功能与验收边界见 [macOS 说明](../README-MACOS.md)。

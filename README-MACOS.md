# Zayu Desktop 1.3.6 macOS 移植

基于公开仓库 https://github.com/BingYan001/Zayu-Desktop 的 `v1.3.6`，提交 `2f60ec51566fbb53fcae743c1628d3718b4c3ec1`。这是本地移植构建，沿用上游 AGPL-3.0 许可证，不是上游官方 macOS 发布。

## 安装与运行

本次交付为 **Apple Silicon / arm64** DMG，在 macOS 14.6.1 上构建和验证。Intel Mac 未构建、未验证；最低系统配置为 macOS 12，但 macOS 12/13 未实测。

打开 DMG，将 `Zayu-Desktop.app` 拖入 Applications，再从 Applications 启动。应用包含 Java 运行时，无需另外安装 Java。首次启动会解包内嵌浏览器，耗时会比后续启动长。

本地签名可以通过 `codesign --verify --deep --strict`，但没有 Developer ID 和 Apple 公证。如果系统阻止打开，应由使用者在系统提供的「打开」或「隐私与安全性」流程中确认此本地构建。无需关闭系统的全局安全设置。

数据默认位于 `~/.zayu-desktop`，可通过 `ZAYU_DESKTOP_DATA_DIR` 指定。日志位于数据目录的 `files/zayu-desktop.log`。退出可使用 ⌘Q 或菜单栏托盘的「退出」。

## macOS 适配

- 按主机平台和架构选择 Compose、JavaFX、JCEF 原生库；SQLite 改用包含 Mac 原生库的官方制品。
- 使用 macOS 系统窗框；JCEF 在首个 Compose 窗口之前完成实际初始化，处理 ⌘Q 退出。
- 文件和目录选择使用 Swing，避开原生选择面板与 CEF 的 AppKit 模态循环冲突。
- Finder 打开和定位文件、AWT 托盘、`caffeinate` 下载防休眠、`scutil --proxy` 系统代理。
- 普通档凭证密钥使用 Mac 稳定机器标识派生保护，密钥文件权限为 0600；Windows DPAPI 档在 Mac 不可选。
- Gopeed 按 `macos-arm64` / `macos-amd64` 选择官方原生 ZIP，并设置执行权限。
- Mac 更新只接受匹配架构的 DMG，避免被 Windows 安装包强制更新锁住。
- 修复上游城通解析缺少域名检查、将普通网站 `/s/...` 当作城通分享的问题。

## 功能边界

- 登录页和浏览器 Cookie 读写已验证，但没有使用任何私人网盘账号完成登录；15 家平台的服务端解析、登录、转存和下载未逐一验证。
- Windows 浏览器 Cookie 自动导入、DPAPI、通知中心进度条、关机和遮罩选位器未移植。Mac 使用内嵌网页登录或手动粘贴凭证；下载进度在应用内查看。
- FFmpeg / FFplay 不随包附带。支持应用私有目录、PATH、`/opt/homebrew/bin`、`/usr/local/bin` 的 Mac 可执行文件。需要时可自行安装 Homebrew 的 `ffmpeg`；FFplay 采用独立窗口，P 暂停、M 静音、F 全屏。视频预览和音视频合轨未进行媒体样本验收。
- Gopeed HTTP 下载已用官方 v2.0.0 arm64 二进制测试；公网磁力、BT、ed2k 尚未验收。
- PAC 自动代理脚本不支持；可填写手动 HTTP(S) 代理。
- UI 自动化曾出现键盘事件未送达的间歇现象，独立 Java 对照程序也复现。曾成功验证启动前后粘贴、浏览器返回后粘贴、1 MiB 图形界面下载和 ⌘Q；DMG 安装副本的后续自动输入复验仍有间歇失败，尚不能保证全部功能稳定。请将本构建视为实验移植版。

## 从源码重建

需要原生 macOS 和同架构 **JDK 17**（例如 Temurin 或 Zulu），以及可访问 Gradle/Maven 的网络。首次构建会下载依赖。

```sh
export JAVA_HOME="/你的/JDK17/Contents/Home"
./build-macos.sh
```

输出：`desktop/build/compose/binaries/main/dmg/Zayu-Desktop-1.3.6.dmg`。

脚本运行现有回归测试后构建 DMG；限制两个 worker、2.6 GB Gradle 堆，关闭文件系统监听以避开本机 FSEvents 卡住的问题。Gradle 8.13 发行包配置官方 SHA-256 校验。用 Intel JDK 构建的产物须在 Intel Mac 单独验证。

## 验证记录

- Kotlin 源码编译和原生 `.app` / DMG 打包成功。
- 88 项 JUnit 测试通过，0 失败、0 跳过，包含 SQLite、凭证密钥、HTTP 下载、分片、断点续传、存储迁移和更新平台筛选。
- JCEF 本地网页返回 HTTP 200，测试 Cookie 读写往返成功；夸克官网登录页可渲染。
- 1,048,576 字节本地文件通过图形界面内置下载器完成，SHA-256 为 `fbbab289f7f94b25736c58be46a994c441fd02552cc6022352e3d86d2fab7c83`，与源文件一致。
- 官方 Gopeed v2.0.0 Mac arm64 内核完成相同文件的 HTTP 下载，状态 `done`，SHA-256 一致。内核 ZIP SHA-256 与官方 Release digest 一致。
- DMG 镜像校验、只读挂载、Applications 链接和应用副本启动检查。

# Zayu Desktop 1.3.6 macOS arm64 · 实验性预发布

基于 [BingYan001/Zayu-Desktop v1.3.6](https://github.com/BingYan001/Zayu-Desktop/releases/tag/v1.3.6) 的社区移植，保留上游署名及 AGPL-3.0 许可证。对应源码见本 Release 的 tag `v1.3.6-macos.1`。

## 下载

- `Zayu-Desktop-1.3.6-macos-arm64-experimental.dmg`：Apple Silicon 安装包，自带 Java 运行时。
- `Zayu-Desktop-1.3.6-macos-source.zip`：本次发布的对应源码。
- `SHA256SUMS.txt`：DMG 与源码包的 SHA-256 清单。
- `macOS-installation-and-verification.md`（中文安装说明）、`verification.json`：安装方法与本地验证记录。

打开 DMG，将应用拖入 Applications 后启动。构建及验证系统为 macOS 14.6.1；Intel Mac 与 macOS 12/13 未实测。本地 ad hoc 签名检查通过，未取得 Developer ID 签名或 Apple 公证。

## 已有验证

88 项 JUnit 测试通过（0 失败、0 跳过）；JCEF 页面及 Cookie 往返检查通过；内置下载器与官方 Gopeed v2.0.0 arm64 完成 1 MiB HTTP 文件下载，SHA-256 一致；最终 DMG 镜像校验、只读挂载、Applications 链接、本地签名和安装副本启动检查通过。

## 使用边界

安装副本的自动键盘输入复验仍有间歇失败（独立 Java 对照程序亦复现），需真人复验键盘、中文输入、右键与退出。请按实验版使用，尚不能保证全部功能稳定。

各网盘私人账号登录、转存和下载未逐平台验收；媒体预览、音视频合轨、公网 BT/磁力/ed2k 未验收。FFmpeg/FFplay 不随包分发。Windows 专属系统功能和 PAC 自动代理脚本未移植。

详细说明见 [README-MACOS.md](https://github.com/DARKCARROTVP/Zayu-Desktop4macos/blob/v1.3.6-macos.1/README-MACOS.md)。

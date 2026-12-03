# Zayu-Desktop4macos

[Zayu-Desktop](https://github.com/BingYan001/Zayu-Desktop) **v1.3.6 的社区 macOS 移植版**，基于上游提交 `2f60ec51566fbb53fcae743c1628d3718b4c3ec1`。保留上游作者署名与 [AGPL-3.0 许可证](LICENSE)。

**当前为实验性预发布，仅提供 Apple Silicon（arm64）DMG。** 安装副本的自动键盘输入复验仍有间歇失败，尚需真人复验键盘、中文输入、右键和退出；各网盘登录与下载也未完成逐平台端到端验证。

## 下载与安装

到 [Releases](https://github.com/DARKCARROTVP/Zayu-Desktop4macos/releases) 下载 `Zayu-Desktop-1.3.6-macos-arm64-experimental.dmg` 和 `SHA256SUMS.txt`。

打开 DMG，将 `Zayu-Desktop.app` 拖入 Applications 后启动。应用自带 Java 运行时。首次启动需要解包内嵌浏览器。

本次构建在 macOS 14.6.1 上验证；打包配置最低为 macOS 12，macOS 12/13 与 Intel Mac 未实测。安装包采用本地 ad hoc 签名，未取得 Developer ID 签名及 Apple 公证；遇到系统阻止时，使用 macOS 提供的「打开」或「隐私与安全性」流程确认。

```sh
shasum -a 256 -c SHA256SUMS.txt
```

校验命令应在下载了校验清单中全部文件的目录中执行。安装、功能边界和验证记录见 [macOS 说明](README-MACOS.md)。

## 源码构建

需要 macOS、同架构 JDK 17 和可访问 Gradle/Maven 的网络。

```sh
git clone https://github.com/DARKCARROTVP/Zayu-Desktop4macos.git
cd Zayu-Desktop4macos
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
./build-macos.sh
```

脚本先运行测试，再生成 `.app` 和 DMG。输出路径：`desktop/build/compose/binaries/main/dmg/Zayu-Desktop-1.3.6.dmg`。

## 移植内容与验证

适配了原生依赖选择、macOS 窗框与退出、Finder 和文件选择、托盘、系统代理、下载防休眠、Gopeed 平台选择及 DMG 更新筛选。详细修改见 [macOS 修改记录](docs/CHANGELOG-MACOS.md)。

已有本地验证记录：88 项 JUnit 测试通过；JCEF 页面与 Cookie 往返检查通过；内置下载器和 Gopeed 完成 1 MiB HTTP 文件下载并匹配 SHA-256；DMG 校验、挂载、本地签名及安装副本启动检查通过。具体边界见 [验证记录](docs/verification-macos.json) 与 [预发布说明](docs/RELEASE-v1.3.6-macos.1.md)。

FFmpeg/FFplay 未随包分发；视频预览、合轨、公网 BT/磁力/ed2k 未验收。Windows 专属功能的差异见 [macOS 说明](README-MACOS.md)。

## 上游与许可证

感谢 [BingYan001/Zayu-Desktop](https://github.com/BingYan001/Zayu-Desktop) 及其贡献者（安卓版作者 CYQawa、桌面端作者 tidain 等）。原始项目介绍保存在 [README-UPSTREAM.md](README-UPSTREAM.md)，其中功能描述与下载链接以 Windows 上游版本为准。

本仓库由 [DARKCARROTVP](https://github.com/DARKCARROTVP) 发布 macOS 适配源码，修改日期为 2026-12-03；使用 GNU AGPL-3.0，完整条款见 [LICENSE](LICENSE)。分发修改版本时，请依许可证提供相应源码并保留原有版权与许可声明。

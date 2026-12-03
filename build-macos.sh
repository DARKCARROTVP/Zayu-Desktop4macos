#!/bin/sh
set -eu
cd "$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)"
if [ "$(uname -s)" != Darwin ]; then
    echo "请在 macOS 上构建 DMG。" >&2
    exit 1
fi
if [ -z "${JAVA_HOME:-}" ]; then
    JAVA_HOME=$(/usr/libexec/java_home -v 17 2>/dev/null) || {
        echo "需要 JDK 17。安装 Temurin/Zulu 17，或将 JAVA_HOME 指向 JDK 17。" >&2
        exit 1
    }
    export JAVA_HOME
fi
if ! "$JAVA_HOME/bin/java" -version 2>&1 | head -1 | /usr/bin/grep -q '"17\.'; then
    echo "JAVA_HOME 必须指向 JDK 17。" >&2
    exit 1
fi
export PATH="$JAVA_HOME/bin:$PATH"
"$JAVA_HOME/bin/java" -cp gradle/wrapper/gradle-wrapper.jar \
    org.gradle.wrapper.GradleWrapperMain :desktop:test :desktop:createDistributable \
    --no-daemon --no-watch-fs --max-workers=2 '-Dorg.gradle.jvmargs=-Xmx2600m -Dfile.encoding=UTF-8' "$@"
app_version=$(sed -n '1s/\r$//p' version.txt)
destination="desktop/build/compose/binaries/main/dmg"
mkdir -p "$destination"
stage=$(mktemp -d "${TMPDIR:-/tmp}/zayu-dmg-stage.XXXXXX")
trap 'rm -rf "$stage"' EXIT HUP INT TERM
ditto desktop/build/compose/binaries/main/app/Zayu-Desktop.app "$stage/Zayu-Desktop.app"
ln -s /Applications "$stage/Applications"
cp README-MACOS.md "$stage/安装说明.md"
cp LICENSE "$stage/LICENSE"
hdiutil create -volname "Zayu Desktop $app_version" -srcfolder "$stage" \
    -format UDZO -fs HFS+ -ov "$destination/Zayu-Desktop-$app_version.dmg"
echo "DMG: $destination/Zayu-Desktop-$app_version.dmg"

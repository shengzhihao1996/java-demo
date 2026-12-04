#!/usr/bin/env bash
# 一键运行全部 demo（需要 JDK 25）
set -euo pipefail
cd "$(dirname "$0")/src"

if ! command -v java >/dev/null 2>&1; then
  echo "未找到 java，请先安装 JDK 25" >&2
  exit 1
fi

VERSION=$(java -XshowSettings:properties -version 2>&1 \
  | awk -F'= ' '/java.specification.version/ {print $2}')

if [ "$VERSION" != "25" ]; then
  echo "警告：当前 java 版本是 $VERSION，demo 需要 JDK 25" >&2
  echo "提示：export JAVA_HOME=\"\$(brew --prefix openjdk@25)\"" >&2
  echo "      export PATH=\"\$JAVA_HOME/bin:\$PATH\"" >&2
  exit 1
fi

echo "== 1. 紧凑源文件 + 实例 main（JEP 512） =="
java Hello.java
echo

echo "== 2. 模块导入声明（JEP 511） =="
java ModuleImportDemo.java
echo

echo "== 3. Scoped Values（JEP 506） =="
java ScopedValueDemo.java
echo

echo "== 4. 原始类型模式匹配（JEP 507，预览） =="
java --enable-preview PrimitivePatternDemo.java

#!/bin/sh
# Uso: ./test.sh            -> corre todos los tests
#      ./test.sh TwoSumTest -> corre solo esa clase
set -e
cd "$(dirname "$0")"
JAR=$(ls lib/junit-platform-console-standalone-*.jar)

rm -rf build
javac -d build -cp "$JAR" $(find src test -name '*.java')

if [ -n "$1" ]; then
    java -jar "$JAR" execute -cp build --select-class "$1"
else
    java -jar "$JAR" execute -cp build --scan-classpath
fi

#!/bin/sh
# Minimal Maven Wrapper launcher (Apache Maven Wrapper 3.3.x)
set -e
BASEDIR=$(cd "$(dirname "$0")" && pwd)
exec java -classpath "$BASEDIR/.mvn/wrapper/maven-wrapper.jar" \
  "-Dmaven.multiModuleProjectDirectory=$BASEDIR" \
  org.apache.maven.wrapper.MavenWrapperMain "$@"

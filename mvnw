#!/bin/sh
# Maven Wrapper Script
set -e

MAVEN_WRAPPER_JAR=".mvn/wrapper/maven-wrapper.jar"
MAVEN_WRAPPER_PROPERTIES=".mvn/wrapper/maven-wrapper.properties"

# Read distribution URL from properties
DISTRIBUTION_URL=$(grep "distributionUrl" "$MAVEN_WRAPPER_PROPERTIES" | cut -d'=' -f2)

# Determine MAVEN_HOME
MAVEN_USER_HOME="${MAVEN_USER_HOME:-$HOME/.m2/wrapper}"
DISTRIBUTION_ID=$(basename "$DISTRIBUTION_URL" .zip)
MAVEN_HOME="$MAVEN_USER_HOME/dists/$DISTRIBUTION_ID"

if [ ! -d "$MAVEN_HOME" ]; then
    echo "Downloading Maven..."
    mkdir -p "$MAVEN_HOME"
    TMP_ZIP="$MAVEN_USER_HOME/dists/$DISTRIBUTION_ID.zip"
    curl -s -o "$TMP_ZIP" "$DISTRIBUTION_URL"
    unzip -q "$TMP_ZIP" -d "$MAVEN_USER_HOME/dists/"
    rm "$TMP_ZIP"
fi

MVN_CMD="$MAVEN_HOME/bin/mvn"
exec "$MVN_CMD" "$@"

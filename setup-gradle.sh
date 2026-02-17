#!/bin/bash
# Gradle Wrapper Setup Script for Drools Excel Project

GRADLE_VERSION="7.4.2"
GRADLE_HOME="$PWD/.gradle/wrapper"

# Create wrapper directory
mkdir -p gradle/wrapper

# Download Gradle wrapper jar if not exists
if [ ! -f gradle/wrapper/gradle-wrapper.jar ]; then
    echo "Downloading Gradle wrapper..."
    curl -L https://services.gradle.org/distributions/gradle-${GRADLE_VERSION}-bin.zip -o gradle.zip
    unzip gradle.zip
    mv gradle-${GRADLE_VERSION}/lib/gradle-${GRADLE_VERSION}-all.jar gradle/wrapper/gradle-wrapper.jar
    rm -rf gradle.zip gradle-${GRADLE_VERSION}
fi

echo "Gradle wrapper setup complete!"
echo "Run: ./gradlew build"

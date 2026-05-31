#!/bin/bash

echo "Building Doctor Appointment System..."

# Set JAVA_HOME
export JAVA_HOME="/Library/Java/JavaVirtualMachines/jdk-21.jdk/Contents/Home"

# Path to Maven
MVN_BIN="/Users/rajesh/Oracle/Middleware/Oracle_Home/oracle_common/modules/org.apache.maven_3.2.5/bin/mvn"

# Build the entire project
"$MVN_BIN" clean install

echo "Build completed successfully!"
echo "You can now run individual modules or the main application."
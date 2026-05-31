#!/bin/bash

# Build script for admin module

echo "Building Admin Module..."

# Change to admin module directory
cd /Users/rajesh/Projects/DOCTORS\ APPOINTMENT\ SYSTEM/admin

# Clean previous build
echo "Cleaning previous build..."
mvn clean

# Compile and package
echo "Compiling and packaging..."
mvn package

echo "Build completed successfully!"
echo "Artifact located at: target/admin-0.0.1-SNAPSHOT.jar"

# Run the application
echo "Starting application..."
# mvn spring-boot:run
# OpenComputers (1.21.1 skeleton)

Minimal [Architectury](https://docs.architectury.dev/) multi-module project for NeoForge, written in Scala.

## Layout

```
common/     Shared mod code (Scala)
neoforge/   NeoForge loader entry point
old/        Previous work-in-progress (reference only)
```

## Requirements

- Java 21
- Gradle wrapper included (`./gradlew`)

## Commands

```bash
export JAVA_HOME=/path/to/java-21   # if your default JDK is newer than 21

./gradlew :neoforge:build
./gradlew :neoforge:runClient
```

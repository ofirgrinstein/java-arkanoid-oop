# Java Arkanoid OOP

A Java Arkanoid game built as an object-oriented programming project.

## Features

- Paddle movement with keyboard controls
- Ball movement and collision handling
- Blocks with hit listeners
- Score tracking
- Local Swing-backed implementation of the small `biuoop` API used by the project

## Requirements

- JDK 17 recommended
- Apache Ant

On Windows, use `ant-local.bat`. It prefers `C:\Program Files\Java\jdk-17` when available, which avoids issues caused by newer Java versions being first in `PATH`.

## Build

```bat
.\ant-local.bat clean compile
```

## Run

```bat
.\run.bat
```

Main class:

```text
game.Ass5Game
```

## Project Structure

```text
src/
  biuoop/      local GUI and drawing API implementation
  collision/   collision interfaces and collision info
  game/        game loop, counters, removers, and entry point
  geometry/    point, line, rectangle, and ball logic
  sprites/     paddle, blocks, score indicator, and sprite collection
```

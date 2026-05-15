# Java Arkanoid OOP

[![Compile](https://github.com/ofirgrinstein/java-arkanoid-oop/actions/workflows/compile.yml/badge.svg)](https://github.com/ofirgrinstein/java-arkanoid-oop/actions/workflows/compile.yml)

A Java Arkanoid game developed as an object-oriented programming course project.

The project demonstrates game-loop architecture, collision detection, animation, event handling, interfaces, polymorphism, and modular design.

## Features

- Real-time game loop and animation
- Paddle movement with keyboard controls
- Ball movement and collision handling
- Blocks with hit listeners
- Score tracking
- Object-oriented game architecture
- Local Swing-backed implementation of the small `biuoop` API used by the project

## Technologies

- Java
- Apache Ant
- Java Swing
- Object-Oriented Programming (OOP)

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

## Concepts Practiced

- Encapsulation and abstraction
- Interfaces and polymorphism
- Collision detection
- Event handling
- Listener pattern
- Modular object-oriented design

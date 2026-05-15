# Java Arkanoid OOP

[![Compile](https://github.com/ofirgrinstein/java-arkanoid-oop/actions/workflows/compile.yml/badge.svg)](https://github.com/ofirgrinstein/java-arkanoid-oop/actions/workflows/compile.yml)

A Java Arkanoid game developed as an object-oriented programming course project.

The project demonstrates game-loop architecture, collision detection, animation, event handling, interfaces, polymorphism, listener-based events, and modular design.

## Gameplay Screenshot

![Arkanoid gameplay screenshot](docs/screenshots/gameplay.png)

## Features

- Real-time game loop and animation
- Paddle movement with keyboard controls
- Ball movement and collision handling
- Blocks with hit listeners
- Score tracking
- Win and game-over conditions
- Object-oriented game architecture
- Local Swing-backed implementation of the small `biuoop` API used by the project

## Technologies

- Java
- Apache Ant
- Java Swing
- Object-Oriented Programming (OOP)
- GitHub Actions for automated compile checks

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

## How The Game Works

The entry point is `game.Ass5Game`. It creates a `Game`, initializes all game objects, and starts the animation loop.

During initialization, the game creates balls, colored blocks, the paddle, screen boundaries, score tracking, and listeners that remove blocks or balls after hits.

During each frame, the game asks every sprite to draw itself, displays the frame, then notifies every sprite that time has passed. Moving objects update themselves during this `timePassed()` step.

The loop continues while at least one ball is alive and at least one removable block remains. When all blocks are removed, the player wins and receives a bonus. If all balls are lost, the game ends.

## UML Class Diagram

```mermaid
classDiagram
    direction LR

    class Ass5Game {
        +main(String[] args)
    }

    class Game {
        -GUI gui
        -SpriteCollection sprites
        -GameEnvironment environment
        -Counter blockCounter
        -Counter ballCounter
        -Counter score
        +initialize()
        +run()
        +addSprite(Sprite s)
        +addCollidable(Collidable c)
        +removeSprite(Sprite s)
        +removeCollidable(Collidable c)
    }

    class Sprite {
        <<interface>>
        +drawOn(DrawSurface d)
        +timePassed()
    }

    class Collidable {
        <<interface>>
        +getCollisionRectangle() Rectangle
        +hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) Velocity
    }

    class HitListener {
        <<interface>>
        +hitEvent(Block beingHit, Ball hitter)
    }

    class HitNotifier {
        <<interface>>
        +addHitListener(HitListener hl)
        +removeHitListener(HitListener hl)
    }

    class Ball {
        -Point center
        -int radius
        -Color color
        -Velocity velocity
        -GameEnvironment gameEnvironment
        +moveOneStep()
        +drawOn(DrawSurface surface)
        +timePassed()
        +addToGame(Game g)
        +removeFromGame(Game g)
    }

    class Block {
        -Rectangle rect
        -Color color
        -List~HitListener~ hitListeners
        +hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) Velocity
        +addToGame(Game g)
        +removeFromGame(Game g)
    }

    class Paddle {
        -KeyboardSensor keyboard
        -Rectangle paddle
        +moveLeft()
        +moveRight()
        +hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) Velocity
    }

    class ScoreIndicator {
        -Counter score
        +drawOn(DrawSurface s)
    }

    class SpriteCollection {
        -ArrayList~Sprite~ sprites
        +addSprite(Sprite s)
        +removeSprite(Sprite s)
        +drawAllOn(DrawSurface d)
        +notifyAllTimePassed()
    }

    class GameEnvironment {
        -List~Collidable~ collidables
        +addCollidable(Collidable c)
        +removeCollidable(Collidable c)
        +getClosestCollision(Line trajectory) CollisionInfo
    }

    class CollisionInfo {
        -Point collisionPoint
        -Collidable collisionObject
    }

    class Point
    class Line
    class Rectangle
    class Velocity
    class Counter
    class BlockRemover
    class BallRemover
    class ScoreTrackingListener
    class GUI
    class DrawSurface {
        <<interface>>
    }
    class KeyboardSensor {
        <<interface>>
    }

    Ass5Game --> Game
    Game *-- SpriteCollection
    Game *-- GameEnvironment
    Game *-- Counter
    Game --> GUI
    Game --> BlockRemover
    Game --> BallRemover
    Game --> ScoreTrackingListener

    Sprite <|.. Ball
    Sprite <|.. Block
    Sprite <|.. Paddle
    Sprite <|.. ScoreIndicator

    Collidable <|.. Block
    Collidable <|.. Paddle
    HitNotifier <|.. Block

    HitListener <|.. BlockRemover
    HitListener <|.. BallRemover
    HitListener <|.. ScoreTrackingListener

    SpriteCollection o-- Sprite
    GameEnvironment o-- Collidable
    GameEnvironment --> CollisionInfo
    CollisionInfo --> Point
    CollisionInfo --> Collidable

    Ball --> Point
    Ball --> Velocity
    Ball --> GameEnvironment
    Ball --> Line
    Block *-- Rectangle
    Paddle *-- Rectangle
    Rectangle --> Point
    Rectangle --> Line
    Line --> Point

    BlockRemover --> Game
    BallRemover --> Game
    ScoreTrackingListener --> Counter
    ScoreIndicator --> Counter

    GUI --> DrawSurface
    GUI --> KeyboardSensor
```

## Runtime Flow Diagram

```mermaid
flowchart TD
    A[Start: Ass5Game.main] --> B[Create Game]
    B --> C[Game.initialize]

    C --> D[Create balls]
    C --> E[Create colored blocks]
    C --> F[Create paddle]
    C --> G[Create boundaries and death region]
    C --> H[Create score indicator]
    E --> I[Attach BlockRemover and ScoreTrackingListener]
    G --> J[Attach BallRemover to bottom boundary]

    H --> K[Game.run loop]
    I --> K
    J --> K

    K --> L{Blocks remain and balls remain?}
    L -- yes --> M[Create fresh DrawSurface]
    M --> N[Draw all sprites]
    N --> O[Show frame in GUI]
    O --> P[Notify all sprites: timePassed]
    P --> Q[Ball calculates trajectory]
    Q --> R[GameEnvironment finds closest collision]
    R --> S{Collision?}
    S -- yes --> T[Collidable returns new velocity]
    T --> U[Hit listeners update blocks, balls, and score]
    S -- no --> V[Ball moves normally]
    U --> W[Sleep to keep 60 FPS]
    V --> W
    W --> L

    L -- no --> X{All blocks removed?}
    X -- yes --> Y[Add win bonus and print final score]
    X -- no --> Z[Print game over and final score]
    Y --> AA[Close GUI]
    Z --> AA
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

## Design Notes

- `Sprite` represents anything that can be drawn and updated each frame.
- `Collidable` represents objects that can be hit by a ball.
- `GameEnvironment` keeps the active collidable objects and finds the closest collision for a ball trajectory.
- `Block` uses the listener pattern through `HitNotifier` and `HitListener`.
- `BlockRemover`, `BallRemover`, and `ScoreTrackingListener` respond to hit events without putting all game rules inside `Block`.
- `SpriteCollection` centralizes drawing and time updates for all active sprites.

## Continuous Integration

The repository includes a GitHub Actions workflow that compiles the project on every push and pull request to `main`.

```text
.github/workflows/compile.yml
```

This gives reviewers a quick signal that the project builds successfully in a clean environment.

## Concepts Practiced

- Encapsulation and abstraction
- Interfaces and polymorphism
- Collision detection
- Event handling
- Listener pattern
- Modular object-oriented design

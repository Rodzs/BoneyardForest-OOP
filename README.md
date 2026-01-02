# Boneyard Forest - 2D Platformer Game

A 2D platformer game I made using Java and Swing. The game is set in a dark forest where you fight skeletons and avoid traps while trying to complete each level.

## About the Project

This is a side-scrolling platformer where the player can move around, jump, attack enemies, and collect potions. I made this to practice object-oriented programming and learn more about how games actually work. 

I built everything from scratch using Java - the game loop, collision detection, enemy AI, and all the rendering. The code is organized into different packages based on what they do (entities, game states, levels, etc.) which made it easier to work on different parts without breaking things.

## What's in the Game

**Gameplay Features:**
- Player movement with jumping and attacking
- Enemy skeletons that patrol and chase the player
- Health potions and power potions you can collect
- Spikes and other hazards
- Multiple levels
- Combo attacks (normal and power attack)

**Technical Stuff:**
- Built with pure Java (no game engines)
- Uses object-oriented principles like inheritance and polymorphism
- Game state system for menu, playing, paused, and game over screens
- Custom collision detection for platforms and entities
- Sprite animations using sprite sheets
- Background music and sound effects
- Pause menu with volume controls

## Controls

- **A/D** - Move left and right
- **Spacebar** - Jump
- **Left Click** - Attack
- **Right Click** - Power Attack
- **ESC** - Pause

## How to Run

You need Java JDK 11 or higher installed.

Easiest way is to just double-click one of these:
- `compile_and_run.bat` - compiles everything and runs the game
- `run_game.bat` - runs the game (if you already compiled it)

Or you can compile and run manually:
```bash
javac -d bin -sourcepath src src/main/Main.java
java -cp "bin;res" main.Main
```

## Project Architecture

```
src/
├── main/           - Entry point and core game loop
├── entities/       - Player, enemies, and entity management
├── gamestates/     - State pattern implementation
├── levels/         - Level loading and management
├── objects/        - Interactive game objects (potions, spikes, containers)
├── ui/             - User interface components and overlays
├── Inputs/         - Keyboard and mouse input handlers
├── audio/          - Audio playback system
└── utils/          - Helper classes and constants
```

## What I Learned

Through this project, I gained hands-on experience with:
- Implementing design patterns in real-world applications (State, Manager, Factory patterns)
- Game development fundamentals (game loops, delta time, sprite animations)
- Optimizing rendering performance in Java
- Debugging complex interactions between game systems
- Structuring large codebases for maintainability
is project helped me understand:
- How to use design patterns (State pattern for game states, managers for enemies and objects)
- Game loops and how to make things run at consistent frame rates
- Collision detection and physics
- Working with sprite sheets and animations
- How to structure a larger project so it doesn't become messy
- Debugging when multiple systems interact with each other

## Things I Want to Add

- More enemy types and maybe a boss fight
- Additional levels with different themes
- Save/load system
- Better animations
- More sound effects

## Notes

I originally made this in Eclipse on year 2023-2024 but moved it to VS Code now for portfolio. The game uses only standard Java libraries (Swing and AWT) so it should run anywhere Java is installed without needing to download anything extra.
# Platformer Game

A 2D platformer game built with Java and Swing.

## Prerequisites

- Java JDK 25 (installed at: `C:\Program Files\Java\jdk-25`)
- VS Code with Extension Pack for Java

## How to Run

### Option 1: Using Batch Files (Easiest)
1. Double-click `compile_and_run.bat` to compile and run the game
2. Or double-click `run_game.bat` if already compiled

### Option 2: Using VS Code
1. Open this folder in VS Code
2. Open `src/main/Main.java`
3. Click the "Run" button above the `main` method
4. Or press `F5` to debug

### Option 3: Using Terminal in VS Code
```powershell
# Set Java environment
$env:JAVA_HOME = "C:\Program Files\Java\jdk-25"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"

# Compile
javac -d bin -sourcepath src (Get-ChildItem -Path src -Recurse -Filter *.java).FullName

# Run
java -cp "bin;res" main.Main
```

## Permanent Java Setup

To add Java to your system PATH permanently:

1. Press `Win + X` and select "System"
2. Click "Advanced system settings"
3. Click "Environment Variables"
4. Under "System variables", find "Path" and click "Edit"
5. Click "New" and add: `C:\Program Files\Java\jdk-25\bin`
6. Click "OK" on all windows
7. Restart VS Code

## Controls

- **A/D**: Move left/right
- **Space**: Jump
- **Left Click**: Attack
- **Right Click**: Power Attack
- **ESC**: Pause menu

## Game Features

- Multiple levels
- Enemy AI (Skeletons)
- Power-ups (Health and Power potions)
- Attack combos
- Background music and sound effects
- Pause menu with volume controls

## Project Structure

```
Platformer/
├── src/              # Java source files
│   ├── main/        # Main game classes
│   ├── entities/    # Player and enemies
│   ├── gamestates/  # Game state management
│   ├── levels/      # Level management
│   ├── objects/     # Game objects (potions, spikes, etc.)
│   ├── ui/          # UI components
│   ├── utils/       # Utility classes
│   ├── Inputs/      # Input handlers
│   └── audio/       # Audio player
├── res/             # Resources (images, sounds, levels)
└── bin/             # Compiled classes (generated)
```

## Troubleshooting

**Error: "java is not recognized"**
- Make sure Java is installed and added to PATH (see Permanent Java Setup above)

**VS Code shows errors but game runs**
- Run: `Ctrl+Shift+P` → "Java: Clean Java Language Server Workspace"
- Reload VS Code

**Game doesn't start**
- Make sure the `res` folder contains all game assets
- Check that the `bin` folder exists and contains compiled classes

## Notes

- Originally created in Eclipse IDE
- Migrated to VS Code
- `module-info.java` has been disabled for VS Code compatibility

# The Last of Us: Legacy - Java Game Project

A comprehensive turn-based survival strategy game developed as part of the **German University in Cairo** programming course. This project demonstrates advanced Java programming concepts including Object-Oriented Programming (OOP), GUI development, exception handling, and game state management.

## 🎓 Educational Context

This project was developed across **two major milestones**:
- **Milestone 2**: Console-based game engine with complete OOP implementation
- **Milestone 3**: Full GUI implementation using JavaFX (not Swing as originally planned)

## 🎮 Game Overview

"The Last of Us: Legacy" is a tactical survival game where players control heroes in a post-apocalyptic world overrun by zombies. The game features a 15x15 grid map with fog of war mechanics, turn-based gameplay, and multiple hero classes with unique abilities.

### Core Game Mechanics
- **Turn-based Strategy**: Action point system with hero and zombie phases
- **Fog of War**: Limited visibility around heroes (adjacent cells only)
- **Character Classes**: Three distinct hero types with special abilities
- **Resource Management**: Supplies, vaccines, and action points
- **Combat System**: Adjacent-only attacks with defensive mechanics

## 🚀 Features

### Game Engine (Milestone 2)
- **Complete OOP Implementation**: Inheritance, encapsulation, and polymorphism
- **Exception Handling**: Comprehensive error management for invalid actions
- **Game State Management**: Win/loss conditions, turn progression, character lifecycle
- **Adjacency System**: 8-directional movement and combat (horizontal, vertical, diagonal)
- **Collectible System**: Vaccines and supplies with inventory management

### GUI Implementation (Milestone 3)
- **JavaFX Interface**: Modern, responsive user interface
- **Hero Selection Screen**: Choose from available hero roster
- **Interactive Game Board**: Visual representation of the 15x15 map
- **Action Controls**: Buttons for movement, attacks, special abilities, and item usage
- **Real-time Feedback**: Live updates of hero stats, inventory, and game state
- **Error Handling**: Graceful exception display without game crashes

### Hero Classes

#### 🥊 Fighter
- **Joel Miller**: 140 HP, 5 actions, 30 attack damage
- **David**: 150 HP, 4 actions, 35 attack damage
- **Special Ability**: Enhanced combat damage against zombies

#### 🏥 Medic
- **Ellie Williams**: 110 HP, 6 actions, 15 attack damage
- **Bill**: 100 HP, 7 actions, 10 attack damage
- **Henry Burell**: 105 HP, 6 actions, 15 attack damage
- **Special Ability**: Can cure infected heroes using vaccines and restore full HP

#### 🗺️ Explorer
- **Tess**: 80 HP, 6 actions, 20 attack damage
- **Riley Abel**: 90 HP, 5 actions, 25 attack damage
- **Tommy Miller**: 95 HP, 5 actions, 25 attack damage
- **Special Ability**: Extended visibility range and enhanced exploration

### Game Elements
- **Zombies**: Hostile enemies with AI behavior that spawn randomly
- **Supplies**: Restore health and provide resources for special abilities
- **Vaccines**: Cure infected heroes and serve as win condition
- **Traps**: Environmental hazards that damage heroes when stepped on
- **Fog of War**: Only cells adjacent to heroes are visible

## 🛠️ Installation & Setup

### Prerequisites
- **Java 8 or higher** (JavaFX included in Java 8-10)
- **JavaFX Runtime** (separate installation required for Java 11+)
- **IDE Support**: Eclipse, IntelliJ IDEA, or any Java IDE

### Running the Game

#### Method 1: Command Line
```bash
# Compile the project
javac -cp "src" src/views/Main.java

# Run the game
java -cp "src" views.Main
```

#### Method 2: IDE Setup
1. Import the project into your preferred Java IDE
2. Ensure JavaFX is properly configured in your IDE
3. Set the source folder to `src/`
4. Run the `Main.java` file in the `src/views` package

### Project Structure
```
Milestone2-Solution/
├── src/
│   ├── engine/
│   │   └── Game.java                    # Core game engine and state management
│   ├── model/
│   │   ├── characters/                  # Hero, zombie, and character classes
│   │   │   ├── Hero.java               # Abstract base class for all heroes
│   │   │   ├── Fighter.java            # Fighter hero implementation
│   │   │   ├── Medic.java              # Medic hero implementation
│   │   │   ├── Explorer.java           # Explorer hero implementation
│   │   │   ├── Zombie.java             # Enemy AI and behavior
│   │   │   └── Character.java          # Base character class
│   │   ├── collectibles/               # Item system
│   │   │   ├── Collectible.java        # Interface for collectible items
│   │   │   ├── Supply.java             # Health restoration items
│   │   │   └── Vaccine.java            # Cure items for win condition
│   │   └── world/                      # Map and cell system
│   │       ├── Cell.java               # Base cell class
│   │       ├── CharacterCell.java      # Cells containing characters
│   │       ├── CollectibleCell.java    # Cells containing items
│   │       └── TrapCell.java           # Hazard cells
│   ├── views/
│   │   └── Main.java                   # JavaFX application and GUI controller
│   └── exceptions/                     # Custom exception classes
│       ├── GameActionException.java
│       ├── InvalidTargetException.java
│       ├── MovementException.java
│       ├── NoAvailableResourcesException.java
│       └── NotEnoughActionsException.java
├── Heroes.csv                          # Hero configuration data
├── bin/                               # Compiled classes
└── Various image assets               # Game sprites and UI elements
```

## 🎯 How to Play

### Game Start
1. **Hero Selection**: Choose your starting hero from the available roster
2. **Map Initialization**: Game spawns 5 vaccines, 5 supplies, 5 traps, and 10 zombies
3. **Hero Placement**: Your hero starts in the bottom-left cell of the map

### Turn Structure
1. **Hero Phase**: Use action points to:
   - **Move** (1 AP): Navigate to adjacent cells
   - **Attack** (1 AP): Combat adjacent zombies
   - **Use Special** (1 Supply): Activate hero-specific abilities
   - **Cure** (1 AP + 1 Vaccine): Cure adjacent infected heroes
2. **Zombie Phase**: All zombies automatically move and attack
3. **End Turn**: Action points refresh, new zombie spawns, visibility updates

### Victory Conditions
- **Win**: Collect all vaccines on the map
- **Lose**: All heroes die

### Controls
- **Arrow Keys**: Move hero
- **Mouse**: Click buttons for actions and UI interaction
- **Special Abilities**: Use hero-specific abilities via GUI buttons

## 🎨 Technical Implementation

### Architecture Patterns
- **MVC (Model-View-Controller)**: Clear separation of game logic and UI
- **OOP Principles**: Inheritance, encapsulation, polymorphism throughout
- **Exception Handling**: Comprehensive error management system
- **State Management**: Centralized game state in `Game` class

### Key Design Decisions
- **Adjacency System**: 8-directional movement and combat for strategic depth
- **Action Point System**: Resource management for balanced gameplay
- **Fog of War**: Limited visibility creates exploration and strategy elements
- **Class Hierarchy**: Extensible character system with clear inheritance

### Exception Handling
The game implements comprehensive exception handling for:
- **MovementException**: Invalid movement attempts
- **NotEnoughActionsException**: Insufficient action points
- **InvalidTargetException**: Invalid attack targets
- **NoAvailableResourcesException**: Missing required resources
- **GameActionException**: General game rule violations

## 📚 Educational Value

This project demonstrates mastery of:
- **Object-Oriented Programming**: Inheritance, encapsulation, polymorphism
- **GUI Development**: JavaFX implementation with event handling
- **Exception Handling**: Comprehensive error management
- **Game State Management**: Complex state transitions and validation
- **File I/O**: CSV data loading and configuration management
- **Design Patterns**: MVC architecture and interface implementation

## 🐛 Known Limitations

- **Fullscreen Mode**: Game runs in fullscreen by default
- **JavaFX Dependency**: Requires JavaFX runtime for execution
- **Single Player**: Limited to single-player experience
- **Fixed Map Size**: 15x15 grid cannot be modified
- **Educational Scope**: Designed for learning rather than commercial use

## 🤝 Contributing

This is an educational project developed for the German University in Cairo programming course. The codebase serves as a comprehensive example of:
- Advanced Java programming concepts
- Game development principles
- GUI implementation best practices
- Software engineering methodologies

## 📄 License

This project is created for educational purposes as part of the German University in Cairo programming course curriculum.

---

**🎓 Academic Project | 🎮 Game Development | 💻 Java Programming**

*Developed with passion for learning and game design!* 🧟‍♂️💊 
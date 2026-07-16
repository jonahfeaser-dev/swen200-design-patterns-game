# Aliens vs. Humans: A Design Patterns Simulation

A Java Swing turn-based game built as the final group project for **SWEN 200 (Design Patterns)** at Shippensburg University. The assignment: apply the object-oriented design patterns covered in the course to a working game where humans and aliens battle it out on a grid, using weapons, armor, and manual turn-based commands.

Beyond the gameplay, this project was also most of our team's first hands-on experience using Git for a real team workflow — branching, merging, and coordinating changes across three people.

## How it works

Humans and aliens are placed randomly on a grid (`Environment`). You select a character, then issue it commands — turn, move, attack, pick up or drop a weapon, reload — one at a time through a separate controller window. A Swing GUI renders the board and updates as you play.

## Design patterns used

This project was explicitly built to demonstrate the following patterns:

- **State** — `LifeForm` behavior (`NoWeaponState`, `HasWeaponState`, `OutOfAmmoState`, `DeadState`) changes based on context via `AiContext`
- **Command** — Player/AI actions (`MoveCommand`, `AttackCommand`, `ReloadCommand`, `TurnCommand`, `AcquireWeaponCommand`, `DropWeaponCommand`) are encapsulated as objects and dispatched through an `Invoker`
- **Observer** — `GameBoard` and the GUI subscribe to `Environment` changes; simulation objects subscribe to timer ticks via `TimerObserver`
- **Strategy** — Alien recovery behavior is pluggable (`RecoveryLinear`, `RecoveryFractional`, `RecoveryNone`)
- **Decorator** — Weapons can be wrapped with attachments (`Scope`, `Stabilizer`, `PowerBooster`) that modify base behavior (`GenericWeapon`)
- **Singleton** — `Environment` and `GameBoard` each maintain a single shared instance

## Tech stack

- Java, Swing (GUI)
- Gradle (build)
- JUnit 4 (unit tests)
- Checkstyle (style enforcement)

## Running it

```bash
./gradlew build
./gradlew run
```

Or open the project in IntelliJ and run `gui.Gui`'s `main` method directly.

Two windows will open: the game board itself, and a separate "Game Controller" window with directional and action buttons.

## How to play

1. **Select a character** — click any human or alien on the game board to select it
2. **Choose a direction** — on the separate Game Controller window, click North, South, East, or West to set the selected character's facing direction
3. **Move** — click the Move button to move the selected character one space in that direction
4. **Other actions** — with a character selected, you can also PickUp (grab a weapon in the same cell), Reload, Drop (a weapon), or Attack (in the direction you're facing)
5. **Weapons** — colored dots on the board represent weapons lying on the ground. Move a character onto one and use PickUp to grab it.

Gameplay is fully manual — you control whichever character you have selected at any given time by switching selection and issuing commands via the Game Controller window.

## Testing

Unit tests cover the core simulation logic — weapons, states, recovery strategies, and the environment/cell model.

```bash
./gradlew test
```

## Known issues

This was a semester-long coursework project, not a polished shipped product — a few rendering quirks exist around character selection and combat (e.g., a character's icon can occasionally fail to redraw after taking damage until reselected). Left as-is for now.

## Team

Built by Amanda, Madison, and Jonah as a three-person team project.

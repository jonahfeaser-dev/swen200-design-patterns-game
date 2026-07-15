# Aliens vs. Humans: A Design Patterns Simulation

A Java Swing simulation game built as the final group project for **SWEN 200 (Design Patterns)** at Shippensburg University. The assignment: apply the object-oriented design patterns covered in the course to a working simulation where humans and aliens battle it out on a grid, using weapons, armor, and AI-driven behavior.

Beyond the gameplay, this project was also most of our team's first hands-on experience using Git for a real team workflow — branching, merging, and coordinating changes across three people.

## How it works

Humans and aliens are placed randomly on a grid (`Environment`). Each turn, an AI-driven controller (`AiContext`) decides each life form's action based on its current state — searching for a weapon, attacking, reloading, or retreating when out of ammo. A `SimpleTimer` drives the simulation loop, and a Swing GUI renders the board and updates live as the simulation runs.

## Design patterns used

This project was explicitly built to demonstrate the following patterns:

- **State** — `LifeForm` behavior (`NoWeaponState`, `HasWeaponState`, `OutOfAmmoState`, `DeadState`) changes based on context, driven by `AiContext`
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

## Testing

Unit tests cover the core simulation logic — weapons, states, recovery strategies, and the environment/cell model.

```bash
./gradlew test
```

## Team

Built by Amanda, Madison, and Jonah as a three-person team project.

# Game of Life

A Java implementation of Conway's Game of Life built with Spring Boot.

## Rules

Each cell on the grid is either **alive** or **dead**. On every tick:

1. A live cell with fewer than 2 live neighbours dies (underpopulation).
2. A live cell with 2 or 3 live neighbours survives.
3. A live cell with more than 3 live neighbours dies (overpopulation).
4. A dead cell with exactly 3 live neighbours becomes alive (reproduction).

## Project Structure

```
src/main/java/com/chargepoint/gameoflife/
├── model/
│   ├── CellState.java          # ALIVE / DEAD enum
│   ├── Position.java           # (row, col) record
│   └── Universe.java           # Grid holding cell states
├── engine/
│   ├── RuleEngine.java         # Interface: Universe → next Universe
│   └── impl/
│       └── ConwayRuleEngine.java  # Conway rules implementation
├── pattern/
│   └── GliderPattern.java      # Seeds the grid with a Glider
├── renderer/
│   └── ConsoleRenderer.java    # Prints each generation to stdout
├── service/
│   └── SimulationService.java  # Orchestrates the simulation loop
├── GameRunner.java             # CommandLineRunner entry point
└── GameoflifeApplication.java  # Spring Boot main class
```

## Design

| Concern | Component |
|---|---|
| Data | `Universe`, `CellState`, `Position` |
| Rules | `RuleEngine` interface + `ConwayRuleEngine` |
| Seeding | `GliderPattern` |
| Output | `ConsoleRenderer` |
| Orchestration | `SimulationService` |

`RuleEngine` is an interface so alternative rule sets can be plugged in without touching the rest of the application. Spring's dependency injection wires everything together.

## Prerequisites

- Java 21
- Gradle (wrapper included)

## Running

```bash
./gradlew bootRun
```

The simulation runs for 11 generations (0–10) on a 25×25 grid seeded with a Glider pattern. Each generation is printed to the console with a 500 ms delay.

### Sample output

```
Generation : 0
--------------------------------
. . . . . . . . . . . . . .
. . . . . . * . . . . . . .
. . . . . . . * . . . . . .
. . . . . * * * . . . . . .
...
```

Symbols: `*` = alive, `.` = dead.

## Running Tests

```bash
./gradlew test
```

Test reports are written to `build/reports/tests/test/index.html`.

### Test coverage

| Class | What is tested |
|---|---|
| `UniverseTest` | Dimensions, get/set, out-of-bounds behaviour |
| `ConwayRuleEngineTest` | All four rules, still life (block), oscillator (blinker), immutability |
| `GliderPatternTest` | Cell count, exact positions, idempotency |
| `ConsoleRendererTest` | Output symbols, generation label |
| `SimulationServiceTest` | Invocation counts, generation order, no side-effects on input |

## Extending

**Add a new starting pattern** — implement a class with an `apply(Universe)` method and register it as a Spring `@Component`.

**Add new rules** — create a class implementing `RuleEngine` and mark it `@Primary` (or swap the injection point). The rest of the application requires no changes.

**Add a GUI renderer** — create a class with a `render(Universe, int)` signature and substitute it for `ConsoleRenderer` in the Spring context.

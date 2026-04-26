# Game of Life

Conway's Game of Life implemented in Kotlin.

## Demo

![Demo](demo/demo-1.png)

Live cells are shown as 🌹, dead cells as 🥀.

## Rules

- A live cell with 2 or 3 neighbours survives.
- A dead cell with exactly 3 neighbours becomes alive.
- All other cells die or stay dead.

## Build & Run

```bash
./gradlew run
./gradlew test
```

## Usage

```kotlin
val glider = setOf(0 to 1, 1 to 2, 2 to 0, 2 to 1, 2 to 2)
var gen = Generation(glider)
println(gen.print())
gen = gen.nextGeneration()
println(gen.print())
```

Coordinates are `(row, col)` integer pairs.

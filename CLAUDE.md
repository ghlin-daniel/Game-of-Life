# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Commands

```bash
# Build
./gradlew build

# Run tests
./gradlew test

# Run a single test class
./gradlew test --tests "com.guanhaolin.YourTestClass"

# Run main
./gradlew run
```

## Architecture

Single-file Kotlin project (`src/main/kotlin/Main.kt`) implementing Conway's Game of Life.

**`Generation`** — the core data class wrapping a `Set<Pair<Int, Int>>` of live cell coordinates (row, col). On construction it computes a bounding box (`top`/`bottom`/`left`/`right`) expanded by 1 in each direction, which is the search space used by both `nextGeneration()` and `print()`.

- `nextGeneration()` iterates every cell in the bounding box, counts live neighbours via the 8-direction offset set, and applies standard GoL rules (birth at 3, survival at 2–3).
- `print()` renders the grid as emoji (🌹 = alive, 🥀 = dead).

Coordinates are `Pair<row, col>` throughout — first component is row, second is column.

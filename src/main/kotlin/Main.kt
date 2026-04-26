package com.guanhaolin


data class Generation(private val cells: Set<Pair<Int, Int>>) {

  companion object {
    private val directions = setOf(
      Pair(-1, -1),
      Pair(-1, 0),
      Pair(-1, 1),
      Pair(0, -1),
      Pair(0, 1),
      Pair(1, -1),
      Pair(1, 0),
      Pair(1, 1),
    )
  }

  private val left: Int
  private val right: Int
  private val top: Int
  private val bottom: Int

  init {
    val sortedByCol = cells.sortedBy { it.second }
    left = (sortedByCol.firstOrNull()?.second ?: 0) - 1
    right = (sortedByCol.lastOrNull()?.second ?: 0) + 1

    val sortedByRow = cells.sortedBy { it.first }
    top = (sortedByRow.firstOrNull()?.first ?: 0) - 1
    bottom = (sortedByRow.lastOrNull()?.first ?: 0) + 1
  }

  fun nextGeneration(): Generation {
    val newCells = mutableSetOf<Pair<Int, Int>>()

    for (r in top..bottom) {
      for (c in left..right) {
        val location = Pair(r, c)
        val neighbours =
          directions.map { Pair(location.first + it.first, location.second + it.second) }.count { it in cells }
        if (!cells.contains(location)) {
          if (neighbours == 3) {
            newCells.add(location)
          }
        } else {
          if (neighbours == 2 || neighbours == 3) {
            newCells.add(location)
          }
        }
      }
    }

    return Generation(newCells)
  }

  fun print(): String {
    val sb = StringBuilder()

    for (r in top..bottom) {
      for (c in left..right) {
        if (cells.contains(Pair(r, c))) {
          sb.append("\uD83C\uDF39")
        } else {
          sb.append("\uD83E\uDD40")
        }
      }
      sb.append('\n')
    }

    return sb.toString()
  }
}

fun main() {
  val example1 = setOf(0 to 1, 1 to 2, 2 to 0, 2 to 1, 2 to 2)
  val example2 = setOf(0 to 0, 0 to 1, 1 to 0)

  val generation = Generation(example1)
  println(generation.print())

  val nextGeneration = generation.nextGeneration()
  println(nextGeneration.print())
}

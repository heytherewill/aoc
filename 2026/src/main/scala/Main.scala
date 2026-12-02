package com.heytherewill

object Main:
  private val solutions = List[Solution](Day1, Day2)
  private val lineInternalSpace = 39
  private val separationText = "-" * lineInternalSpace

  private def printLineWithPadding(text: String): Unit =
    val totalPadding = lineInternalSpace - text.length
    val halfPadding = totalPadding / 2
    val paddingLeft = " " * halfPadding
    val paddingRight = " " * (totalPadding - halfPadding)
    print(s"|$paddingLeft$text$paddingRight|\n")

  def printTreeSeparator(): Unit =
    print(s"|$separationText|\n")

  def main(args: Array[String]): Unit =
    print("                    -                    \n")
    print("                   ---                   \n")
    print("                 --*----                 \n")
    print("               -------*---               \n")
    print("             ------*---*----             \n")
    print("           ---O----------O----           \n")
    print("         -------*---O-----*-----         \n")
    print("       ----O-----*------*---------       \n")
    print("     ---------O------*-----------*--     \n")
    print("   ------*--------*---------0---------   \n")
    print("  ----------O---------0--------*-------  \n")
    print(" -----------O---------0--------*-------- \n")
    printTreeSeparator()
    printLineWithPadding("Advent of Code 2026")
    printTreeSeparator()
    var day = 1
    for (solution <- solutions)
        printLineWithPadding(s"Day $day: ${solution.name}")
        printTreeSeparator()
        printLineWithPadding(s"I: ${solution.solvePartOne()} | II: ${solution.solvePartTwo()}")
      
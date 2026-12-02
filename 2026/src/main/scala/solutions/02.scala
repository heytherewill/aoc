package com.heytherewill

object Day2 extends Solution:
  private val values = "roygbv"
  private val valuesSortedForDistance = "rvbgyo"
  private def solve(program: String): Long =
    var currentIndex = 0
    program.foldLeft(0)((totalTraveledDistance, instruction) => {
      val instructionIndex = values.indexOf(instruction)
      val traveledDistance = 
        if (currentIndex < instructionIndex) {
            Math.abs(currentIndex - instructionIndex) % 7
        } else {
            Math.abs(currentIndex - (instructionIndex + 6)) % 7
        }

      currentIndex = instructionIndex
      totalTraveledDistance + traveledDistance
    })

  val name: String = "Fulminating Farmland"

  def solvePartOne(): Long =
    val program = readFile(2, 1)
    solve(program)

  def solvePartTwo(): Long =
    val program = readFile(2, 1).sortWith(valuesSortedForDistance.indexOf(_) < valuesSortedForDistance.indexOf(_))
    solve(program)
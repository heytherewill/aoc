package com.heytherewill

object Day1 extends Solution:
  private def solve(sortFunction: ((Int, Int), (Int, Int)) => Boolean): Long =
    val usage = scala.collection.mutable.Map.empty[Int, Int]
    forEachLineInFile(1, 1, (line) => {
      val key = line.toInt
      val currentValue = usage.getOrElse(key, 0)
      usage.update(key, currentValue + 1)
    })
    usage.toSeq.sortWith(sortFunction).map(_._1).take(3).reduce(_ * _)

  val name: String = "Dusty Shed"

  def solvePartOne(): Long =
    solve(_._2 > _._2)

  def solvePartTwo(): Long =
    solve(_._2 < _._2)
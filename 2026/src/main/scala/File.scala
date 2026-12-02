package com.heytherewill

import scala.io.Source
import scala.util.Using

def readFile(day: Int, step: Int): String =
  val resourcePath = f"$day-$step.txt"
  val stream = Option(Thread.currentThread().getContextClassLoader.getResourceAsStream(resourcePath))
    .getOrElse(throw new IllegalArgumentException(s"Resource not found on the classpath: $resourcePath"))

  Source.fromInputStream(stream).mkString

def forEachLineInFile(day: Int, step: Int, fn: String => Unit): Unit =
  val resourcePath = f"$day-$step.txt"
  val stream = Option(Thread.currentThread().getContextClassLoader.getResourceAsStream(resourcePath))
    .getOrElse(throw new IllegalArgumentException(s"Resource not found on the classpath: $resourcePath"))
  
  Using.resource(Source.fromInputStream(stream)) { source =>
    source.getLines().foreach(fn)
  }

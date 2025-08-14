package com.benkio.trianglepath

import cats.effect.IO
import cats.implicits.*

object TriangleReader:

  enum InvalidInput(val cause: String, val throwable: Option[Throwable]) extends Throwable(cause):
    case NonNumericValue(value: String, error: Throwable)
        extends InvalidInput(s"[Error] while trying to parse value: $value to Int", Some(error))
    case WrongNumberOfElements
        extends InvalidInput(
          "[Error] Unexpected number of elements in rows. Each new row should be one value more then the previous one",
          None
        )

  def parseTree(treeLines: List[String]): IO[Map[(Int, Int), Int]] =
    val inputSplitted = treeLines.map(_.split(' ').toList)
    for
      validatedInput: List[List[Int]] <- inputSplitted.traverse(layers =>
        layers.traverse(value => IO(value.toInt).adaptError(e => InvalidInput.NonNumericValue(value, e)))
      )
      _ <- IO.raiseUnless(
        validatedInput
          .map(_.length)
          .foldLeft((0, true)) { case ((previousLength, test), value) => (value, test && previousLength == value - 1) }
          ._2
      )(InvalidInput.WrongNumberOfElements)
      tree = validatedInput.zipWithIndex.flatMap { case (line, y) =>
        line.zipWithIndex.map { case (value, x) => ((x, y), value) }
      }.toMap
    yield tree

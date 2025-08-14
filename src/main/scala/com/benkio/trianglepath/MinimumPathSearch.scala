package com.benkio.trianglepath

import cats.effect.kernel.Ref
import cats.effect.IO

object MinimumPathSearch:

  type VisitedMap = Map[(Int, Int), List[Int]]

  def search(tree: Map[(Int, Int), Int]): IO[List[Int]] =
    val initialIndex = (0, 0)
    for
      visitedRef <- Ref.of[IO, VisitedMap](Map.empty)
      _          <- searchAtIndex(initialIndex, tree, visitedRef)
      visitedMap <- visitedRef.get
    yield visitedMap(initialIndex)

  private def searchAtIndex(index: (Int, Int), tree: Map[(Int, Int), Int], visitedRef: Ref[IO, VisitedMap]): IO[Unit] =
    visitedRef.get.flatMap(visited =>
      visited
        .get(index)
        .map(_ => IO.unit)
        .getOrElse(innerSearchAtIndex(index, tree, visitedRef))
    )

  private def innerSearchAtIndex(
      index: (Int, Int),
      tree: Map[(Int, Int), Int],
      visitedRef: Ref[IO, VisitedMap]
  ): IO[Unit] =
    tree
      .get(index)
      .map(value => {
        val (indexX, indexY) = index
        val leftIndex        = (indexX, indexY + 1)
        val rightIndex       = (indexX + 1, indexY + 1)
        for
          _       <- searchAtIndex(leftIndex, tree, visitedRef)
          _       <- searchAtIndex(rightIndex, tree, visitedRef)
          visited <- visitedRef.get
          leftMinimumPath  = visited.get(leftIndex).getOrElse(List.empty)
          rightMinimumPath = visited.get(rightIndex).getOrElse(List.empty)
          _ <- visitedRef.update(v =>
            if leftMinimumPath.sum <= rightMinimumPath.sum then {
              v + ((index, value :: leftMinimumPath))
            } else {
              v + ((index, value :: rightMinimumPath))
            }
          )
        yield ()
      })
      .getOrElse(visitedRef.update(visited => visited + ((index, List.empty))))
end MinimumPathSearch

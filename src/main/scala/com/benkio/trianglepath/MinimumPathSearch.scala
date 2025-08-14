package com.benkio.trianglepath

import cats.effect.kernel.Ref
import cats.effect.IO
import org.typelevel.log4cats.Logger

object MinimumPathSearch:

  type VisitedMap = Map[(Int, Int), List[Int]]

  def search(tree: Map[(Int, Int), Int])(using logger: Logger[IO]): IO[List[Int]] =
    val initialIndex = (0, 0)
    for
      _          <- logger.debug("[MinimumPathSearch] Start Searching the Minimum Path")
      visitedRef <- Ref.of[IO, VisitedMap](Map.empty)
      _          <- searchAtIndex(initialIndex, tree, visitedRef)
      visitedMap <- visitedRef.get
    yield visitedMap(initialIndex)

  private def searchAtIndex(index: (Int, Int), tree: Map[(Int, Int), Int], visitedRef: Ref[IO, VisitedMap])(using
      logger: Logger[IO]
  ): IO[Unit] =
    visitedRef.get.flatMap(visited =>
      visited
        .get(index)
        .map(_ => logger.debug(s"[MinimumPathSearch] Value at index $index memoized"))
        .getOrElse(innerSearchAtIndex(index, tree, visitedRef))
    )

  private def innerSearchAtIndex(
      index: (Int, Int),
      tree: Map[(Int, Int), Int],
      visitedRef: Ref[IO, VisitedMap]
  )(using logger: Logger[IO]): IO[Unit] =
    tree
      .get(index)
      .map(value => {
        val (indexX, indexY) = index
        val leftIndex        = (indexX, indexY + 1)
        val rightIndex       = (indexX + 1, indexY + 1)
        for
          _ <- logger.debug(s"[MinimumPathSearch] Computing Subtree Minimum Path at index $leftIndex and $rightIndex")
          _ <- searchAtIndex(leftIndex, tree, visitedRef)
          _ <- searchAtIndex(rightIndex, tree, visitedRef)
          visited <- visitedRef.get
          leftMinimumPath  = visited.get(leftIndex).getOrElse(List.empty)
          rightMinimumPath = visited.get(rightIndex).getOrElse(List.empty)
          _ <- logger.debug(s"[MinimumPathSearch] Updating Minimum Path for index $index")
          _ <- visitedRef.update(v =>
            if leftMinimumPath.sum <= rightMinimumPath.sum then {
              v + ((index, value :: leftMinimumPath))
            } else {
              v + ((index, value :: rightMinimumPath))
            }
          )
        yield ()
      })
      .getOrElse(
        logger.debug(s"[MinimumPathSearch] value at index $index not found in the tree") >> visitedRef
          .update(visited => visited + ((index, List.empty)))
      )
end MinimumPathSearch

package com.benkio.trianglepath

object MinimumPathSearch:

  type VisitedMap = Map[(Int,Int), List[Int]]

  def search(tree: Map[(Int,Int), Int]): List[Int] =
    val initialIndex = (0,0)
    val visitedMap = searchAtIndex(initialIndex, tree, Map.empty)
    visitedMap(initialIndex)

  private def searchAtIndex(index: (Int, Int), tree: Map[(Int,Int), Int], visited: VisitedMap) : VisitedMap =
    Option.when(visited.contains(index))({
      println(s"[MinimumPathSearch] memorized index: ${index}") 
      visited
    }).getOrElse(
    tree.get(index)
      .map(value => {
        println(s"[MinimumPathSearch] Eval index: ${index}") 
        val (indexX, indexY) = index
        val leftIndex = (indexX, indexY+1)
        val rightIndex = (indexX+1, indexY+1)
        val leftVisited =  searchAtIndex(leftIndex,tree, visited)
        val rightVisited = searchAtIndex(rightIndex,tree, leftVisited)
        val leftMinimumPath = rightVisited.get(leftIndex).getOrElse(List.empty)
        val rightMinimumPath = rightVisited.get(rightIndex).getOrElse(List.empty)
        if (leftMinimumPath.sum <= rightMinimumPath.sum) {
          visited + ((index, value :: leftMinimumPath))
        } else {
          visited + ((index,  value :: rightMinimumPath))
        }
    }).getOrElse(visited + ((index, List.empty))))

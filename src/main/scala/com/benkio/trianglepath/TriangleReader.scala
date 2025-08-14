package com.benkio.trianglepath

import cats.effect.IO
import com.benkio.trianglepath.model.Tree

object TreeReader:

  def parseTree(treeLines: List[String]): IO[Tree] =
    val x = treeLines.map(_.split("\\s+").toList)
    println(s"[TriangleReader] x: ${x}")
    ???

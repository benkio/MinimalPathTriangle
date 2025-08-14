package com.benkio.trianglepath.model

enum Tree:
  case Node(value: Int, left: Tree, right: Tree) extends Tree
  case EmptyNode                                 extends Tree

package com.benkio.trianglepath

import scala.io.Source
import cats.effect.IO
import cats.effect.Resource

object TestCases:

  val smallTestFile =
    Resource.make(IO(Source.fromURL(getClass.getResource("/data_small.txt"))))(source => IO(source.close()))
  val bigTestFile =
    Resource.make(IO(Source.fromURL(getClass.getResource("/data_big.txt"))))(source => IO(source.close()))


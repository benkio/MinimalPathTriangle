package com.benkio.trianglepath

import cats.effect.IO
import cats.effect.Resource
import org.typelevel.log4cats.noop.NoOpLogger
import org.typelevel.log4cats.Logger

import scala.io.Source

object TestCases:

  given Logger[IO] = NoOpLogger[IO]

  val smallTestFile =
    Resource.make(IO(Source.fromURL(getClass.getResource("/data_small.txt"))))(source => IO(source.close()))
  val bigTestFile =
    Resource.make(IO(Source.fromURL(getClass.getResource("/data_big.txt"))))(source => IO(source.close()))

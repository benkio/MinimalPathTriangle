package com.benkio.trianglePath

import cats.effect.ExitCode
import cats.effect.IO
import cats.effect.IOApp
import org.typelevel.log4cats.slf4j.Slf4jLogger
import org.typelevel.log4cats.Logger
import fs2.io.stdinUtf8

object Main extends IOApp {
  given logger: Logger[IO] = Slf4jLogger.getLogger[IO]

  def run(args: List[String]): IO[ExitCode] =
    for
      _ <- logger.info("[TrianglePath] Start App")
      input <- stdinUtf8[IO](1024).map(line => line.split("\\w").map(_.trim)).compile.toList
      _ <- IO.println(s"""Hello World! ${input.mkString("-")}""")
    yield ExitCode.Success
}

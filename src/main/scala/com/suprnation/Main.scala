package com.suprnation

import cats.effect.ExitCode
import cats.effect.IO
import cats.effect.IOApp
import org.typelevel.log4cats.slf4j.Slf4jLogger
import org.typelevel.log4cats.Logger

object Main extends IOApp {
  given logger: Logger[IO] = Slf4jLogger.getLogger[IO]

  def run(args: List[String]): IO[ExitCode] =
    logger.info("[SuprnationTest] Start App") >> IO.println("Hello World!") >> IO.pure(ExitCode.Success)
}

package com.benkio.trianglepath

import cats.effect.ExitCode
import cats.effect.IO
import cats.effect.IOApp
import fs2.Stream
import org.typelevel.log4cats.slf4j.Slf4jLogger
import org.typelevel.log4cats.Logger

object Main extends IOApp {
  given logger: Logger[IO] = Slf4jLogger.getLogger[IO]

  def run(args: List[String]): IO[ExitCode] =
    for
      _             <- logger.info("[TrianglePath] Start App")
      rawInputLines <- Stream
        .repeatEval(IO.readLine.handleError(_ => ""))
        .takeWhile(_.nonEmpty)
        .compile
        .toList
      _           <- logger.debug(s"[TrianglePath] received Input $rawInputLines")
      tree        <- TriangleReader.parseTree(rawInputLines)
      minimumPath <- MinimumPathSearch.search(tree)
      _           <- IO.println(s"""Minimal path is: ${minimumPath.mkString(" + ")} = ${minimumPath.sum}""")
    yield ExitCode.Success
}

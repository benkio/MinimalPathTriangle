package com.benkio.trianglepath

import cats.effect.IO
import weaver.*
import weaver.scalacheck.*

import scala.concurrent.duration.*

import TestCases.*
import TestCases.given

object MinimumPathSerachSpec extends SimpleIOSuite with Checkers {

  test("small data should return the expected value") {
    smallTestFile.use(smallTestFileInput =>
      TriangleReader
        .parseTree(smallTestFileInput.getLines.toList)
        .flatMap(MinimumPathSearch.search)
        .map(result => expect.same(result.sum, 50)) // We know the number of values)
    )
  }

  test("big data should return in a reasonable amount of time") {
    bigTestFile
      .use(smallTestFileInput =>
        TriangleReader
          .parseTree(smallTestFileInput.getLines.toList)
          .flatMap(MinimumPathSearch.search)
      )
      .race(IO.sleep(1.minute))
      .map(result =>
        matches(result) { case Left(result) =>
          expect.same(result.sum, 2000) // We know the number of values)
        }
      )
  }
}

package com.benkio.trianglepath

import org.scalacheck.Gen
import weaver.*
import weaver.scalacheck.*

import Generators.*
import TestCases.*
import TestCases.given

object TriangleReaderSpec extends SimpleIOSuite with Checkers {

  test("Ensure a valid input is parsed correctly") {
    forall(validTriangleInputGen) { validTriangleInput =>
      TriangleReader.parseTree(validTriangleInput).attempt.map(result => expect(result.isRight))
    }
  }

  test("Ensure an invalid input fails") {
    forall(Gen.nonEmptyListOf[String](Gen.alphaStr)) { (invalidTriangleInput: List[String]) =>
      TriangleReader.parseTree(invalidTriangleInput).attempt.map(result => expect(result.isLeft))
    }
  }

  test("small and big data should be parsable") {
    smallTestFile.use(smallTestFileInput =>
      TriangleReader
        .parseTree(smallTestFileInput.getLines.toList)
        .attempt
        .map(result =>
          matches(result) { case Right(resultMap) =>
            expect.same(resultMap.size, 1275) // We know the number of values
          }
        )
    ) >>
      bigTestFile.use(smallTestFileInput =>
        TriangleReader
          .parseTree(smallTestFileInput.getLines.toList)
          .attempt
          .map(result =>
            matches(result) { case Right(resultMap) =>
              expect.same(resultMap.size, 2001000) // We know the number of values
            }
          )
      )
  }
}

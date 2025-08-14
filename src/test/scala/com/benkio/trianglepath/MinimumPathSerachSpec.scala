package com.benkio.trianglepath

import cats.effect.IO
import cats.effect.Resource
//import org.scalacheck.Gen
import weaver.*
import weaver.scalacheck.*

import scala.io.Source

//import Generators.*

object MinimumPathSerachSpec extends SimpleIOSuite with Checkers {

  val smallTestFile =
    Resource.make(IO(Source.fromURL(getClass.getResource("/data_small.txt"))))(source => IO(source.close()))
  val bigTestFile =
    Resource.make(IO(Source.fromURL(getClass.getResource("/data_big.txt"))))(source => IO(source.close()))

  // test("Ensure a valid input is parsed correctly") {
  //   forall(validTriangleInputGen) { validTriangleInput =>
  //     TriangleReader.parseTree(validTriangleInput).attempt.map(result => expect(result.isRight))
  //   }
  // }

  // test("Ensure an invalid input fails") {
  //   forall(Gen.nonEmptyListOf[String](Gen.alphaStr)) { (invalidTriangleInput: List[String]) =>
  //     TriangleReader.parseTree(invalidTriangleInput).attempt.map(result => expect(result.isLeft))
  //   }
  // }

  test("small data should return the expected value") {
    smallTestFile.use(smallTestFileInput =>
      TriangleReader
        .parseTree(smallTestFileInput.getLines.toList)
        .map(result => {
          expect.same(MinimumPathSearch.search(result), 1275) // We know the number of values
        })
    ) // >>
      // bigTestFile.use(smallTestFileInput =>
      //   TriangleReader
      //     .parseTree(smallTestFileInput.getLines.toList)
      //     .attempt
      //     .map(result => {
      //       expect(result.isRight) &&
      //       expect.same(result.getOrElse(Map.empty).size, 2001000) // We know the number of values
      //     })
      // )
  }
}

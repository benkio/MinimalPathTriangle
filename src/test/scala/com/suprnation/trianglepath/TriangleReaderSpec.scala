package com.suprnation.trianglepath

import weaver._
import weaver.scalacheck._
import Generators.*

object TriangleReaderSpec extends SimpleIOSuite with Checkers {

  test("Ensure a valid input is parsed correctly") {

    forall(validTriangleInputGen) { validTriangleInputGen =>
      expect(validTriangleInputGen == List(List(1)))
    }
  }

}

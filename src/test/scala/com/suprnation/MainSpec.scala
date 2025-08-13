package com.suprnation

import munit.ScalaCheckSuite
import org.scalacheck.Prop._

class MainSpec extends ScalaCheckSuite {

  property("boolean is boolean") {
    forAll { (b: Boolean) =>
      b == b
    }
  }
}

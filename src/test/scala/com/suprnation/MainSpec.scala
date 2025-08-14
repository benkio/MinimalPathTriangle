package com.benkio

import munit.ScalaCheckSuite
import org.scalacheck.Prop.*

class MainSpec extends ScalaCheckSuite {

  property("boolean is boolean") {
    forAll { (b: Boolean) =>
      b == b
    }
  }
}

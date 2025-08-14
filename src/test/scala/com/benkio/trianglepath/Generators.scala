package com.benkio.trianglepath

import org.scalacheck.Gen

// import cats.implicits.*
import scala.jdk.CollectionConverters.*

object Generators:

  val validTriangleInputGen: Gen[List[String]] =
    for {
      numOfLayers <- Gen.posNum[Int]
      layers      <- Gen.sequence(
        (1 to numOfLayers).toList.map(n => Gen.listOfN[Int](n, Gen.posNum[Int]).map(_.mkString(" ")))
      )
    } yield layers.asScala.toList

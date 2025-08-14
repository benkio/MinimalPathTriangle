package com.suprnation.trianglepath

import org.scalacheck.Gen
// import cats.implicits.*
import scala.jdk.CollectionConverters.*

object Generators:

  val validTriangleInputGen: Gen[List[String]] =
    for {
      numOfLayers <- Gen.posNum[Int]
      _ = println(s"[Generators] numOfLayers: ${numOfLayers}") 
      layers <- Gen.sequence((1 to numOfLayers).toList.map(n => Gen.listOfN[Int](n, Gen.posNum[Int]).map(_.toString)))
    } yield layers.asScala.toList

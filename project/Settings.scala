import sbt.*

import Dependencies.*
import Keys.*

object Settings {

  lazy val settings = Seq(
    name                     := "suprnation-test",
    organization             := "com.suprnation",
    version                  := "0.0.1",
    scalaVersion             := "3.7.2",
    publishMavenStyle        := true,
    semanticdbEnabled        := true,
    semanticdbCompilerPlugin := {
      ("org.scalameta" % "semanticdb-scalac" % "4.7.8")
        .cross(CrossVersion.full)
    },
    fork                   := true,
    Test / publishArtifact := false,
    libraryDependencies    := RootDependencies
  )
}

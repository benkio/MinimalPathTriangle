import sbt.*
import sbtassembly.AssemblyPlugin.autoImport.*

import Dependencies.*
import Keys.*

object Settings {

  lazy val settings = Seq(
    name                     := "triangle-path",
    organization             := "com.benkio",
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

  lazy val assemblySettings = Seq(
    assembly / assemblyJarName       := name.value + ".jar",
    assembly / assemblyMergeStrategy := {
      case PathList("META-INF", xs @ _*) if xs.exists(_.contains("slf4j")) => MergeStrategy.first
      case PathList("META-INF", xs @ _*)                                   => MergeStrategy.discard
      case "application.conf"                                              => MergeStrategy.concat
      case x                                                               => MergeStrategy.first
    }
  )
}

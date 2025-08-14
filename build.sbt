// GLOBAL SETTINGS

name                     := "trianglepath"
organization             := "com.benkio"
ThisBuild / scalaVersion := "3.7.2"
ThisBuild / scalacOptions ++= Seq("-java-output-version", "21")

Global / onChangedBuildSource := ReloadOnSourceChanges

// SCoverage
coverageEnabled          := true
coverageFailOnMinimum    := true
coverageMinimumStmtTotal := 87 // TODO: INCREASE THIS

addCommandAlias("fix", ";scalafixAll; scalafmtAll; scalafmtSbt")
addCommandAlias(
  "check",
  "checkJsonFiles; undeclaredCompileDependenciesTest; scalafmtSbtCheck; scalafmtCheck; Test/scalafmtCheck"
)
addCommandAlias(
  "validate",
  ";clean; compile; fix; coverage; test; coverageAggregate"
)
// PROJECTS

lazy val trianglePath =
  Project("trianglepath", file("."))
    .settings(Settings.settings *)
    .settings(Settings.assemblySettings)

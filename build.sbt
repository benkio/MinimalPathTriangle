// GLOBAL SETTINGS

name                     := "sBots"
organization             := "com.suprnation"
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

// PROJECTS

lazy val suprNationTest =
  Project("suprnationtest", file("."))
    .settings(Settings.settings *)

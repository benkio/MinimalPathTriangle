import sbt.*

import Keys.*

object Dependencies {

  lazy val versions = new {
    val cats              = "2.13.0"
    val catsEffectVersion = "3.6.3"
    val log4cats          = "2.7.1"
    val slf4j             = "2.0.17"
    val munit             = "1.1.1"
    val munitCatsEffect   = "2.1.0"
    val munitScalaCheck   = "1.1.0"
    val pureConfig        = "0.17.9"
  }

  lazy val libs = new {

    val catsCore        = "org.typelevel"         %% "cats-core"         % versions.cats
    val catsEffect      = "org.typelevel"         %% "cats-effect"       % versions.catsEffectVersion
    val log4cats        = "org.typelevel"         %% "log4cats-slf4j"    % versions.log4cats
    val slf4jApi        = "org.slf4j"              % "slf4j-api"         % versions.slf4j
    val slf4jSimple     = "org.slf4j"              % "slf4j-simple"      % versions.slf4j
    val munit           = "org.scalameta"         %% "munit"             % versions.munit           % "test"
    val munitCatsEffect = "org.typelevel"         %% "munit-cats-effect" % versions.munitCatsEffect % "test"
    val munitScalaCheck = "org.scalameta" %% "munit-scalacheck" % versions.munitScalaCheck % Test
    val pureConfig      = "com.github.pureconfig" %% "pureconfig"        % versions.pureConfig
    val pureConfigCore  = "com.github.pureconfig" %% "pureconfig-core"   % versions.pureConfig
  }

  val RootDependencies: Seq[ModuleID] =
    Seq(
      libs.pureConfigCore,
      libs.catsCore,
      libs.catsEffect,
      libs.log4cats,
      libs.slf4jApi,
      libs.slf4jSimple,
      libs.munit,
      libs.munitCatsEffect,
      libs.munitScalaCheck,
    )
}

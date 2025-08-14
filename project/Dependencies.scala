import sbt.*

import Keys.*

object Dependencies {

  lazy val versions = new {
    val cats              = "2.13.0"
    val catsEffectVersion = "3.6.3"
    val fs2               = "3.12.0"
    val log4cats          = "2.7.1"
    val pureConfig        = "0.17.9"
    val weaver            = "0.9.3"
    val slf4j             = "2.0.17"
  }

  lazy val libs = new {
    val catsCore         = "org.typelevel"         %% "cats-core"         % versions.cats
    val catsEffect       = "org.typelevel"         %% "cats-effect"       % versions.catsEffectVersion
    val fs2Core          = "co.fs2"                %% "fs2-core"          % versions.fs2
    val log4catsSlf4j    = "org.typelevel"         %% "log4cats-slf4j"    % versions.log4cats
    val log4catsNoop     = "org.typelevel"         %% "log4cats-noop"     % versions.log4cats
    val pureConfig       = "com.github.pureconfig" %% "pureconfig"        % versions.pureConfig
    val pureConfigCore   = "com.github.pureconfig" %% "pureconfig-core"   % versions.pureConfig
    val slf4jApi         = "org.slf4j"              % "slf4j-api"         % versions.slf4j
    val slf4jSimple      = "org.slf4j"              % "slf4j-simple"      % versions.slf4j
    val weaver           = "org.typelevel"         %% "weaver-cats"       % versions.weaver % Test
    val weaverScalacheck = "org.typelevel"         %% "weaver-scalacheck" % versions.weaver % Test
  }

  val RootDependencies: Seq[ModuleID] =
    Seq(
      libs.catsCore,
      libs.catsEffect,
      libs.fs2Core,
      libs.log4catsSlf4j,
      libs.log4catsNoop,
      libs.pureConfigCore,
      libs.slf4jApi,
      libs.slf4jSimple,
      libs.weaver,
      libs.weaverScalacheck
    )
}

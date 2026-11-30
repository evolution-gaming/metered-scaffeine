name := "metered-scaffeine"

organization := "com.evolutiongaming"

homepage := Some(uri("https://github.com/evolution-gaming/metered-scaffeine"))

startYear := Some(2017)

organizationName := "Evolution"

organizationHomepage := Some(uri("https://evolution.com"))

scalaVersion := crossScalaVersions.value.head

crossScalaVersions := Seq("3.3.9", "2.13.18")

ThisBuild / versionScheme := Some("early-semver")

Compile / doc / scalacOptions ++= Seq("-groups", "-implicits", "-no-link-warnings")

scalacOptions -= "-Xfatal-warnings"
scalacOptions += "-Werror"

publishTo := Some(Resolver.evolutionReleases)

libraryDependencies ++= Seq(
  "com.github.blemale" %% "scaffeine" % "5.3.0",
  "com.evolutiongaming" %% "executor-tools" % "1.0.5",
  "io.prometheus" % "prometheus-metrics-core" % "1.10.0",
  "org.scalatest" %% "scalatest" % "3.2.20" % Test,
)

licenses := Seq(("MIT", uri("https://opensource.org/licenses/MIT")))

// 5.0.0 replaces the Prometheus simpleclient 0.x with the client 1.x, which breaks consumers.
// Set back to Compatibility.BinaryCompatible after the release.
versionPolicyIntention := Compatibility.None

addCommandAlias("check", "all scalafmtCheckRepo versionPolicyCheck Compile/doc")
addCommandAlias("fmt", "scalafmtRepo")
addCommandAlias("build", "+all compile testFull")

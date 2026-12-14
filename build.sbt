enablePlugins(ScalaJSPlugin)

name := "course-and-effect"
//organization := "com.wbillingsley"
scalaVersion := "3.9.0"

// Don't automatically call main
scalaJSUseMainModuleInitializer := false

// Doctacular 0.4.0-SNAPSHOT is published to the Maven Central snapshots repository
resolvers += Resolver.sonatypeCentralSnapshots

// For Metals
Global / semanticdbEnabled := true

libraryDependencies ++= Seq(
  "com.wbillingsley" %% "doctacular" % "0.4.0-SNAPSHOT",

  "org.typelevel" %% "cats-core" % "2.10.0"
)


val deployScript = taskKey[Unit]("Copies the fullLinkJS script to deployscripts/")

// Used by CI to get the script out from the .gitignored target directory
// Don't run it locally, or you'll find the script gets loaded twice in index.html!
// (Uncached because it has a side effect: sbt 2 caches tasks by default. The linker output lives under
// the unified target/out/... tree in sbt 2, so ask sbt where it is.)
deployScript := Def.uncached {
  val _ = (Compile / fullLinkJS).value
  IO.copyFile((Compile / fullLinkJS / scalaJSLinkerOutputDirectory).value / "main.js", new java.io.File("deployscripts/compiled.js"))
}

val fastDeployScript = taskKey[Unit]("Copies the fastLinkJS script to deployscripts/")

// Used by CI to get the script out from the .gitignored target directory
// Don't run it locally, or you'll find the script gets loaded twice in index.html!
fastDeployScript := Def.uncached {
  val _ = (Compile / fastLinkJS).value
  IO.copyFile((Compile / fastLinkJS / scalaJSLinkerOutputDirectory).value / "main.js", new java.io.File("deployscripts/compiled.js"))
}

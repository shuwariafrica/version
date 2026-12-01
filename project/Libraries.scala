import sbt.*

object Libraries:
  // sbt 2.1 compiles build definitions with Scala 3.9, so the sbt plugin and everything it depends on (the libraries
  // here and boilerplate) must be built with 3.9 and with dependencies built no later than 3.9.
  val scala3 = "org.scala-lang" %% "scala3-library" % "3.9.0"
  val jdkRelease: Int = 21
  val boilerplate: ModuleID = "africa.shuwari" %% "boilerplate" % "0.15.2"
  val boilerplateEffect: ModuleID = "africa.shuwari" %% "boilerplate-effect" % "0.15.2"
  val jgit: ModuleID = "org.eclipse.jgit" % "org.eclipse.jgit" % "7.8.1.202611041320-r"
  val munit: ModuleID = "org.scalameta" %% "munit" % "1.3.6"
  val scopt: ModuleID = "com.github.scopt" %% "scopt" % "4.2.0"

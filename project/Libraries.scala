import sbt.*

object Libraries:
  // The sbt plugin depends on these, and sbt 2.1 reads plugins with Scala 3.9.
  val scala3 = "org.scala-lang" %% "scala3-library" % "3.9.0"
  val jdkRelease: Int = 21
  val boilerplate: ModuleID = "africa.shuwari" %% "boilerplate" % "0.15.2"
  val boilerplateEffect: ModuleID = "africa.shuwari" %% "boilerplate-effect" % "0.15.2"
  val jgit: ModuleID = "org.eclipse.jgit" % "org.eclipse.jgit" % "8.0.0.202612020050-r"
  val munit: ModuleID = "org.scalameta" %% "munit" % "1.3.6"
  val scopt: ModuleID = "com.github.scopt" %% "scopt" % "4.2.0"

import sbt.*
import sbt.Keys.*
//import sbt.librarymanagement.ModuleID

object BuildLibraries extends AutoPlugin:
  val `sbt-shuwari`: Def.Initialize[ModuleID] = sbtPlugin("africa.shuwari.sbt" % "sbt-shuwari" % "0.16.0")
  val `sbt-scalafix` = sbtPlugin("ch.epfl.scala" % "sbt-scalafix" % "0.14.10")
  val `sbt-dynver` = sbtPlugin("com.github.sbt" % "sbt-dynver" % "5.2.0")
  val `sbt-scalafmt` = sbtPlugin("org.scalameta" % "sbt-scalafmt" % "2.6.2")
  val `sbt-scala-native` = sbtPlugin("org.scala-native" % "sbt-scala-native" % "0.5.13")
  val `sbt-scala-js` = sbtPlugin("org.scala-js" % "sbt-scalajs" % "1.23.0")
  val `sbt-pgp` = sbtPlugin("com.github.sbt" % "sbt-pgp" % "2.4.0")
  val `sbt-buildinfo` = sbtPlugin("com.eed3si9n" % "sbt-buildinfo" % "0.14.0")
  val `sbt-header` = sbtPlugin("com.github.sbt" % "sbt-header" % "5.11.0")
  val `sbt-unidoc` = sbtPlugin("com.github.sbt" % "sbt-unidoc" % "0.6.1")
  val `sbt-mdoc` = sbtPlugin("org.scalameta" % "sbt-mdoc" % "2.10.0")
  val `sbt-bloop` = sbtPlugin("ch.epfl.scala" % "sbt-bloop" % "2.1.3")

  def sbtPlugin(module: ModuleID): Def.Initialize[ModuleID] = Def.setting {
    val sbtV = (pluginCrossBuild / sbtBinaryVersion).value
    val scalaV = (update / scalaBinaryVersion).value
    Defaults.sbtPluginExtra(module, sbtV, scalaV)
  }

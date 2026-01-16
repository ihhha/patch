import sbt._

object Dependencies {

  val scalatest = "org.scalatest" %% "scalatest" % "3.2.19"

  val `kind-projector`       = "org.typelevel"  % "kind-projector"       % "0.13.2"
  val `discipline-scalatest` = "org.typelevel" %% "discipline-scalatest" % "2.2.0"
  val `cats-effect`          = "org.typelevel" %% "cats-effect"          % "3.5.4"

  val scalacheck = "org.scalacheck" %% "scalacheck" % "1.17.0"


  object Cats {
    private val version = "2.10.0"
    val core = "org.typelevel" %% "cats-core" % version
    val laws = "org.typelevel" %% "cats-laws" % version
  }
}

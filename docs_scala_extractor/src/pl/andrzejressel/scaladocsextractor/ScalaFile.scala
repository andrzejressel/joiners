package pl.andrzejressel.scaladocsextractor

case class ScalaFile(
    packages: Seq[String],
    fileName: String,
    content: String
)

package pl.andrzejressel.scaladocsextractor

case class ScalaSnippet(
    imports: Seq[String],
    code: String,
    expectedOutput: String
)

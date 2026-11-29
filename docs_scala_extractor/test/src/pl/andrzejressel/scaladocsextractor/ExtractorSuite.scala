package pl.andrzejressel.scaladocsextractor

import pl.andrzejressel.scaladocsextractor.Extractor
import pl.andrzejressel.scaladocsextractor.ScalaFile
import pl.andrzejressel.scaladocsextractor.ScalaSnippet

import java.nio.file.Files
import java.nio.file.Paths

class ExtractorSuite extends munit.FunSuite {

  test("extract") {
    val fileUrl = getClass.getResource("/markdown.md")
    val file = new java.io.File(fileUrl.toURI)
    val snippets = Extractor.extract(file)
    assertEquals(
      snippets,
      Seq(
        ScalaSnippet(
          expectedOutput = "(1,2)",
          code = """import pl.andrzejressel.joiners4s.JoinerRunner
                   |
                   |val result: (String, Int) = JoinerRunner.JDK.AllSuccessfulOrThrow(
                   |  { Thread.sleep(100); "1" },
                   |  2
                   |)
                   |result // Result: (1,2)
                   |""".stripMargin
        )
      )
    )
  }

  test("generate scala file") {
    val fileUrl = getClass.getResource("/markdown.md")
    val file = new java.io.File(fileUrl.toURI)
    val expectedUrl = getClass.getResource("/GeneratedScalaSnippet.scala.file")
    val expectedFile = new java.io.File(expectedUrl.toURI)
    val snippets = Extractor.extract(file)
    val scalaFiles = snippets.map(Extractor.generateScalaFileFromJavaSnippet)
    assertEquals(
      scalaFiles,
      Seq(
        ScalaFile(
          packages =
            Seq("pl", "andrzejressel", "scaladocsextractor", "generated"),
          fileName =
            "GeneratedScalaSnippet1759803572.scala", // The hash code will vary, so this is just a placeholder
          content = Files.readString(Paths.get(expectedFile.toURI))
        )
      )
    )
  }
}

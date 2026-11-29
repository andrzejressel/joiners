package pl.andrzejressel.scaladocsextractor

import org.apache.commons.text.StringEscapeUtils
import org.commonmark.node.AbstractVisitor
import org.commonmark.parser.Parser

import java.io.File
import java.nio.file.Files
import java.nio.file.Paths
import scala.collection.mutable.ListBuffer

object Extractor {

  def main(args: Array[String]): Unit = {
    val files = args.map(new File(_))

    val allSnippets = files.flatMap(extract)

    allSnippets.foreach { snippet =>
      val javaFile = generateScalaFileFromJavaSnippet(snippet)
      val outputPath =
        Paths.get(".", javaFile.packages :+ javaFile.fileName*).toFile
      outputPath.getParentFile.mkdirs()
      Files.writeString(outputPath.toPath, javaFile.content)
    }
  }

  def extract(file: File): Seq[ScalaSnippet] = {
    val parser = Parser.builder().build()
    val document = parser.parseReader(new java.io.FileReader(file))

    val visitor = new JavaSnippetVisitor
    document.accept(visitor)
    val stringSnippets = visitor.getSnippets

    stringSnippets.map(convertStringToJavaSnippet)
  }

  def generateScalaFileFromJavaSnippet(scalaSnippet: ScalaSnippet): ScalaFile = {
    // I have to use lines so the mismatch between Windows and Unix end lines won't affect the hash code.
    val fileHashCode = scalaSnippet.code.lines().toList.hashCode().abs
    val className = s"GeneratedScalaSnippet$fileHashCode"

    val escapedExpectedOutput =
      StringEscapeUtils.escapeJava(scalaSnippet.expectedOutput)

    val lines = ListBuffer.empty[String]
    lines += s"package pl.andrzejressel.scaladocsextractor.generated;"
    lines += ""
    scalaSnippet.imports.foreach { imp =>
      lines += imp
    }
    lines += ""
    lines += s"class $className extends munit.FunSuite {"
    lines += "    test(\"testSnippet\") {"
    lines += "        val result = {"
    scalaSnippet.code.linesIterator.foreach { line =>
      lines += s"                $line"
    }
    lines += "            }"
    lines += s"        assertEquals(\"$escapedExpectedOutput\", result.toString());"
    lines += "    }"
    lines += "}"

    ScalaFile(
      packages = Seq("pl", "andrzejressel", "scaladocsextractor", "generated"),
      fileName = s"$className.scala",
      content = lines.mkString(System.lineSeparator()).trim
    )
  }

  private def convertStringToJavaSnippet(snippet: String): ScalaSnippet = {
    val imports = snippet.linesIterator.filter(_.startsWith("import")).toList
    val snippetWithoutImports = snippet.linesIterator
      .filterNot(_.startsWith("import"))
      .mkString(System.lineSeparator())
      .trim
    val lineWithExpectedResult =
      snippet.lines().filter(line => !line.isBlank).toList.getLast
    val expectedResultRegex = ".*Result:\\s*(.*?)\\s*$".r

    lineWithExpectedResult match {
      case expectedResultRegex(result) =>
        ScalaSnippet(imports, snippetWithoutImports, result)
      case _ =>
        throw new IllegalArgumentException(
          s"Expected result not found in last line [$lineWithExpectedResult] of snippet: [$snippet]."
        )
    }
  }

  private class JavaSnippetVisitor extends AbstractVisitor {

    private val snippets = ListBuffer.empty[String]

    override def visit(node: org.commonmark.node.FencedCodeBlock): Unit = {
      if node.getInfo.startsWith("scala") && !node.getLiteral.startsWith("libraryDependencies += ") && !node.getLiteral.startsWith("mvn") then {
        val code = node.getLiteral
        snippets += code
      }
      super.visit(node)
    }

    def getSnippets: Seq[String] = snippets.toSeq
  }

}

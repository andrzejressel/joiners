package pl.andrzejressel.scaladocsextractor.generated;

import pl.andrzejressel.joiners4s.JoinerRunner

class GeneratedScalaSnippet2090659533 extends munit.FunSuite {
    test("testSnippet") {
        val result = {
                val result: (String, Int) = JoinerRunner.JDK.AllSuccessfulOrThrow(
                  { Thread.sleep(100); "1" },
                  2
                )
                result // Result: (1,2)
            }
        assertEquals("(1,2)", result.toString());
    }
}
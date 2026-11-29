package pl.andrzejressel.scaladocsextractor.generated;


class GeneratedScalaSnippet1759803572 extends munit.FunSuite {
    test("testSnippet") {
        val result = {
                import pl.andrzejressel.joiners4s.JoinerRunner

                val result: (String, Int) = JoinerRunner.JDK.AllSuccessfulOrThrow(
                  { Thread.sleep(100); "1" },
                  2
                )
                result // Result: (1,2)
            }
        assertEquals("(1,2)", result.toString());
    }
}
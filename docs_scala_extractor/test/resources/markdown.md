# Scala

```scala
import pl.andrzejressel.joiners4s.JoinerRunner

val result: (String, Int) = JoinerRunner.JDK.AllSuccessfulOrThrow(
  { Thread.sleep(100); "1" },
  2
)
result // Result: (1,2)
```
# Scala - quick start

## Adding dependency

### SBT

```scala
libraryDependencies += "pl.andrzejressel" %% "joiners4s" % "0.0.0-DEV"
```

### Mill

```scala
mvn"pl.andrzejressel::joiners4s:0.0.0-DEV"
```

## Joiners

### first successful value (`anySuccessfulOrThrow`)

`JoinerRunner.JDK.AnySuccessfulOrThrow(...)` returns the first successful value or throws an exception if all tasks fail. Provided lambdas can have different return types, the result is wrapped in [OneOf](https://javadoc.io/doc/pl.andrzejressel/oneof/latest/pl.andrzejressel.oneof/pl/andrzejressel/oneof/package-summary.html) object that can be exhaustively matched on.

```scala
import pl.andrzejressel.joiners4s.JoinerRunner
import pl.andrzejressel.oneof.OneOf2.First
import pl.andrzejressel.oneof.OneOf2.Second

val result = JoinerRunner.JDK.AnySuccessfulOrThrow(
  "1",
  { Thread.sleep(100); 2 },
)

result match {
  case First(first) => s"Result is a String: $first"
  case Second(second) => s"Result is an Integer: $second"
} // Result: Result is a String: 1
```


### all successful value (`allSuccessfulOrThrow`)

`JoinerRunner.JDK.AllSuccessfulOrThrow(...)` returns all successfull values or thrown an exception if any task fails. The value is returned as Tuple of return objects in order of provided lambdas.


```scala
import pl.andrzejressel.joiners4s.JoinerRunner

val result: (Boolean, Int) = JoinerRunner.JDK.AllSuccessfulOrThrow(
  { Thread.sleep(100); true },
  2
) 
result // Result: (true,2)
```

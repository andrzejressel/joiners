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

### JDK

Following methods are for [JDK Joiners](https://download.java.net/java/early_access/jdk28/docs/api/java.base/java/util/concurrent/StructuredTaskScope.Joiner.html#)

#### first successful value (`anySuccessfulOrThrow`)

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


#### all successful value (`allSuccessfulOrThrow`)

`JoinerRunner.JDK.AllSuccessfulOrThrow(...)` returns all successful values or thrown an exception if any task fails. The value is returned as Tuple of return objects in order of provided lambdas.


```scala
import pl.andrzejressel.joiners4s.JoinerRunner

val result: (Boolean, Int) = JoinerRunner.JDK.AllSuccessfulOrThrow(
  { Thread.sleep(100); true },
  2
) 
result // Result: (true,2)
```

### Either

Following methods are for custom joiners for functions returning `Either`

#### first successful value (`firstSuccessful`)

`JoinerRunner.Either.FirstSuccessful(...)` for list of `Either[A(1...N),B(1...N)]` returns `Either[(A1, A2, ...AN), OneOf[B1, B2...BN]]`. If any provided either returns `Right` then the return is `Right` with the value of the first successful either. If all provided eithers return `Left` then the return is `Left` with a tuple of all left values. In case of exception, exception wrapped in `ExecutionException`

```scala
import pl.andrzejressel.joiners4s.JoinerRunner

val result = JoinerRunner.Either.FirstSuccessful(
  Left("1"),
  { Thread.sleep(100); Right(2) },
  Left("3")
)
result // Result: Right(2)
```

```scala
import pl.andrzejressel.joiners4s.JoinerRunner

val result = JoinerRunner.Either.FirstSuccessful(
  Left("1"),
  { Thread.sleep(100); Left(2) },
  Left("3")
)
result // Result: Left((1,2,3))
```
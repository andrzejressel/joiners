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

### first successful value (`allSuccessfulOrThrow`)

`JoinerRunner.JDK.AllSuccessfulOrThrow(...)` returns all successfull values or thrown an exception if any task fails. The value is returned as Tuple of return objects in order of provided lambdas.


```scala
import pl.andrzejressel.joiners4s.JoinerRunner

val result: (Boolean, Int) = JoinerRunner.JDK.AllSuccessfulOrThrow(
  { Thread.sleep(100); true },
  2
) 
result // Result: (true,2)
```

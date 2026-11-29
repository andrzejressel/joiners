package pl.andrzejressel.joiners4s

import java.util.concurrent.Callable
import java.util.concurrent.StructuredTaskScope
import java.util.concurrent.StructuredTaskScope.Subtask

private object Extensions {

  extension [T, R, R_X <: Throwable](scope: StructuredTaskScope[T, R, R_X]) {
    def fork[U <: T](f: => U): Subtask[U] = {
      scope.fork(
        new Callable[U] {
          override def call(): U = f
        }
      )
    }
  }

  extension [T](f: () => T) {
    def toCallable: Callable[T] = { () =>
      f()
    }
  }
}

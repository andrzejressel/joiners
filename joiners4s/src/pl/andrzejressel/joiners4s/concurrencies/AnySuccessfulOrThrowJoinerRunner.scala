package pl.andrzejressel.joiners4s.concurrencies

import pl.andrzejressel.joiners.JoinerRunner
import pl.andrzejressel.joiners4s.Extensions.toCallable
import pl.andrzejressel.oneof.OneOf2
import pl.andrzejressel.oneof.OneOf3
import pl.andrzejressel.oneof.OneOf4
import pl.andrzejressel.oneof.OneOf5
import pl.andrzejressel.oneof.OneOf6
import pl.andrzejressel.oneof.OneOf7
import pl.andrzejressel.oneof.OneOf8
import pl.andrzejressel.oneof.OneOf9

import java.util
import java.util.concurrent.Callable
import scala.jdk.CollectionConverters.*

private[joiners4s] trait AnySuccessfulOrThrowJoinerRunner {

  /** Runs the given callables in parallel and returns the result of the first
    * one that completes successfully. If all callables fail, an exception is
    * thrown.
    *
    * @param f1
    *   First function to run
    * @param f2
    *   Second function to run
    * @tparam T1
    *   Type of the result of the first function
    * @tparam T2
    *   Type of the result of the second function
    * @return
    *   A [[OneOf2 OneOf2]] containing the result of the first function that
    *   completed successfully
    * @throws java.util.concurrent.ExecutionException
    *   Wrapper exception over the exception thrown by the callable that failed
    * @throws InterruptedException
    *   If the current thread was interrupted while waiting for the callables to
    */
  def apply[T1, T2](f1: => T1, f2: => T2): OneOf2[T1, T2] = {
    JoinerRunner.jdk.anySuccessfulOrThrow
      .run(
        (() => f1).toCallable,
        (() => f2).toCallable
      )
  }

  /** Runs the given functions in parallel and returns the result of the first
    * function that completes successfully.
    *
    * @param f1
    *   First function to run
    * @param f2
    *   Second function to run
    * @param f3
    *   Third function to run
    * @tparam T1
    *   Type of the result of the first function
    * @tparam T2
    *   Type of the result of the second function
    * @tparam T3
    *   Type of the result of the third function
    * @return
    *   A [[OneOf3]] containing the result of the first successful function
    * @throws java.util.concurrent.ExecutionException
    *   If all functions fail
    * @throws InterruptedException
    *   If the current thread is interrupted while waiting
    */
  def apply[T1, T2, T3](f1: => T1, f2: => T2, f3: => T3): OneOf3[T1, T2, T3] =
    JoinerRunner.jdk.anySuccessfulOrThrow.run(
      (() => f1).toCallable,
      (() => f2).toCallable,
      (() => f3).toCallable
    )

  /** Runs the given functions in parallel and returns the result of the first
    * function that completes successfully.
    *
    * @param f1
    *   First function to run
    * @param f2
    *   Second function to run
    * @param f3
    *   Third function to run
    * @param f4
    *   Fourth function to run
    * @tparam T1
    *   Type of the result of the first function
    * @tparam T2
    *   Type of the result of the second function
    * @tparam T3
    *   Type of the result of the third function
    * @tparam T4
    *   Type of the result of the fourth function
    * @return
    *   A [[OneOf4]] containing the result of the first successful function
    * @throws java.util.concurrent.ExecutionException
    *   If all functions fail
    * @throws InterruptedException
    *   If the current thread is interrupted while waiting
    */
  def apply[T1, T2, T3, T4](
      f1: => T1,
      f2: => T2,
      f3: => T3,
      f4: => T4
  ): OneOf4[T1, T2, T3, T4] =
    JoinerRunner.jdk.anySuccessfulOrThrow.run(
      (() => f1).toCallable,
      (() => f2).toCallable,
      (() => f3).toCallable,
      (() => f4).toCallable
    )

  /** Runs the given functions in parallel and returns the result of the first
    * function that completes successfully.
    *
    * @param f1
    *   First function to run
    * @param f2
    *   Second function to run
    * @param f3
    *   Third function to run
    * @param f4
    *   Fourth function to run
    * @param f5
    *   Fifth function to run
    * @tparam T1
    *   Type of the result of the first function
    * @tparam T2
    *   Type of the result of the second function
    * @tparam T3
    *   Type of the result of the third function
    * @tparam T4
    *   Type of the result of the fourth function
    * @tparam T5
    *   Type of the result of the fifth function
    * @return
    *   A [[OneOf5]] containing the result of the first successful function
    * @throws java.util.concurrent.ExecutionException
    *   If all functions fail
    * @throws InterruptedException
    *   If the current thread is interrupted while waiting
    */
  def apply[T1, T2, T3, T4, T5](
      f1: => T1,
      f2: => T2,
      f3: => T3,
      f4: => T4,
      f5: => T5
  ): OneOf5[T1, T2, T3, T4, T5] =
    JoinerRunner.jdk.anySuccessfulOrThrow.run(
      (() => f1).toCallable,
      (() => f2).toCallable,
      (() => f3).toCallable,
      (() => f4).toCallable,
      (() => f5).toCallable
    )

  /** Runs the given functions in parallel and returns the result of the first
    * function that completes successfully.
    *
    * @param f1
    *   First function to run
    * @param f2
    *   Second function to run
    * @param f3
    *   Third function to run
    * @param f4
    *   Fourth function to run
    * @param f5
    *   Fifth function to run
    * @param f6
    *   Sixth function to run
    * @tparam T1
    *   Type of the result of the first function
    * @tparam T2
    *   Type of the result of the second function
    * @tparam T3
    *   Type of the result of the third function
    * @tparam T4
    *   Type of the result of the fourth function
    * @tparam T5
    *   Type of the result of the fifth function
    * @tparam T6
    *   Type of the result of the sixth function
    * @return
    *   A [[OneOf6]] containing the result of the first successful function
    * @throws java.util.concurrent.ExecutionException
    *   If all functions fail
    * @throws InterruptedException
    *   If the current thread is interrupted while waiting
    */
  def apply[T1, T2, T3, T4, T5, T6](
      f1: => T1,
      f2: => T2,
      f3: => T3,
      f4: => T4,
      f5: => T5,
      f6: => T6
  ): OneOf6[T1, T2, T3, T4, T5, T6] =
    JoinerRunner.jdk.anySuccessfulOrThrow.run(
      (() => f1).toCallable,
      (() => f2).toCallable,
      (() => f3).toCallable,
      (() => f4).toCallable,
      (() => f5).toCallable,
      (() => f6).toCallable
    )

  /** Runs the given functions in parallel and returns the result of the first
    * function that completes successfully.
    *
    * @param f1
    *   First function to run
    * @param f2
    *   Second function to run
    * @param f3
    *   Third function to run
    * @param f4
    *   Fourth function to run
    * @param f5
    *   Fifth function to run
    * @param f6
    *   Sixth function to run
    * @param f7
    *   Seventh function to run
    * @tparam T1
    *   Type of the result of the first function
    * @tparam T2
    *   Type of the result of the second function
    * @tparam T3
    *   Type of the result of the third function
    * @tparam T4
    *   Type of the result of the fourth function
    * @tparam T5
    *   Type of the result of the fifth function
    * @tparam T6
    *   Type of the result of the sixth function
    * @tparam T7
    *   Type of the result of the seventh function
    * @return
    *   A [[OneOf7]] containing the result of the first successful function
    * @throws java.util.concurrent.ExecutionException
    *   If all functions fail
    * @throws InterruptedException
    *   If the current thread is interrupted while waiting
    */
  def apply[T1, T2, T3, T4, T5, T6, T7](
      f1: => T1,
      f2: => T2,
      f3: => T3,
      f4: => T4,
      f5: => T5,
      f6: => T6,
      f7: => T7
  ): OneOf7[T1, T2, T3, T4, T5, T6, T7] =
    JoinerRunner.jdk.anySuccessfulOrThrow.run(
      (() => f1).toCallable,
      (() => f2).toCallable,
      (() => f3).toCallable,
      (() => f4).toCallable,
      (() => f5).toCallable,
      (() => f6).toCallable,
      (() => f7).toCallable
    )

  /** Runs the given functions in parallel and returns the result of the first
    * function that completes successfully.
    *
    * @param f1
    *   First function to run
    * @param f2
    *   Second function to run
    * @param f3
    *   Third function to run
    * @param f4
    *   Fourth function to run
    * @param f5
    *   Fifth function to run
    * @param f6
    *   Sixth function to run
    * @param f7
    *   Seventh function to run
    * @param f8
    *   Eighth function to run
    * @tparam T1
    *   Type of the result of the first function
    * @tparam T2
    *   Type of the result of the second function
    * @tparam T3
    *   Type of the result of the third function
    * @tparam T4
    *   Type of the result of the fourth function
    * @tparam T5
    *   Type of the result of the fifth function
    * @tparam T6
    *   Type of the result of the sixth function
    * @tparam T7
    *   Type of the result of the seventh function
    * @tparam T8
    *   Type of the result of the eighth function
    * @return
    *   A [[OneOf8]] containing the result of the first successful function
    * @throws java.util.concurrent.ExecutionException
    *   If all functions fail
    * @throws InterruptedException
    *   If the current thread is interrupted while waiting
    */
  def apply[T1, T2, T3, T4, T5, T6, T7, T8](
      f1: => T1,
      f2: => T2,
      f3: => T3,
      f4: => T4,
      f5: => T5,
      f6: => T6,
      f7: => T7,
      f8: => T8
  ): OneOf8[T1, T2, T3, T4, T5, T6, T7, T8] =
    JoinerRunner.jdk.anySuccessfulOrThrow.run(
      (() => f1).toCallable,
      (() => f2).toCallable,
      (() => f3).toCallable,
      (() => f4).toCallable,
      (() => f5).toCallable,
      (() => f6).toCallable,
      (() => f7).toCallable,
      (() => f8).toCallable
    )

  /** Runs the given functions in parallel and returns the result of the first
    * function that completes successfully.
    *
    * @param f1
    *   First function to run
    * @param f2
    *   Second function to run
    * @param f3
    *   Third function to run
    * @param f4
    *   Fourth function to run
    * @param f5
    *   Fifth function to run
    * @param f6
    *   Sixth function to run
    * @param f7
    *   Seventh function to run
    * @param f8
    *   Eighth function to run
    * @param f9
    *   Ninth function to run
    * @tparam T1
    *   Type of the result of the first function
    * @tparam T2
    *   Type of the result of the second function
    * @tparam T3
    *   Type of the result of the third function
    * @tparam T4
    *   Type of the result of the fourth function
    * @tparam T5
    *   Type of the result of the fifth function
    * @tparam T6
    *   Type of the result of the sixth function
    * @tparam T7
    *   Type of the result of the seventh function
    * @tparam T8
    *   Type of the result of the eighth function
    * @tparam T9
    *   Type of the result of the ninth function
    * @return
    *   A [[OneOf9]] containing the result of the first successful function
    * @throws java.util.concurrent.ExecutionException
    *   If all functions fail
    * @throws InterruptedException
    *   If the current thread is interrupted while waiting
    */
  def apply[T1, T2, T3, T4, T5, T6, T7, T8, T9](
      f1: => T1,
      f2: => T2,
      f3: => T3,
      f4: => T4,
      f5: => T5,
      f6: => T6,
      f7: => T7,
      f8: => T8,
      f9: => T9
  ): OneOf9[T1, T2, T3, T4, T5, T6, T7, T8, T9] =
    JoinerRunner.jdk.anySuccessfulOrThrow.run(
      (() => f1).toCallable,
      (() => f2).toCallable,
      (() => f3).toCallable,
      (() => f4).toCallable,
      (() => f5).toCallable,
      (() => f6).toCallable,
      (() => f7).toCallable,
      (() => f8).toCallable,
      (() => f9).toCallable
    )

  /** Runs the given functions in parallel and returns the result of the first
    * function that completes successfully.
    *
    * @param functions
    *   Functions to run in parallel
    * @tparam T
    *   Type of the function results
    * @return
    *   A tuple `(Int, T)` containing the index of the first successful function
    *   and its result
    * @throws java.util.concurrent.ExecutionException
    *   If all functions fail
    * @throws InterruptedException
    *   If the current thread is interrupted while waiting
    */
  def apply[T](functions: Seq[() => T]): (Int, T) = {
    val callables: util.List[Callable[? <: T]] =
      functions.map(_.toCallable).asJava
    val pair = JoinerRunner.jdk.anySuccessfulOrThrow.run(callables)
    (pair.value0(), pair.value1())
  }
}

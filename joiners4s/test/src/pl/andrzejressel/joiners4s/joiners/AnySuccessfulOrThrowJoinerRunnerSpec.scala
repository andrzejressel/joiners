package pl.andrzejressel.joiners4s.joiners

import munit.FunSuite
import pl.andrzejressel.joiners4s.JoinerRunner
import pl.andrzejressel.oneof.OneOf2
import pl.andrzejressel.oneof.OneOf3
import pl.andrzejressel.oneof.OneOf4
import pl.andrzejressel.oneof.OneOf5
import pl.andrzejressel.oneof.OneOf6
import pl.andrzejressel.oneof.OneOf7
import pl.andrzejressel.oneof.OneOf8
import pl.andrzejressel.oneof.OneOf9

import java.util.concurrent.ExecutionException

class AnySuccessfulOrThrowJoinerRunnerSpec extends FunSuite {

  test(
    "Two callables - anySuccessfulOrThrow returns the first successful result"
  ) {
    assertEquals(
      JoinerRunner.JDK.AnySuccessfulOrThrow(
        1, {
          Thread.sleep(Int.MaxValue)
          2
        }
      ),
      OneOf2.first(1)
    )
  }

  test(
    "Two callables - anySuccessfulOrThrow returns the second successful result"
  ) {
    assertEquals(
      JoinerRunner.JDK.AnySuccessfulOrThrow(
        {
          Thread.sleep(Int.MaxValue)
          1
        },
        2
      ),
      OneOf2.second(2)
    )
  }

  test("Two callables - anySuccessfulOrThrow throws if all computations fail") {
    intercept[ExecutionException] {
      JoinerRunner.JDK.AnySuccessfulOrThrow(
        throw new RuntimeException("first"),
        throw new RuntimeException("second")
      )
    }
  }

  test(
    "Three callables - anySuccessfulOrThrow returns the third successful result"
  ) {
    assertEquals(
      JoinerRunner.JDK.AnySuccessfulOrThrow(
        { Thread.sleep(Int.MaxValue); 1 },
        { Thread.sleep(Int.MaxValue); "2" },
        3L
      ),
      OneOf3.third(3L)
    )
  }

  test(
    "Four callables - anySuccessfulOrThrow returns the fourth successful result"
  ) {
    assertEquals(
      JoinerRunner.JDK.AnySuccessfulOrThrow(
        { Thread.sleep(Int.MaxValue); 1 },
        { Thread.sleep(Int.MaxValue); "2" },
        { Thread.sleep(Int.MaxValue); 3L },
        4.0
      ),
      OneOf4.fourth(4.0)
    )
  }

  test(
    "Five callables - anySuccessfulOrThrow returns the fifth successful result"
  ) {
    assertEquals(
      JoinerRunner.JDK.AnySuccessfulOrThrow(
        { Thread.sleep(Int.MaxValue); 1 },
        { Thread.sleep(Int.MaxValue); "2" },
        { Thread.sleep(Int.MaxValue); 3L },
        { Thread.sleep(Int.MaxValue); 4.0 },
        true
      ),
      OneOf5.fifth(true)
    )
  }

  test(
    "Six callables - anySuccessfulOrThrow returns the sixth successful result"
  ) {
    assertEquals(
      JoinerRunner.JDK.AnySuccessfulOrThrow(
        { Thread.sleep(Int.MaxValue); 1 },
        { Thread.sleep(Int.MaxValue); "2" },
        { Thread.sleep(Int.MaxValue); 3L },
        { Thread.sleep(Int.MaxValue); 4.0 },
        { Thread.sleep(Int.MaxValue); true },
        '6'
      ),
      OneOf6.sixth('6')
    )
  }

  test(
    "Seven callables - anySuccessfulOrThrow returns the seventh successful result"
  ) {
    assertEquals(
      JoinerRunner.JDK.AnySuccessfulOrThrow(
        { Thread.sleep(Int.MaxValue); 1 },
        { Thread.sleep(Int.MaxValue); "2" },
        { Thread.sleep(Int.MaxValue); 3L },
        { Thread.sleep(Int.MaxValue); 4.0 },
        { Thread.sleep(Int.MaxValue); true },
        { Thread.sleep(Int.MaxValue); '6' },
        7.toByte
      ),
      OneOf7.seventh(7.toByte)
    )
  }

  test(
    "Eight callables - anySuccessfulOrThrow returns the eighth successful result"
  ) {
    assertEquals(
      JoinerRunner.JDK.AnySuccessfulOrThrow(
        { Thread.sleep(Int.MaxValue); 1 },
        { Thread.sleep(Int.MaxValue); "2" },
        { Thread.sleep(Int.MaxValue); 3L },
        { Thread.sleep(Int.MaxValue); 4.0 },
        { Thread.sleep(Int.MaxValue); true },
        { Thread.sleep(Int.MaxValue); '6' },
        { Thread.sleep(Int.MaxValue); 7.toByte },
        8.toShort
      ),
      OneOf8.eighth(8.toShort)
    )
  }

  test(
    "Nine callables - anySuccessfulOrThrow returns the ninth successful result"
  ) {
    assertEquals(
      JoinerRunner.JDK.AnySuccessfulOrThrow(
        { Thread.sleep(Int.MaxValue); 1 },
        { Thread.sleep(Int.MaxValue); "2" },
        { Thread.sleep(Int.MaxValue); 3L },
        { Thread.sleep(Int.MaxValue); 4.0 },
        { Thread.sleep(Int.MaxValue); true },
        { Thread.sleep(Int.MaxValue); '6' },
        { Thread.sleep(Int.MaxValue); 7.toByte },
        { Thread.sleep(Int.MaxValue); 8.toShort },
        9
      ),
      OneOf9.ninth(9)
    )
  }

  test(
    "anySuccessfulOrThrow returns the index and value of the first successful computation"
  ) {
    val result = JoinerRunner.JDK.AnySuccessfulOrThrow(
      Seq(
        () => { Thread.sleep(Int.MaxValue); 1 },
        () => { Thread.sleep(Int.MaxValue); 2 },
        () => 3
      )
    )
    assertEquals(result, (2, 3))
  }

  test("anySuccessfulOrThrow throws if all computations in the sequence fail") {
    intercept[ExecutionException] {
      JoinerRunner.JDK.AnySuccessfulOrThrow(
        Seq(
          () => throw new RuntimeException("first"),
          () => throw new RuntimeException("second")
        )
      )
    }
  }

}

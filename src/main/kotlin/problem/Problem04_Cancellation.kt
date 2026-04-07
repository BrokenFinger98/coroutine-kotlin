package problem

import kotlinx.coroutines.*

/**
 * Problem 04: Coroutine Cancellation
 *
 * Q: The following coroutine cannot be cancelled because it doesn't cooperate with cancellation.
 *    Fix the busyWork() function so that it properly responds to cancellation.
 *
 *    Choose one of the two approaches:
 *    - Approach A: Use isActive
 *    - Approach B: Use delay() or yield()
 *
 * Expected output:
 *   [iteration 1]
 *   Cancelled!
 *   (should NOT print iterations 2~5)
 */
suspend fun busyWork() {
    for (i in 1..5) {
        println("[iteration $i]")
        delay(1_000L)
    }
}

fun main(): Unit = runBlocking {
    val job = launch(Dispatchers.Default) {
        busyWork()
    }

    delay(100L) // let coroutine start
    println("Cancelled!")
    job.cancel()
    job.join()
    println("Done")
}

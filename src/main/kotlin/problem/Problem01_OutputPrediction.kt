package problem

import kotlinx.coroutines.*

/**
 * Problem 01: Output Prediction (launch execution timing)
 *
 * Q: Predict the output order of the following code.
 *    Write your answer in the main function's comment.
 *
 * Hint: Think about when launch actually starts executing.
 */
fun main(): Unit = runBlocking {
    println("1")

    launch {
        println("2")
        delay(100)
        println("3")
    }

    launch {
        println("4")
    }

    println("5")

    // TODO: Write the output order below (e.g., "1, 5, 2, 4, 3")
    // Answer: 1, 5, 2, 4, 3
}

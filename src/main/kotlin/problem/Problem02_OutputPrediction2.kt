package problem

import kotlinx.coroutines.*

/**
 * Problem 02: Output Prediction (withContext vs launch)
 *
 * Q: Predict the output order of the following code.
 *    Write your answer in the main function's comment.
 *
 * Hint: withContext waits for completion, launch does not.
 */
fun main(): Unit = runBlocking {
    println("1")

    withContext(Dispatchers.Default) {
        println("2")
        delay(100)
        println("3")
    }

    println("4")

    launch {
        println("5")
    }

    println("6")

    // TODO: Write the output order below
    // Answer: 1, 2, 3, 4, 6, 5
}

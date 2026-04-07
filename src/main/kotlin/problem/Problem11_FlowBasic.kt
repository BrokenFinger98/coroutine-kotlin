package problem

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

/**
 * Problem 11: Flow Basic - Cold Stream
 *
 * Q: Predict the output of the following code.
 *    Pay attention to:
 *    - When does the flow block start executing?
 *    - How many times does "Generating" get printed?
 *
 * Write your answer below.
 */
fun main() = runBlocking {
    val myFlow = flow {
        println("Generating...")
        emit("A")
        emit("B")
    }

    println("1")
    myFlow.collect { println("First: $it") }
    println("2")
    myFlow.collect { println("Second: $it") }
    println("3")

    // TODO: Write the full output order below
    /**
     * 1
     * Generating...
     * First: A
     * First: B
     * 2
     * Generating...
     * Second: A
     * Second: B
     * 3
     */
}

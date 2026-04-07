package problem

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

/**
 * Problem 12: Flow Operators - Chain Prediction
 *
 * Q: Predict the final output for each case (A, B, C).
 *    Remember: operators transform values step by step.
 */
fun main() = runBlocking {
    // Case A
    val resultA = flowOf(1, 2, 3, 4, 5)
        .filter { it % 2 == 1 }
        .map { it * it }
        .toList()
    println("A: $resultA")
    // Answer: A: [1, 9, 25]

    // Case B
    val resultB = flowOf(10, 20, 30, 40, 50)
        .map { it / 10 }
        .filter { it > 2 }
        .take(2)
        .toList()
    println("B: $resultB")
    // Answer: B: [3, 4]

    // Case C
    val resultC = flowOf("hello", "world", "kotlin", "flow")
        .filter { it.length > 4 }
        .map { it.uppercase() }
        .reduce { acc, value -> "$acc, $value" }
    println("C: $resultC")
    // Answer: C: HELLO, WORLD, KOTLIN
}

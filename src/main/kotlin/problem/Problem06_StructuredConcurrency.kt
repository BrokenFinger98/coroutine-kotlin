package problem

import kotlinx.coroutines.*

/**
 * Problem 06: Structured Concurrency - Exception Propagation
 *
 * Q: Predict the output of each scenario (A, B, C).
 *    Uncomment one scenario at a time and run to verify.
 *
 * Think about:
 * - Does the exception propagate to the parent?
 * - Does the parent cancel other children?
 * - What's the difference between CancellationException and other exceptions?
 */
fun main(): Unit = runBlocking {
//     === Scenario A ===
//     Uncomment to test:
//    scenarioA()

//     === Scenario B ===
//     Uncomment to test:
//    scenarioB()

//     === Scenario C ===
//     Uncomment to test:
    scenarioC()
}

// Scenario A: Child throws IllegalArgumentException
// Q: Does "A" get printed?
// Answer: no
suspend fun scenarioA() = coroutineScope {
    launch {
        delay(600L)
        println("A")
    }
    launch {
        delay(500L)
        throw IllegalArgumentException("Boom!")
    }
}

// Scenario B: Child throws CancellationException
// Q: Does "B" get printed?
// Answer: yes
suspend fun scenarioB() = coroutineScope {
    launch {
        delay(600L)
        println("B")
    }
    launch {
        delay(500L)
        throw CancellationException("Cancel!")
    }
}

// Scenario C: SupervisorScope
// Q: Does "C" get printed?
// Answer: yes
suspend fun scenarioC() = supervisorScope {
    launch {
        delay(600L)
        println("C")
    }
    launch {
        delay(500L)
        throw IllegalArgumentException("Boom!")
    }
}

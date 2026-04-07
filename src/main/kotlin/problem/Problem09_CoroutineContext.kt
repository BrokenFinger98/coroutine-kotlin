package problem

import kotlinx.coroutines.*

/**
 * Problem 09: CoroutineContext Inheritance
 *
 * Q: Predict what each println outputs.
 *    Think about context inheritance rules:
 *    - Child inherits parent's context
 *    - Child can override specific elements
 *    - Job is always newly created
 *
 *    Write your predictions in the comments, then run to verify.
 */
fun main(): Unit = runBlocking(CoroutineName("root")) {

    // Q1: What name is printed?
    println("Q1: ${coroutineContext[CoroutineName]}")
    // Answer: "root"

    launch(CoroutineName("child-A")) {
        // Q2: What name is printed?
        println("Q2: ${coroutineContext[CoroutineName]}")
        // Answer: "child-A"

        launch {
            // Q3: What name is printed? (no name specified)
            println("Q3: ${coroutineContext[CoroutineName]}")
            // Answer: "child-A"

            launch(CoroutineName("grandchild")) {
                // Q4: What name is printed?
                println("Q4: ${coroutineContext[CoroutineName]}")
                // Answer: "grandchild"
            }
        }
    }

    launch {
        // Q5: What name is printed? (no name specified, parent is root)
        println("Q5: ${coroutineContext[CoroutineName]}")
        // Answer: "root"
    }

    delay(100) // wait for all to print
}

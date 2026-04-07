package problem

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

/**
 * Problem 14: Flow + withContext (Common Mistake)
 *
 * Q: The following code has a bug. Fix it so that:
 *    1. DB fetch runs on IO dispatcher
 *    2. Transform runs on Default dispatcher
 *    3. Results are collected on the caller's dispatcher
 *
 * Expected output (thread names may vary):
 *   [IO thread] Fetching: 1
 *   [IO thread] Fetching: 2
 *   [IO thread] Fetching: 3
 *   [Default thread] Transforming: data-1
 *   [Default thread] Transforming: data-2
 *   [Default thread] Transforming: data-3
 *   [main] Collected: DATA-1
 *   [main] Collected: DATA-2
 *   [main] Collected: DATA-3
 */
fun fetchFlow(): Flow<String> = flow {
    for (i in 1..3) {
        // BUG: withContext inside flow block
        println("[${Thread.currentThread().name}] Fetching: $i")
        delay(100)
        emit("data-$i")
    }
}

fun main() = runBlocking {
    fetchFlow()
        .flowOn(Dispatchers.IO)
        .map {
            println("[${Thread.currentThread().name}] Transforming: $it")
            it.uppercase()
        }
        .flowOn(Dispatchers.Default)
        .collect {
            println("[${Thread.currentThread().name}] Collected: $it")
        }
}

package problem

import kotlinx.coroutines.*

/**
 * Problem 08: Timeout Handling
 *
 * Q: Implement fetchWithTimeout() that:
 *    1. Calls slowApiCall() which takes 3 seconds
 *    2. If it doesn't complete within 1 second, return a default value "TIMEOUT"
 *    3. If it completes in time, return the actual result
 *    4. Use withTimeoutOrNull
 *
 * Expected output:
 *   Fast API result: fast-data
 *   Slow API result: TIMEOUT
 */
suspend fun slowApiCall(): String {
    delay(3_000L) // takes 3 seconds
    return "slow-data"
}

suspend fun fastApiCall(): String {
    delay(500L) // takes 0.5 seconds
    return "fast-data"
}

suspend fun fetchWithTimeout(apiCall: suspend () -> String): String {
    return withTimeoutOrNull(1000L) { apiCall() } ?: "TIMEOUT"
}

fun main(): Unit = runBlocking {
    val fastResult = fetchWithTimeout { fastApiCall() }
    println("Fast API result: $fastResult")

    val slowResult = fetchWithTimeout { slowApiCall() }
    println("Slow API result: $slowResult")
}

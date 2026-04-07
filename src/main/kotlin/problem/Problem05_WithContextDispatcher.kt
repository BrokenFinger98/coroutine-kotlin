package problem

import kotlinx.coroutines.*

/**
 * Problem 05: withContext for Dispatcher switching
 *
 * Q: Implement processData() that:
 *    1. Fetches data from DB using IO dispatcher (simulated by fetchFromDB)
 *    2. Transforms the data using Default dispatcher (simulated by heavyTransform)
 *    3. Saves result using IO dispatcher (simulated by saveToDB)
 *    4. Returns the transformed result
 *
 *    Use withContext to switch dispatchers appropriately.
 *    Print the thread name at each step to verify dispatcher switching.
 *
 * Expected output (thread names may vary):
 *   [DefaultDispatcher-worker-X] Fetching from DB...
 *   [DefaultDispatcher-worker-Y] Transforming data...
 *   [DefaultDispatcher-worker-Z] Saving to DB...
 *   Result: HELLO WORLD
 */
suspend fun fetchFromDB(): String {
    println("[${Thread.currentThread().name}] Fetching from DB...")
    delay(100L)
    return "hello world"
}

suspend fun heavyTransform(data: String): String {
    println("[${Thread.currentThread().name}] Transforming data...")
    delay(100L)
    return data.uppercase()
}

suspend fun saveToDB(data: String) {
    println("[${Thread.currentThread().name}] Saving to DB...")
    delay(100L)
}

suspend fun processData(): String {
    val text = withContext(Dispatchers.IO) {
        fetchFromDB()
    }
    val transformed = withContext(Dispatchers.Default) {
        heavyTransform(text)
    }
    withContext(Dispatchers.IO) {
        saveToDB(transformed)
    }
    return transformed
}

fun main(): Unit = runBlocking {
    val result = processData()
    println("Result: $result")
}

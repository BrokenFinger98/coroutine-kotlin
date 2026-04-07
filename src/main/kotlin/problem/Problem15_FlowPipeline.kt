package problem

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

/**
 * Problem 15: Flow Pipeline - Builder-R3 Style
 *
 * Q: Implement a data processing pipeline using Flow.
 *
 *    Requirements:
 *    1. generateIds() returns a Flow that emits ids 1..5 with 200ms interval
 *    2. processPipeline() chains:
 *       - generateIds() on IO dispatcher
 *       - map: fetch data for each id ("record-{id}") on IO dispatcher
 *       - map: transform to uppercase on Default dispatcher
 *       - filter: only keep records where id is odd (1, 3, 5)
 *       - collect: print each result
 *    3. Use flowOn appropriately (NOT withContext)
 *
 * Expected output:
 *   Fetching record for id: 1
 *   Fetching record for id: 2
 *   Fetching record for id: 3
 *   Fetching record for id: 4
 *   Fetching record for id: 5
 *   Result: RECORD-1
 *   Result: RECORD-3
 *   Result: RECORD-5
 *
 * Note: Fetch logs appear for ALL ids, but only odd ones pass the filter.
 *       The output order may interleave due to different dispatchers.
 */
fun generateIds(): Flow<Int> = flow {
    for (i in 1..5) {
        emit(i)
        delay(200)
    }
}

fun processPipeline(): Flow<String> {
    return generateIds()
        .map {
            id -> println("Fetching record for id: ${id}")
            "record-${id}"
        }
        .flowOn(Dispatchers.IO)
        .map { it.uppercase() }
        .flowOn(Dispatchers.Default)
        .filter { it.split("-")[1].toInt() % 2 == 1 }
}

fun main() = runBlocking {
    processPipeline().collect { result ->
        println("Result: $result")
    }
}

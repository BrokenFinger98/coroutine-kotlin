package problem

import kotlinx.coroutines.*
import kotlin.system.measureTimeMillis

/**
 * Problem 03: Parallel API calls with async
 *
 * Q: Two API calls each take 1 second.
 *    Implement fetchBothUsers() so that total execution time is about 1 second, not 2 seconds.
 *    Use async to call both APIs in parallel.
 *
 * Expected output:
 *   User(name=Alice), User(name=Bob)
 *   Total time: ~1000ms (not ~2000ms)
 */
data class User(val name: String)

suspend fun fetchUser1(): User {
    delay(1_000L) // simulates 1 second API call
    return User("Alice")
}

suspend fun fetchUser2(): User {
    delay(1_000L) // simulates 1 second API call
    return User("Bob")
}

suspend fun fetchBothUsers(): Pair<User, User> = coroutineScope {
    val user1 = async { fetchUser1() }
    val user2 = async { fetchUser2() }
    user1.await() to user2.await()
}

fun main(): Unit = runBlocking {
    val time = measureTimeMillis {
        val (user1, user2) = fetchBothUsers()
        println("$user1, $user2")
    }
    println("Total time: ${time}ms")

    // Verify: time should be around 1000ms, not 2000ms
    check(time < 1_500L) { "Too slow! Should run in parallel." }
}

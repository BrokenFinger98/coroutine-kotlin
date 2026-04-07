package problem

import kotlinx.coroutines.*

/**
 * Problem 07: Scope-based Coroutine Management
 *
 * Q: Implement TaskManager class that:
 *    1. Has its own CoroutineScope with SupervisorJob + Dispatchers.Default
 *    2. startTask(name) launches a coroutine that prints every second: "[name] working..."
 *    3. stopAll() cancels all running tasks
 *    4. Individual task failure should NOT affect other tasks (SupervisorJob)
 *
 * Expected output:
 *   [task-A] working...
 *   [task-B] working...
 *   [task-A] working...
 *   [task-B] working...
 *   Stopping all tasks...
 *   All tasks stopped.
 */
class TaskManager {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

     fun startTask(name: String) {
        scope.launch {
            while (isActive) {
                println("[$name] working...")
                delay(1000)
            }
        }
    }

    fun stopAll() {
        scope.coroutineContext.cancelChildren()
    }
}

fun main(): Unit = runBlocking {
    val manager = TaskManager()

    manager.startTask("task-A")
    manager.startTask("task-B")

    delay(2_500L) // let tasks run for ~2 seconds

    println("Stopping all tasks...")
    manager.stopAll()
    println("All tasks stopped.")

    delay(1_000L) // verify no more output after stop
}

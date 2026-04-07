package problem

import kotlinx.coroutines.*
import kotlin.system.measureTimeMillis

/**
 * Problem 10: Comprehensive - Pipeline Simulator
 *
 * Q: Implement a simple pipeline that simulates builder-datasource's pattern.
 *
 *    Requirements:
 *    1. PipelineExecutor has its own CoroutineScope (SupervisorJob + Default)
 *    2. executePipeline() runs 3 nodes in sequence:
 *       - fetchNode: fetches data from DB (use Dispatchers.IO)
 *       - transformNode: transforms data (use Dispatchers.Default)
 *       - saveNode: saves result to DB (use Dispatchers.IO)
 *    3. Each node takes ~500ms (simulated with delay)
 *    4. Total pipeline time should be ~1500ms (sequential)
 *    5. Use withContext for dispatcher switching
 *    6. If any node fails, the pipeline should fail gracefully with try-catch
 *
 * Expected output:
 *   [IO thread] Fetching data...
 *   [Default thread] Transforming: raw-data
 *   [IO thread] Saving: RAW-DATA
 *   Pipeline result: RAW-DATA
 *   Total time: ~1500ms
 */
class PipelineExecutor {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    suspend fun executePipeline(): String {
        return try {
            val rawData = withContext(Dispatchers.IO) { fetchNode() }
            val uppercase = withContext(Dispatchers.Default) { transformNode(rawData) }
            withContext(Dispatchers.IO) { saveNode(uppercase) }
        } catch (e: Exception) {
            println("Pipeline failed: ${e.message}")
            "ERROR"
        }
    }

    private suspend fun fetchNode(): String {
        println("[${Thread.currentThread().name}] Fetching data...")
        delay(500L)
        return "raw-data"
    }

    private suspend fun transformNode(data: String): String {
        println("[${Thread.currentThread().name}] Transforming: $data")
        delay(500L)
        return data.uppercase()
    }

    private suspend fun saveNode(data: String): String {
        println("[${Thread.currentThread().name}] Saving: $data")
        delay(500L)
        return data
    }
}

fun main(): Unit = runBlocking {
    val executor = PipelineExecutor()

    val time = measureTimeMillis {
        val result = executor.executePipeline()
        println("Pipeline result: $result")
    }
    println("Total time: ${time}ms")
}

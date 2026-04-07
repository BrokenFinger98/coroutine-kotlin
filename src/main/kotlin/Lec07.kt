import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

suspend fun main() {
    val job = CoroutineScope(Dispatchers.Default).launch {
        delay(1000)
        printWithThread("Job 1")
    }

    job.join()
}
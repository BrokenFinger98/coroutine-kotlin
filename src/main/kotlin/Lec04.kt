import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main(): Unit = runBlocking {
    val job = launch(Dispatchers.Default) {
        var i = 1
        var nextPrintTime = System.currentTimeMillis()
        while (i <= 5) {
            if(nextPrintTime <= System.currentTimeMillis()) {
                printWithThread("${i++}번째 출력!")
                nextPrintTime += 1_000L
            }

            if(!isActive) {
                throw CancellationException()
            }
        }
    }

    delay(100)
    job.cancel()
}
fun lec04Example1(): Unit = runBlocking {
    val job1 = launch {
        delay(10)
        printWithThread("Job 1")
    }

    delay(100L)
    job1.cancel()
}
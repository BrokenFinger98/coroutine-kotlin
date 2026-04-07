package problem

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

/**
 * Problem 13: flowOn - Dispatcher Assignment
 *
 * Q1: For each position (A, B, C, D), which dispatcher runs it?
 *     Choose from: IO, Default, main
 *
 * Q2: How many internal channels does flowOn create in this chain?
 */
fun main() = runBlocking {
    flow {
        println("[A] ${Thread.currentThread().name}")
        emit(1)
    }
    .map {
        println("[B] ${Thread.currentThread().name}")
        it * 2
    }
    .flowOn(Dispatchers.IO)
    .onEach {
        println("[C] ${Thread.currentThread().name}")
    }
    .flowOn(Dispatchers.Default)
    .collect {
        println("[D] ${Thread.currentThread().name}")
    }

    // Q1 Answer:
    // A: IO
    // B: IO
    // C: Default
    // D: main

    // Q2 Answer (number of channels): 2
}

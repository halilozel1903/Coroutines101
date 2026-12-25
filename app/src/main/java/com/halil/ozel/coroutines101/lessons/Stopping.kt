package com.halil.ozel.coroutines101.lessons

import java.io.IOException
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.supervisorScope
import kotlinx.coroutines.withTimeoutOrNull

suspend fun cancellationExample(print: (String) -> Unit) = coroutineScope {
    val job = launch {
        try {
            repeat(10) {
                print("Working on part ${it + 1}")
                delay(1_000)
            }
        } finally {
            print("Cleaning up")
        }
    }
    delay(2_500)
    job.cancelAndJoin()
    print("Cancelled")
}

suspend fun timeoutExample(print: (String) -> Unit) {
    val fast = withTimeoutOrNull(2_000) { slowAnswer(after = 1_000) }
    print("With one second of work: $fast")
    val slow = withTimeoutOrNull(2_000) { slowAnswer(after = 5_000) }
    print("With five seconds of work: $slow")
}

private suspend fun slowAnswer(after: Long): String {
    delay(after)
    return "an answer"
}

suspend fun exceptionsExample(print: (String) -> Unit) {
    try {
        coroutineScope { oneFailsOneWorks("coroutineScope", print) }
    } catch (error: IOException) {
        print("coroutineScope: ${error.message}")
    }

    val handler = CoroutineExceptionHandler { _, error -> print("supervisorScope: ${error.message}") }
    supervisorScope {
        launch(handler) { fail() }
        launch {
            delay(1_000)
            print("supervisorScope: the other child is done")
        }
    }
}

private fun CoroutineScope.oneFailsOneWorks(name: String, print: (String) -> Unit) {
    launch { fail() }
    launch {
        delay(1_000)
        print("$name: the other child is done")
    }
}

private suspend fun fail(): Nothing {
    delay(500)
    throw IOException("no connection")
}

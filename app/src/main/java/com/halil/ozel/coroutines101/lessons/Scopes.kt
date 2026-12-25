package com.halil.ozel.coroutines101.lessons

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext

/** Each dispatcher runs its coroutine on a thread of its own. */
suspend fun dispatchersExample(print: (String) -> Unit) {
    withContext(Dispatchers.Main) { print("Main: ${threadName()}") }
    withContext(Dispatchers.IO) { print("IO: ${threadName()}") }
    withContext(Dispatchers.Default) { print("Default: ${threadName()}") }
}

private fun threadName(): String = Thread.currentThread().name.substringBefore(" @")

suspend fun coroutineScopeExample(print: (String) -> Unit) = coroutineScope {
    launch {
        delay(3_000)
        print("The outer coroutine is done")
    }
    coroutineScope {
        launch {
            delay(1_000)
            print("The inner coroutine is done")
        }
    }
    print("After the inner scope")
}

suspend fun runBlockingExample(print: (String) -> Unit) = withContext(Dispatchers.IO) {
    print("Before runBlocking")
    runBlocking {
        launch {
            delay(2_000)
            print("The coroutine is done")
        }
    }
    print("After runBlocking")
}

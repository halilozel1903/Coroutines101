package com.halil.ozel.coroutines101.lessons

import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

suspend fun launchExample(print: (String) -> Unit) = coroutineScope {
    print("Start")
    launch {
        delay(2_000)
        print("The coroutine is done")
    }
    print("End of the function")
}

suspend fun asyncExample(print: (String) -> Unit) = coroutineScope {
    val url = async { downloadUrl(print) }
    val name = async { downloadName(print) }
    print("Both downloads are running")
    print("${name.await()}: ${url.await()}")
}

suspend fun suspendExample(print: (String) -> Unit) {
    print("Downloading one after the other")
    val url = downloadUrl(print)
    val name = downloadName(print)
    print("$name: $url")
}

private suspend fun downloadUrl(print: (String) -> Unit): String {
    delay(2_000)
    print("The address is here")
    return "https://www.brooklyn99.com"
}

private suspend fun downloadName(print: (String) -> Unit): String {
    delay(3_000)
    print("The name is here")
    return "Brooklyn Nine-Nine"
}

@OptIn(DelicateCoroutinesApi::class)
fun globalScopeExample(print: (String) -> Unit) {
    print("Start")
    GlobalScope.launch {
        delay(2_000)
        print("The global coroutine is done")
    }
    print("End, no one waits for the global coroutine")
}

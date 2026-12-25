package com.halil.ozel.coroutines101.lessons

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope

/** One topic. [run] calls its print function with every line that the lesson has to say. */
class Lesson(
    val title: String,
    val explanation: String,
    val run: suspend CoroutineScope.(print: (String) -> Unit) -> Unit,
)

val Lessons = listOf(
    Lesson(
        title = "launch",
        explanation = "Starts a coroutine and goes on without waiting for it. The scope waits for it before it ends.",
        run = { launchExample(it) },
    ),
    Lesson(
        title = "async and await",
        explanation = "async starts a coroutine that has a result, and await waits for it. " +
            "Two tasks of two and three seconds take three seconds together, not five.",
        run = { asyncExample(it) },
    ),
    Lesson(
        title = "Suspend functions",
        explanation = "A suspend function can wait without blocking its thread. Called one after the other, " +
            "they also run one after the other.",
        run = { suspendExample(it) },
    ),
    Lesson(
        title = "Dispatchers",
        explanation = "A dispatcher decides which thread runs a coroutine: Main for the user interface, IO for the " +
            "network and files, and Default for calculations.",
        run = { dispatchersExample(it) },
    ),
    Lesson(
        title = "coroutineScope",
        explanation = "Waits for every coroutine that was started inside it, and only then goes on. " +
            "The outer coroutine takes longer, so it ends last.",
        run = { coroutineScopeExample(it) },
    ),
    Lesson(
        title = "runBlocking",
        explanation = "Blocks the current thread until its coroutines are done. That is fine in a main function and " +
            "in tests. On the main thread of an app it would freeze the screen, so this lesson runs it on another one.",
        run = { runBlockingExample(it) },
    ),
    Lesson(
        title = "GlobalScope",
        explanation = "Starts a coroutine that belongs to nothing. No one waits for it, and it keeps running after the " +
            "screen is gone. Prefer viewModelScope or lifecycleScope.",
        run = { globalScopeExample(it) },
    ),
    Lesson(
        title = "Cancellation",
        explanation = "A cancelled coroutine stops the next time it suspends. Its finally block still runs, " +
            "so it can clean up.",
        run = { cancellationExample(it) },
    ),
    Lesson(
        title = "Timeout",
        explanation = "withTimeoutOrNull cancels work that takes too long and returns null.",
        run = { timeoutExample(it) },
    ),
    Lesson(
        title = "Exceptions",
        explanation = "In a coroutineScope, one failure cancels the other children. In a supervisorScope, " +
            "the others go on.",
        run = { exceptionsExample(it) },
    ),
)

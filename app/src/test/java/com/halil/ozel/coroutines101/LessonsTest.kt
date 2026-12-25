package com.halil.ozel.coroutines101

import com.halil.ozel.coroutines101.lessons.asyncExample
import com.halil.ozel.coroutines101.lessons.cancellationExample
import com.halil.ozel.coroutines101.lessons.coroutineScopeExample
import com.halil.ozel.coroutines101.lessons.exceptionsExample
import com.halil.ozel.coroutines101.lessons.launchExample
import com.halil.ozel.coroutines101.lessons.suspendExample
import com.halil.ozel.coroutines101.lessons.timeoutExample
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.currentTime
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

/** Runs the lessons in virtual time, so a delay of three seconds takes no time at all. */
@OptIn(ExperimentalCoroutinesApi::class)
class LessonsTest {
    private val lines = mutableListOf<String>()
    private val print: (String) -> Unit = { lines += it }

    @Test
    fun `launch does not wait`() = runTest {
        launchExample(print)

        assertEquals(listOf("Start", "End of the function", "The coroutine is done"), lines)
    }

    @Test
    fun `async runs both downloads at the same time`() = runTest {
        asyncExample(print)

        assertEquals("Brooklyn Nine-Nine: https://www.brooklyn99.com", lines.last())
        assertEquals(3_000, currentTime)
    }

    @Test
    fun `suspend functions run one after the other`() = runTest {
        suspendExample(print)

        assertEquals("Brooklyn Nine-Nine: https://www.brooklyn99.com", lines.last())
        assertEquals(5_000, currentTime)
    }

    @Test
    fun `coroutineScope waits for its own children only`() = runTest {
        coroutineScopeExample(print)

        assertEquals(
            listOf("The inner coroutine is done", "After the inner scope", "The outer coroutine is done"),
            lines,
        )
    }

    @Test
    fun `a cancelled job cleans up`() = runTest {
        cancellationExample(print)

        assertEquals(
            listOf("Working on part 1", "Working on part 2", "Working on part 3", "Cleaning up", "Cancelled"),
            lines,
        )
    }

    @Test
    fun `a timeout gives null`() = runTest {
        timeoutExample(print)

        assertEquals(listOf("With one second of work: an answer", "With five seconds of work: null"), lines)
        assertEquals(3_000, currentTime)
    }

    @Test
    fun `only a supervisorScope lets the other child finish`() = runTest {
        exceptionsExample(print)

        assertEquals(
            listOf(
                "coroutineScope: no connection",
                "supervisorScope: no connection",
                "supervisorScope: the other child is done",
            ),
            lines,
        )
    }

    @Test
    fun `seconds have one decimal`() {
        assertEquals("2.5 s", formatSeconds(2_512))
    }
}

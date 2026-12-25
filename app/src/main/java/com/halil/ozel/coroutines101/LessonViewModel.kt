package com.halil.ozel.coroutines101

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.halil.ozel.coroutines101.lessons.Lesson
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancel
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LogLine(val milliseconds: Long, val text: String)

/** What the open lesson has printed so far. */
data class LessonRun(val lines: List<LogLine> = emptyList(), val isRunning: Boolean = false)

class LessonViewModel(private val now: () -> Long = System::currentTimeMillis) : ViewModel() {
    private val _run = MutableStateFlow(LessonRun())
    val run = _run.asStateFlow()

    private var job: Job? = null

    /** Marks the current run, so that lines of an earlier one are left out. */
    @Volatile
    private var latest: Any? = null

    /** Runs the lesson from the start. A lesson that is still running is cancelled first. */
    fun start(lesson: Lesson) {
        job?.cancel()
        val start = now()
        val current = Any()
        latest = current
        _run.value = LessonRun(isRunning = true)
        job = viewModelScope.launch {
            // Lessons print from different threads, and GlobalScope even prints after the lesson has ended.
            lesson.run(this) { text ->
                if (latest === current) _run.update { it.copy(lines = it.lines + LogLine(now() - start, text)) }
            }
            coroutineContext.ensureActive()
            _run.update { it.copy(isRunning = false) }
        }
    }

    fun stop() {
        latest = null
        job?.cancel()
        _run.value = LessonRun()
    }
}

package com.halil.ozel.coroutines101

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.halil.ozel.coroutines101.lessons.Lesson
import com.halil.ozel.coroutines101.lessons.Lessons
import java.util.Locale

class MainActivity : ComponentActivity() {
    private val viewModel: LessonViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(if (isSystemInDarkTheme()) darkColorScheme() else lightColorScheme()) {
                val run by viewModel.run.collectAsStateWithLifecycle()
                var open by rememberSaveable { mutableStateOf<Int?>(null) }
                val lesson = open?.let(Lessons::get)

                if (lesson == null) {
                    LessonList(onOpen = { open = it })
                } else {
                    val close = {
                        viewModel.stop()
                        open = null
                    }
                    BackHandler(onBack = close)
                    LessonScreen(lesson, run, onRun = { viewModel.start(lesson) }, onClose = close)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LessonList(onOpen: (Int) -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text("Coroutines 101") }) }) { padding ->
        LazyColumn(Modifier.fillMaxSize(), contentPadding = padding) {
            itemsIndexed(Lessons) { index, lesson ->
                ListItem(
                    supportingContent = {
                        Text(lesson.explanation, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    },
                    modifier = Modifier.clickable { onOpen(index) },
                ) {
                    Text("${index + 1}. ${lesson.title}")
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LessonScreen(lesson: Lesson, run: LessonRun, onRun: () -> Unit, onClose: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(lesson.title) },
                actions = { TextButton(onClick = onClose) { Text("All lessons") } },
            )
        },
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item { Text(lesson.explanation, style = MaterialTheme.typography.bodyLarge) }
            item { Button(onClick = onRun) { Text(if (run.isRunning) "Start again" else "Run") } }
            items(run.lines) { LogRow(it) }
            if (!run.isRunning && run.lines.isNotEmpty()) {
                item {
                    Text(
                        text = "The lesson has ended.",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
            }
        }
    }
}

@Composable
private fun LogRow(line: LogLine) {
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            text = formatSeconds(line.milliseconds),
            fontFamily = FontFamily.Monospace,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(line.text, fontFamily = FontFamily.Monospace)
    }
}

internal fun formatSeconds(milliseconds: Long): String = "%.1f s".format(Locale.US, milliseconds / 1000f)

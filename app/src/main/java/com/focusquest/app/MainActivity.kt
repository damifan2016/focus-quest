package com.focusquest.app

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FocusQuestApp()
        }
    }
}

data class FocusTask(
    val id: String,
    val title: String,
    val isComplete: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
)

@Composable
fun FocusQuestApp() {
    val context = LocalContext.current
    val store = remember { FocusQuestStore(context) }
    val tasks = remember { mutableStateListOf<FocusTask>().apply { addAll(store.loadTasks()) } }
    val sessions = remember { mutableStateListOf<Long>().apply { addAll(store.loadSessions()) } }

    fun saveTasks() {
        store.saveTasks(tasks)
    }

    fun saveSessions() {
        store.saveSessions(sessions)
    }

    MaterialTheme(colorScheme = focusQuestColors()) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background,
        ) {
            FocusQuestScreen(
                tasks = tasks.filterNot { it.isComplete },
                sessions = sessions,
                onAddTask = { title ->
                    tasks.add(0, FocusTask(id = UUID.randomUUID().toString(), title = title))
                    saveTasks()
                },
                onCompleteTask = { id ->
                    val index = tasks.indexOfFirst { it.id == id }
                    if (index >= 0) {
                        tasks[index] = tasks[index].copy(isComplete = true)
                        saveTasks()
                    }
                },
                onDeleteTask = { id ->
                    tasks.removeAll { it.id == id }
                    saveTasks()
                },
                onSessionComplete = {
                    sessions.add(System.currentTimeMillis())
                    saveSessions()
                },
            )
        }
    }
}

@Composable
private fun FocusQuestScreen(
    tasks: List<FocusTask>,
    sessions: List<Long>,
    onAddTask: (String) -> Unit,
    onCompleteTask: (String) -> Unit,
    onDeleteTask: (String) -> Unit,
    onSessionComplete: () -> Unit,
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Spacer(modifier = Modifier.height(14.dp))
            Header()
        }
        item {
            ProgressPanel(sessions = sessions)
        }
        item {
            TimerPanel(onSessionComplete = onSessionComplete)
        }
        item {
            TaskPanel(
                tasks = tasks,
                onAddTask = onAddTask,
                onCompleteTask = onCompleteTask,
                onDeleteTask = onDeleteTask,
            )
        }
        item {
            ProPlaceholder()
            Spacer(modifier = Modifier.height(18.dp))
        }
    }
}

@Composable
private fun Header() {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            text = "Focus Quest",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
        )
        Text(
            text = "Pick a task. Run a focus session. Keep the streak alive.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.72f),
        )
    }
}

@Composable
private fun ProgressPanel(sessions: List<Long>) {
    val stats = progressStats(sessions)

    SectionCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column {
                Text("Today's progress", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text("Level ${stats.level}", color = MaterialTheme.colorScheme.primary)
            }
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = stats.xp.toString(),
                    modifier = Modifier.testTag("progress-xp-badge"),
                    color = MaterialTheme.colorScheme.onPrimary,
                    fontWeight = FontWeight.Bold,
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            StatChip(label = "Sessions", value = stats.todaySessions.toString(), tag = "progress-sessions")
            StatChip(label = "Streak", value = "${stats.streak} days", tag = "progress-streak")
            StatChip(label = "XP", value = stats.xp.toString(), tag = "progress-xp")
        }
    }
}

@Composable
private fun TimerPanel(onSessionComplete: () -> Unit) {
    var selectedPreset by remember { mutableStateOf(TIMER_PRESETS.first()) }
    var remainingSeconds by remember { mutableIntStateOf(selectedPreset.seconds) }
    var isRunning by remember { mutableStateOf(false) }
    var completionRecordedAt by remember { mutableLongStateOf(0L) }

    fun completeSession() {
        if (completionRecordedAt == 0L) {
            isRunning = false
            remainingSeconds = 0
            completionRecordedAt = System.currentTimeMillis()
            if (selectedPreset.mode == TimerMode.FOCUS) {
                onSessionComplete()
            }
        }
    }

    LaunchedEffect(isRunning, remainingSeconds) {
        if (isRunning && remainingSeconds > 0) {
            delay(1_000)
            remainingSeconds -= 1
        }
        if (remainingSeconds == 0 && completionRecordedAt == 0L) {
            completeSession()
        }
    }

    SectionCard {
        Text(
            text = if (selectedPreset.mode == TimerMode.FOCUS) "Focus timer" else "Break timer",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
        )
        Spacer(modifier = Modifier.height(10.dp))
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            TIMER_PRESETS.forEach { preset ->
                val isSelected = selectedPreset == preset
                if (isSelected) {
                    Button(
                        onClick = {},
                        modifier = Modifier.testTag("timer-preset-${preset.label}"),
                    ) {
                        Text(preset.label)
                    }
                } else {
                    OutlinedButton(
                        onClick = {
                            selectedPreset = preset
                            remainingSeconds = preset.seconds
                            isRunning = false
                            completionRecordedAt = 0L
                        },
                        modifier = Modifier.testTag("timer-preset-${preset.label}"),
                    ) {
                        Text(preset.label)
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = formatTimer(remainingSeconds),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("timer-value"),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.displayLarge,
            fontWeight = FontWeight.Bold,
        )
        Spacer(modifier = Modifier.height(14.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(
                onClick = {
                    if (isRunning) {
                        isRunning = false
                    } else {
                        if (remainingSeconds == 0) {
                            remainingSeconds = selectedPreset.seconds
                            completionRecordedAt = 0L
                        }
                        isRunning = true
                    }
                },
                modifier = Modifier
                    .weight(1f)
                    .testTag("timer-toggle"),
            ) {
                Text(if (isRunning) "Pause" else if (remainingSeconds < selectedPreset.seconds) "Resume" else "Start")
            }
            OutlinedButton(
                onClick = {
                    isRunning = false
                    remainingSeconds = selectedPreset.seconds
                    completionRecordedAt = 0L
                },
                modifier = Modifier
                    .weight(1f)
                    .testTag("timer-reset"),
            ) {
                Text("Reset")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TaskPanel(
    tasks: List<FocusTask>,
    onAddTask: (String) -> Unit,
    onCompleteTask: (String) -> Unit,
    onDeleteTask: (String) -> Unit,
) {
    var draft by remember { mutableStateOf("") }
    val submitTask = {
        val title = draft.trim()
        if (title.isNotEmpty()) {
            onAddTask(title)
            draft = ""
        }
    }

    SectionCard {
        Text("Tasks", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        Spacer(modifier = Modifier.height(10.dp))
        OutlinedTextField(
            value = draft,
            onValueChange = { draft = it },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("task-input"),
            placeholder = { Text("What will you focus on?") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(onDone = { submitTask() }),
        )
        Spacer(modifier = Modifier.height(10.dp))
        Button(
            onClick = submitTask,
            enabled = draft.trim().isNotEmpty(),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("add-task-button"),
        ) {
            Text("Add task")
        }
        Spacer(modifier = Modifier.height(12.dp))

        if (tasks.isEmpty()) {
            EmptyTasks()
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                tasks.forEachIndexed { index, task ->
                    TaskRow(
                        task = task,
                        onCompleteTask = onCompleteTask,
                        onDeleteTask = onDeleteTask,
                    )
                    if (index < tasks.lastIndex) {
                        HorizontalDivider(color = DividerDefaults.color.copy(alpha = 0.22f))
                    }
                }
            }
        }
    }
}

@Composable
private fun TaskRow(
    task: FocusTask,
    onCompleteTask: (String) -> Unit,
    onDeleteTask: (String) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = task.title,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.bodyLarge,
        )
        Button(
            onClick = { onCompleteTask(task.id) },
            modifier = Modifier.testTag("complete-task-button"),
        ) {
            Text("Done")
        }
        OutlinedButton(
            onClick = { onDeleteTask(task.id) },
            modifier = Modifier.testTag("delete-task-button"),
        ) {
            Text("Delete")
        }
    }
}

@Composable
private fun EmptyTasks() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.48f))
            .padding(18.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = "No active tasks yet. Add one small thing to begin.",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun ProPlaceholder() {
    SectionCard {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text("Pro later", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Text(
                    text = "Themes, custom timers, and AI planning can live here after the free loop works.",
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.68f),
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Button(
                onClick = {},
                enabled = false,
                colors = ButtonDefaults.buttonColors(disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant),
            ) {
                Text("Locked")
            }
        }
    }
}

@Composable
private fun SectionCard(content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            content = content,
        )
    }
}

@Composable
private fun StatChip(label: String, value: String, tag: String) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.72f))
            .padding(horizontal = 14.dp, vertical = 10.dp)
            .testTag(tag),
    ) {
        Text(text = value, fontWeight = FontWeight.Bold)
        Text(text = label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

private fun focusQuestColors() = darkColorScheme(
    primary = Color(0xFFF6C453),
    onPrimary = Color(0xFF172033),
    background = Color(0xFF111827),
    onBackground = Color(0xFFF9FAFB),
    surface = Color(0xFF1F2937),
    onSurface = Color(0xFFF9FAFB),
    surfaceVariant = Color(0xFF374151),
    onSurfaceVariant = Color(0xFFD1D5DB),
)

class FocusQuestStore(context: Context) {
    private val preferences = context.getSharedPreferences("focus_quest", Context.MODE_PRIVATE)

    fun loadTasks(): List<FocusTask> {
        val raw = preferences.getString("tasks", "[]") ?: "[]"
        val array = JSONArray(raw)
        return List(array.length()) { index ->
            val item = array.getJSONObject(index)
            FocusTask(
                id = item.getString("id"),
                title = item.getString("title"),
                isComplete = item.optBoolean("isComplete", false),
                createdAt = item.optLong("createdAt", System.currentTimeMillis()),
            )
        }
    }

    fun saveTasks(tasks: List<FocusTask>) {
        val array = JSONArray()
        tasks.forEach { task ->
            array.put(
                JSONObject()
                    .put("id", task.id)
                    .put("title", task.title)
                    .put("isComplete", task.isComplete)
                    .put("createdAt", task.createdAt),
            )
        }
        preferences.edit().putString("tasks", array.toString()).apply()
    }

    fun loadSessions(): List<Long> {
        val raw = preferences.getString("sessions", "[]") ?: "[]"
        val array = JSONArray(raw)
        return List(array.length()) { index -> array.getLong(index) }
    }

    fun saveSessions(sessions: List<Long>) {
        val array = JSONArray()
        sessions.forEach { array.put(it) }
        preferences.edit().putString("sessions", array.toString()).apply()
    }
}

package ru.module2.practice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val initialTask = intent.getIntExtra("task", 1)
        val roundDemo = intent.getBooleanExtra("round", false)
        setContent {
            PracticeTheme {
                var task by rememberSaveable { mutableIntStateOf(initialTask) }
                var menu by remember { mutableStateOf(false) }
                Scaffold(topBar = {
                    TopAppBar(
                        title = { Text("FirstComposeProject") },
                        actions = {
                            Box {
                                TextButton(onClick = { menu = true }) {
                                    Text("Задания", color = Color.White)
                                }
                                DropdownMenu(expanded = menu, onDismissRequest = { menu = false }) {
                                    (1..10).forEach { number ->
                                        DropdownMenuItem(onClick = { task = number; menu = false }) {
                                            Text("Задание $number")
                                        }
                                    }
                                }
                            }
                        }
                    )
                }) { padding ->
                    Box(Modifier.fillMaxSize().padding(padding)) {
                        when (task) {
                            1 -> Hello(if (BuildConfig.USE_NULL_NAME) null else "Андрей")
                            2 -> if (roundDemo) RoundPreviewDemo() else HelloPreviewContent()
                            3 -> Column(Modifier.verticalScroll(rememberScrollState())) { TextStyles() }
                            4 -> SampleButton()
                            5 -> InitialsBox()
                            6 -> Column { CircleCorner(); CircleScaled() }
                            7 -> ContactExamples()
                            8, 9 -> WaterTracker()
                            10 -> ShoppingCartScreen()
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PracticeTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colors = lightColors(primary = Color(0xFF6200EE), primaryVariant = Color(0xFF3700B3)),
        content = content
    )
}


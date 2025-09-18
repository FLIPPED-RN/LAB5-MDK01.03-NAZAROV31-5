package com.example.lab5_isp31_explicit_intents

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.lab5_isp31_explicit_intents.ui.theme.Lab5isp31explicitintentsTheme
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab5isp31explicitintentsTheme {
                AppScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScreen() {
    var expanded by remember { mutableStateOf(false) }
    var showAbout by remember { mutableStateOf(false) }
    var showHelp by remember { mutableStateOf(false) }
    var showBegin by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Приложение для конвертации") },
                actions = {
                    IconButton(onClick = { expanded = true }) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "Menu"
                        )
                    }
                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Begin") },
                            onClick = {
                                expanded = false
                                showBegin = true
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Help") },
                            onClick = {
                                expanded = false
                                showHelp = true
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("About") },
                            onClick = {
                                expanded = false
                                showAbout = true
                            }
                        )
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
            Text("Открой меню сверху (⋮) и выбери команду")
        }
    }

    if (showAbout) {
        AlertDialog(
            onDismissRequest = { showAbout = false },
            title = { Text("About") },
            text = { Text("Назаров Руслан\nЛабараторная 5") },
            confirmButton = {
                TextButton(onClick = { showAbout = false }) { Text("OK") }
            }
        )
    }

    if (showHelp) {
        AlertDialog(
            onDismissRequest = { showHelp = false },
            title = { Text("Help") },
            text = { Text("введи число в десятичной системе и выбери систему перевода (2 8 или 16)") },
            confirmButton = {
                TextButton(onClick = { showHelp = false }) { Text("OK") }
            }
        )
    }

    if (showBegin) {
        BeginDialog(onDismiss = { showBegin = false })
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BeginDialog(onDismiss: () -> Unit) {
    var input by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    var selectedSystem by remember { mutableStateOf(10) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Конвертор") },
        text = {
            Column {
                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    label = { Text("Input") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))
                Text("Результат: $result")

                Spacer(modifier = Modifier.height(12.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = selectedSystem == 2,
                        onClick = { selectedSystem = 2 })
                    Text("2")

                    Spacer(modifier = Modifier.width(8.dp))

                    RadioButton(
                        selected = selectedSystem == 8,
                        onClick = { selectedSystem = 8 })
                    Text("8")

                    Spacer(modifier = Modifier.width(8.dp))

                    RadioButton(
                        selected = selectedSystem == 16,
                        onClick = { selectedSystem = 16 })
                    Text("16")
                }
            }
        },
        confirmButton = {
            Row {
                Button(onClick = {
                    val num = input.toIntOrNull()
                    result = if (num != null) {
                        when (selectedSystem) {
                            2 -> Integer.toBinaryString(num)
                            8 -> Integer.toOctalString(num)
                            16 -> Integer.toHexString(num).uppercase()
                            else -> ""
                        }
                    } else {
                        "введи число!"
                    }
                }) {
                    Text("Do")
                }

                Spacer(modifier = Modifier.width(8.dp))

                Button(onClick = onDismiss) {
                    Text("OK")
                }
            }
        }
    )
}

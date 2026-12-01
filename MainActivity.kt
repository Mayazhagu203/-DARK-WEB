package com.darkweb.luxury

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Black = Color(0xFF090B0D)
private val Panel = Color(0xFF15191D)
private val Gold = Color(0xFFD6AD55)
private val Muted = Color(0xFFB6B0A3)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { DarkWebApp() }
    }
}

@Composable
fun DarkWebApp() {
    var selected by remember { mutableStateOf("Dashboard") }
    var notifications by remember { mutableStateOf(true) }
    var approval by remember { mutableStateOf(true) }
    var biometric by remember { mutableStateOf(false) }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Black,
        surface = Panel,
        primary = Gold,
        onPrimary = Black,
        onBackground = Color.White,
        onSurface = Color.White
    )) {
        Scaffold(
            containerColor = Black,
            bottomBar = {
                NavigationBar(containerColor = Panel) {
                    listOf("Dashboard", "Devices", "Admin", "Profile", "Settings").forEach {
                        NavigationBarItem(
                            selected = selected == it,
                            onClick = { selected = it },
                            icon = {
                                Text(
                                    when (it) {
                                        "Dashboard" -> "⌂"
                                        "Devices" -> "▣"
                                        "Admin" -> "♛"
                                        "Profile" -> "●"
                                        else -> "⚙"
                                    },
                                    color = Gold
                                )
                            },
                            label = { Text(it, fontSize = 10.sp) }
                        )
                    }
                }
            }
        ) { padding ->
            Column(
                Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .background(Black)
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    "DARK WEB",
                    color = Gold,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Black
                )

                Text(
                    "LUXURY CONTROL CENTER",
                    color = Muted,
                    fontSize = 11.sp,
                    letterSpacing = 2.sp
                )

                when (selected) {
                    "Dashboard" -> {
                        Text("Welcome, Admin", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                        InfoCard("SECURE STATUS", "Your dashboard is ready")
                        InfoCard("CONNECTED DEVICES", "No devices paired yet")
                        InfoCard("REMOTE SESSIONS", "No active sessions")
                    }

                    "Devices" -> {
                        Text("Device Pairing", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                        InfoCard(
                            "PAIR A DEVICE",
                            "Pairing service will be connected in a future backend update."
                        )
                        Text(
                            "Remote access must be approved on the receiving device before a session starts.",
                            color = Muted
                        )
                    }

                    "Admin" -> {
                        Text("Single Admin", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                        InfoCard(
                            "ADMIN MODE",
                            "Demo interface only — secure account authentication is not configured."
                        )
                    }

                    "Profile" -> {
                        Text("Profile", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                        var name by remember { mutableStateOf("Admin") }
                        OutlinedTextField(
                            value = name,
                            onValueChange = { name = it },
                            label = { Text("Display name") }
                        )
                    }

                    "Settings" -> {
                        Text("Settings", fontSize = 24.sp, fontWeight = FontWeight.Bold)

                        SettingRow("Notifications", notifications) {
                            notifications = it
                        }

                        SettingRow("Require device approval", approval) {
                            approval = it
                        }

                        SettingRow("Biometric lock (UI demo)", biometric) {
                            biometric = it
                        }

                        Text(
                            "Biometric toggle is a demo setting; full app-launch lock is not implemented.",
                            color = Muted,
                            fontSize = 12.sp
                        )
                    }
                }

                Spacer(Modifier.height(8.dp))

                Text(
                    "BLACK • GOLD • SECURE BY CONSENT",
                    color = Gold,
                    fontSize = 10.sp,
                    letterSpacing = 1.sp
                )
            }
        }
    }
}

@Composable
private fun InfoCard(title: String, detail: String) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Panel),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(title, color = Gold, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Text(detail, color = Color.White, fontSize = 15.sp)
        }
    }
}

@Composable
private fun SettingRow(
    title: String,
    checked: Boolean,
    onChecked: (Boolean) -> Unit
) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, Modifier.weight(1f), color = Color.White)
        Switch(checked = checked, onCheckedChange = onChecked)
    }
}

package com.musehub

import androidx.activity.compose.setContent
import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat

data class MuseContact(val slot: Int, val title: String, val subtitle: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Color(0xFF075E54),
                    secondary = Color(0xFF128C7E),
                    background = Color(0xFFF7F7F7)
                )
            ) { MuseHome(
                onOpen = { slot ->
                    val clazz = when (slot) {
                        1 -> MuseAccountActivity1::class.java
                        2 -> MuseAccountActivity2::class.java
                        3 -> MuseAccountActivity3::class.java
                        4 -> MuseAccountActivity4::class.java
                        5 -> MuseAccountActivity5::class.java
                        6 -> MuseAccountActivity6::class.java
                        7 -> MuseAccountActivity7::class.java
                        8 -> MuseAccountActivity8::class.java
                        9 -> MuseAccountActivity9::class.java
                        10 -> MuseAccountActivity10::class.java
                        11 -> MuseAccountActivity11::class.java
                        12 -> MuseAccountActivity12::class.java
                        13 -> MuseAccountActivity13::class.java
                        14 -> MuseAccountActivity14::class.java
                        15 -> MuseAccountActivity15::class.java
                        16 -> MuseAccountActivity16::class.java
                        17 -> MuseAccountActivity17::class.java
                        18 -> MuseAccountActivity18::class.java
                        19 -> MuseAccountActivity19::class.java
                        20 -> MuseAccountActivity20::class.java
                        21 -> MuseAccountActivity21::class.java
                        22 -> MuseAccountActivity22::class.java
                        23 -> MuseAccountActivity23::class.java
                        24 -> MuseAccountActivity24::class.java
                        25 -> MuseAccountActivity25::class.java
                        26 -> MuseAccountActivity26::class.java
                        27 -> MuseAccountActivity27::class.java
                        28 -> MuseAccountActivity28::class.java
                        29 -> MuseAccountActivity29::class.java
                        else -> MuseAccountActivity30::class.java
                    }
                    startActivity(Intent(this, clazz).putExtra("slot", slot))
                }
            ) }
        }
    }
}

@Composable
private fun MuseHome(onOpen: (Int) -> Unit) {
    val prefs = androidx.compose.ui.platform.LocalContext.current
        .getSharedPreferences("musehub_contacts", android.content.Context.MODE_PRIVATE)
    var contacts by remember {
        mutableStateOf((1..15).map { i ->
            MuseContact(i, prefs.getString("name_$i", defaultName(i)) ?: defaultName(i),
                "Tap to open this account")
        })
    }
    var query by remember { mutableStateOf("") }
    var showAdd by remember { mutableStateOf(false) }
    var newName by remember { mutableStateOf("") }
    val context = androidx.compose.ui.platform.LocalContext.current

    Scaffold(
        topBar = {
            Column(Modifier.background(Color(0xFF075E54))) {
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 17.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Muse Hub", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                    Icon(Icons.Default.Search, null, tint = Color.White, modifier = Modifier.padding(end = 18.dp))
                    Icon(Icons.Default.Settings, null, tint = Color.White)
                }
                Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("CHATS", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    Text("${contacts.size} ACCOUNTS", color = Color.White.copy(alpha=.85f), fontSize = 12.sp)
                    Text("VOICE READY", color = Color.White.copy(alpha=.85f), fontSize = 12.sp)
                }
            }
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAdd = true }, containerColor = Color(0xFF128C7E), contentColor = Color.White) {
                Icon(Icons.Default.Add, contentDescription = "Add account")
            }
        }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).background(Color(0xFFF7F7F7))) {
            OutlinedTextField(
                value = query, onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp),
                placeholder = { Text("Search channels") }, singleLine = true,
                shape = RoundedCornerShape(24.dp)
            )
            LazyColumn {
                items(contacts.filter { it.title.contains(query, true) }) { contact ->
                    Row(
                        Modifier.fillMaxWidth().clickable { onOpen(contact.slot) }.padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(Modifier.size(52.dp).background(Color(0xFFE1ECE9), CircleShape), contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.Chat, null, tint = Color(0xFF075E54))
                        }
                        Column(Modifier.weight(1f).padding(start = 13.dp)) {
                            Text(contact.title, fontWeight = FontWeight.SemiBold, fontSize = 16.sp, color = Color(0xFF161616))
                            Text(contact.subtitle, color = Color(0xFF777777), fontSize = 13.sp, maxLines = 1)
                        }
                        Text("›", color = Color(0xFF128C7E), fontSize = 26.sp)
                    }
                    HorizontalDivider(color = Color(0xFFEAEAEA), modifier = Modifier.padding(start = 80.dp))
                }
            }
        }
    }

    if (showAdd) {
        AlertDialog(
            onDismissRequest = { showAdd = false },
            title = { Text("Add Muse channel") },
            text = {
                Column {
                    Text("Choose a channel name for the next available account slot.")
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(newName, { newName = it }, label = { Text("e.g. Finance Channel") }, singleLine = true)
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val slot = (1..30).firstOrNull { n -> contacts.none { it.slot == n } }
                    if (slot != null && newName.isNotBlank()) {
                        prefs.edit().putString("name_$slot", newName.trim()).apply()
                        contacts = (contacts + MuseContact(slot, newName.trim(), "Tap to sign in")).sortedBy { it.slot }
                    }
                    newName = ""; showAdd = false
                }) { Text("Add") }
            },
            dismissButton = { TextButton(onClick = { showAdd = false }) { Text("Cancel") } }
        )
    }
}

private fun defaultName(i: Int) = when(i) {
    1 -> "History Channel"; 2 -> "Horror Stories"; 3 -> "Science Channel"
    4 -> "Finance Channel"; 5 -> "Documentary Channel"; 6 -> "Facts Channel"
    else -> "Muse Account $i"
}

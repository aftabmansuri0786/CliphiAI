package com.cliphi.ai

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF090B10)
private val Panel = Color(0xFF151923)
private val Accent = Color(0xFFB8F34A)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { CliphiApp() }
    }
}

@Composable
fun CliphiApp() {
    var selectedVideo by remember { mutableStateOf<Uri?>(null) }
    var sourceLabel by remember { mutableStateOf("No video selected") }
    var url by remember { mutableStateOf("") }
    var notice by remember { mutableStateOf("Choose a video to prepare your first AI clip project.") }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            selectedVideo = uri
            sourceLabel = uri.lastPathSegment ?: "Video selected"
            notice = "Video selected. AI processing will be connected after backend setup."
        }
    }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Bg, surface = Panel, primary = Accent,
        onPrimary = Color(0xFF11140A), onBackground = Color.White,
        onSurface = Color.White
    )) {
        Scaffold(containerColor = Bg) { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(20.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                item {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(color = Accent, shape = RoundedCornerShape(12.dp)) {
                            Icon(Icons.Default.AutoAwesome, null, tint = Color.Black, modifier = Modifier.padding(10.dp))
                        }
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text("Cliphi AI", fontSize = 25.sp, fontWeight = FontWeight.ExtraBold)
                            Text("Turn long videos into short moments", color = Color.LightGray, fontSize = 12.sp)
                        }
                    }
                }
                item {
                    Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(22.dp)).padding(18.dp)) {
                        Text("Create your clips", fontSize = 21.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        Text("Upload a video or paste a supported source link.", color = Color.LightGray)
                        Spacer(Modifier.height(16.dp))
                        Button(
                            onClick = { picker.launch(arrayOf("video/*")) },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = Accent, contentColor = Color.Black)
                        ) {
                            Icon(Icons.Default.VideoLibrary, null)
                            Spacer(Modifier.width(8.dp))
                            Text("Choose video from phone", fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.height(8.dp))
                        Text(sourceLabel, color = Accent, fontSize = 12.sp)
                        Spacer(Modifier.height(14.dp))
                        OutlinedTextField(
                            value = url, onValueChange = { url = it },
                            modifier = Modifier.fillMaxWidth(),
                            label = { Text("Video link (supported sources)") },
                            singleLine = true
                        )
                        Spacer(Modifier.height(12.dp))
                        OutlinedButton(
                            onClick = { notice = if (url.isBlank()) "Paste a video link first." else "Link saved locally. Source import needs backend integration and rights-compatible access." },
                            modifier = Modifier.fillMaxWidth()
                        ) { Text("Use video link") }
                    }
                }
                item {
                    Text("AI clip settings", fontSize = 19.sp, fontWeight = FontWeight.Bold)
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        SettingCard("Clip length", "30–60 sec", Modifier.weight(1f))
                        SettingCard("Format", "9:16 Shorts", Modifier.weight(1f))
                    }
                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        SettingCard("Captions", "Auto subtitles", Modifier.weight(1f))
                        SettingCard("Export", "Up to 1080p*", Modifier.weight(1f))
                    }
                    Text("*1080p export depends on server capacity and final processing setup.", color = Color.Gray, fontSize = 10.sp)
                }
                item {
                    Button(
                        onClick = { notice = if (selectedVideo == null && url.isBlank()) "Select a video or enter a link first." else "Project prepared. Connect and deploy the AI backend to start real clipping." },
                        modifier = Modifier.fillMaxWidth().height(54.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Accent, contentColor = Color.Black)
                    ) {
                        Icon(Icons.Default.Add, null)
                        Spacer(Modifier.width(8.dp))
                        Text("Generate AI Clips", fontWeight = FontWeight.Bold)
                    }
                }
                item {
                    Text("Project status", fontWeight = FontWeight.Bold)
                    Text(notice, color = Color.LightGray, modifier = Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(14.dp)).padding(14.dp))
                }
                item {
                    Text("Your workspace", fontSize = 19.sp, fontWeight = FontWeight.Bold)
                    Text("Your generated clips and editing history will appear here after backend and storage are connected.", color = Color.LightGray)
                }
                item {
                    Text("CLIPHI AI  •  BUILD 1.0.0", color = Color.Gray, fontSize = 10.sp, modifier = Modifier.fillMaxWidth().wrapContentWidth(Alignment.CenterHorizontally))
                }
            }
        }
    }
}

@Composable
private fun SettingCard(title: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier.background(Panel, RoundedCornerShape(15.dp)).padding(14.dp)) {
        Text(title, color = Color.LightGray, fontSize = 12.sp)
        Spacer(Modifier.height(5.dp))
        Text(value, color = Accent, fontWeight = FontWeight.Bold)
    }
}

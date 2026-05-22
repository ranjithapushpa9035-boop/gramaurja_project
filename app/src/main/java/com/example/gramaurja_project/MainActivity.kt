package com.example.gramaurja_project

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import kotlinx.coroutines.delay

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            MaterialTheme {

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF050816)
                ) {
                    GramaUrjaApp()
                }
            }
        }
    }
}

data class Zone(
    val zoneName: String,
    val district: String,
    val powerOn: Boolean
)

@Composable
fun GramaUrjaApp() {

    var currentScreen by remember { mutableStateOf("splash") }

    var selectedZone by remember {
        mutableStateOf(
            Zone(
                "Kolar Zone 1",
                "Kolar",
                false
            )
        )
    }

    var currentStatus by remember { mutableStateOf(false) }

    var reportedTime by remember {
        mutableLongStateOf(System.currentTimeMillis())
    }

    var pumpDuration by remember { mutableStateOf(90f) }

    val zones = listOf(

        Zone(
            "Kolar Zone 1",
            "Kolar",
            false
        ),

        Zone(
            "Doddaballapur Zone 1",
            "Bangalore Rural",
            true
        ),

        Zone(
            "Tumkur Zone 2",
            "Tumkur",
            false
        ),

        Zone(
            "Hassan Zone 1",
            "Hassan",
            true
        ),

        Zone(
            "Mandya Zone 3",
            "Mandya",
            false
        ),

        Zone(
            "Mysuru Zone 1",
            "Mysuru",
            true
        )
    )

    when (currentScreen) {

        "splash" -> {

            SplashScreen {
                currentScreen = "zone"
            }
        }

        "zone" -> {

            ZoneScreen(
                zones = zones,

                onZoneClick = {

                    selectedZone = it
                    currentStatus = it.powerOn
                    reportedTime = System.currentTimeMillis()

                    currentScreen = "status"
                }
            )
        }

        "status" -> {

            StatusScreen(
                zone = selectedZone,
                powerOn = currentStatus,
                reportedTime = reportedTime,

                onPowerOn = {

                    currentStatus = true
                    reportedTime = System.currentTimeMillis()
                },

                onPowerOff = {

                    currentStatus = false
                    reportedTime = System.currentTimeMillis()
                },

                onChangeZone = {
                    currentScreen = "zone"
                },

                onOpenPump = {
                    currentScreen = "pump"
                }
            )
        }

        "pump" -> {

            PumpTimerScreen(
                duration = pumpDuration,

                onDurationChange = {
                    pumpDuration = it
                },

                onBack = {
                    currentScreen = "status"
                }
            )
        }
    }
}

@Composable
fun SplashScreen(
    onFinished: () -> Unit
) {

    LaunchedEffect(Unit) {

        delay(2000)

        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF050816)),

        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "⚡",
                fontSize = 90.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Grama-Urja",
                color = Color(0xFF39D353),
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Crowdsourced Power Monitor",
                color = Color.Gray,
                fontSize = 18.sp
            )
        }
    }
}

@Composable
fun ZoneScreen(
    zones: List<Zone>,
    onZoneClick: (Zone) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF050816))
            .padding(16.dp)
    ) {

        Text(
            text = "⚡ Select Zone",
            color = Color(0xFF39D353),
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Real-time power monitoring across Karnataka.",
            color = Color.Gray,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn {

            items(zones) { zone ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                        .clickable {

                            onZoneClick(zone)
                        },

                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF111827)
                    ),

                    shape = RoundedCornerShape(24.dp)
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),

                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Column {

                            Text(
                                text = zone.zoneName,
                                color = Color.White,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(5.dp))

                            Text(
                                text = zone.district,
                                color = Color.Gray,
                                fontSize = 16.sp
                            )
                        }

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            Text(
                                text = "⚡",
                                fontSize = 34.sp,

                                color =
                                    if (zone.powerOn)
                                        Color(0xFF39D353)
                                    else
                                        Color.Red
                            )

                            Text(
                                text =
                                    if (zone.powerOn)
                                        "ON"
                                    else
                                        "OFF",

                                color =
                                    if (zone.powerOn)
                                        Color(0xFF39D353)
                                    else
                                        Color.Red,

                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StatusScreen(
    zone: Zone,
    powerOn: Boolean,
    reportedTime: Long,
    onPowerOn: () -> Unit,
    onPowerOff: () -> Unit,
    onChangeZone: () -> Unit,
    onOpenPump: () -> Unit
) {

    val currentTime = System.currentTimeMillis()

    val difference = currentTime - reportedTime

    val minutesAgo = difference / 60000

    val formattedTime =
        SimpleDateFormat(
            "hh:mm a",
            Locale.getDefault()
        ).format(Date(reportedTime))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF050816))
            .padding(16.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),

            horizontalArrangement = Arrangement.SpaceBetween,

            verticalAlignment = Alignment.CenterVertically
        ) {

            Column {

                Text(
                    text = "GramaUrja",
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = zone.zoneName,
                    color = Color.Gray,
                    fontSize = 18.sp
                )
            }

            Button(
                onClick = {
                    onChangeZone()
                }
            ) {

                Text(text = "Change")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(350.dp),

            colors = CardDefaults.cardColors(

                containerColor =
                    if (powerOn)
                        Color(0xFF003B0F)
                    else
                        Color(0xFF3B0000)
            ),

            shape = RoundedCornerShape(30.dp)
        ) {

            Column(
                modifier = Modifier.fillMaxSize(),

                verticalArrangement = Arrangement.Center,

                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "⚡",

                    fontSize = 90.sp,

                    color =
                        if (powerOn)
                            Color.Green
                        else
                            Color.Red
                )

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text =
                        if (powerOn)
                            "POWER IS ON"
                        else
                            "POWER IS OFF",

                    color =
                        if (powerOn)
                            Color.Green
                        else
                            Color.Red,

                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(25.dp))

                Text(
                    text = "$minutesAgo min ago",
                    color = Color.LightGray,
                    fontSize = 20.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Reported at: $formattedTime",
                    color = Color.Gray,
                    fontSize = 18.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "Report Current Status",
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                onPowerOn()
            },

            modifier = Modifier.fillMaxWidth(),

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF39D353)
            )
        ) {

            Text(
                text = "⚡ POWER IS ON",
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {

                onPowerOff()
            },

            modifier = Modifier.fillMaxWidth(),

            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Red
            )
        ) {

            Text(
                text = "✖ POWER IS OFF",
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(25.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable {

                    onOpenPump()
                },

            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF111827)
            ),

            shape = RoundedCornerShape(24.dp)
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),

                horizontalArrangement = Arrangement.SpaceBetween,

                verticalAlignment = Alignment.CenterVertically
            ) {

                Column {

                    Text(
                        text = "Smart Pump Timer",
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(5.dp))

                    Text(
                        text = "Optimize irrigation timing",
                        color = Color.Gray,
                        fontSize = 16.sp
                    )
                }

                Button(
                    onClick = {

                        onOpenPump()
                    }
                ) {

                    Text(text = "Open")
                }
            }
        }
    }
}

@Composable
fun PumpTimerScreen(
    duration: Float,
    onDurationChange: (Float) -> Unit,
    onBack: () -> Unit
) {

    var selectedCrop by remember { mutableStateOf("Rice / Paddy") }

    val cropRecommendations = mapOf(
        "Rice / Paddy" to "Recommended: 60 - 120 min",
        "Sugarcane" to "Recommended: 90 - 150 min",
        "Wheat" to "Recommended: 30 - 60 min",
        "Vegetables" to "Recommended: 20 - 45 min",
        "Cotton" to "Recommended: 40 - 80 min"
    )

    val crops = listOf(
        "Rice / Paddy",
        "Sugarcane",
        "Wheat",
        "Vegetables",
        "Cotton"
    )

    var expanded by remember { mutableStateOf(false) }

    var timerRunning by remember { mutableStateOf(false) }

    var currentTime by remember {
        mutableLongStateOf(duration.toInt().toLong() * 60L)
    }

    LaunchedEffect(duration) {

        if (!timerRunning) {

            currentTime = duration.toInt().toLong() * 60L
        }
    }

    LaunchedEffect(timerRunning) {

        while (timerRunning && currentTime > 0) {

            delay(1000)

            currentTime--
        }

        if (currentTime == 0L) {

            timerRunning = false
        }
    }

    val minutes = currentTime / 60
    val seconds = currentTime % 60

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF050816))
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "←",
                color = Color.White,
                fontSize = 35.sp,

                modifier = Modifier.clickable {
                    onBack()
                }
            )

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = "Smart Pump Timer",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    2.dp,
                    Color(0xFF39D353),
                    RoundedCornerShape(30.dp)
                ),

            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF111827)
            ),

            shape = RoundedCornerShape(30.dp)
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(30.dp),

                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "PUMP STATUS",
                    color = Color.Gray,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = String.format("%02d:%02d", minutes, seconds),

                    color = Color(0xFF39D353),

                    fontSize = 60.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text =
                        if (timerRunning)
                            "Water irrigation timer active"
                        else
                            "Timer stopped",

                    color = Color.Gray,
                    fontSize = 18.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),

            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF111827)
            ),

            shape = RoundedCornerShape(24.dp)
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Crop Selection",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(20.dp))

                Box {

                    Button(
                        onClick = {
                            expanded = true
                        },

                        modifier = Modifier.fillMaxWidth(),

                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF1B4332)
                        )
                    ) {

                        Text(
                            text = selectedCrop,
                            color = Color.White,
                            fontSize = 18.sp
                        )
                    }

                    DropdownMenu(
                        expanded = expanded,

                        onDismissRequest = {
                            expanded = false
                        }
                    ) {

                        crops.forEach { crop ->

                            DropdownMenuItem(
                                text = {
                                    Text(text = crop)
                                },

                                onClick = {

                                    selectedCrop = crop
                                    expanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = cropRecommendations[selectedCrop] ?: "",

                    color = Color.Gray,
                    fontSize = 18.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),

            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF111827)
            ),

            shape = RoundedCornerShape(24.dp)
        ) {

            Column(
                modifier = Modifier.padding(20.dp),

                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Set Duration",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "${duration.toInt()} Minutes",
                    color = Color(0xFF39D353),
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))

                Slider(
                    value = duration,

                    onValueChange = {

                        onDurationChange(it)
                    },

                    valueRange = 0f..300f
                )

                Spacer(modifier = Modifier.height(25.dp))

                Button(
                    onClick = {

                        timerRunning = !timerRunning
                    },

                    modifier = Modifier.fillMaxWidth(),

                    colors = ButtonDefaults.buttonColors(
                        containerColor =
                            if (timerRunning)
                                Color.Red
                            else
                                Color(0xFF39D353)
                    )
                ) {

                    Text(
                        text =
                            if (timerRunning)
                                "STOP TIMER"
                            else
                                "START TIMER",

                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(15.dp))

                Button(
                    onClick = {

                        timerRunning = false

                        currentTime =
                            duration.toInt().toLong() * 60L
                    },

                    modifier = Modifier.fillMaxWidth(),

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Gray
                    )
                ) {

                    Text(
                        text = "RESET TIMER",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}
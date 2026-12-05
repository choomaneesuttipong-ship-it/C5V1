package com.example.evcarlauncher.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val GlassBackground = Color(0xFF132629).copy(alpha = 0.65f)
val GlassBorder = Color(0xFF4DB6AC).copy(alpha = 0.35f)
val AccentTeal = Color(0xFF64FFDA)

@Composable
fun LauncherScreen() {
    Box(modifier = Modifier.fillMaxSize().background(Color(0xFF0A1416))) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Column(
                    modifier = Modifier.weight(0.32f).fillMaxHeight(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    MusicAndTripCard(modifier = Modifier.weight(0.28f))
                    WeatherCard(modifier = Modifier.weight(0.32f))
                    DrivingScoreCard(modifier = Modifier.weight(0.40f))
                }

                Box(
                    modifier = Modifier.weight(0.38f).fillMaxHeight(),
                    contentAlignment = Alignment.BottomCenter
                ) {
                    Text(
                        text = "[ พื้นที่แสดงรูปรถ EV ]",
                        color = Color.White.copy(alpha = 0.5f),
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                MapPanelCard(modifier = Modifier.weight(0.30f).fillMaxHeight())
            }

            Spacer(modifier = Modifier.height(12.dp))
            BottomDockBar()
        }
    }
}

@Composable
fun GlassCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(GlassBackground)
            .border(1.dp, GlassBorder, RoundedCornerShape(20.dp))
            .padding(14.dp),
        content = content
    )
}

@Composable
fun MusicAndTripCard(modifier: Modifier = Modifier) {
    var isPlaying by remember { mutableStateOf(false) }

    GlassCard(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("Loop (ฉันจึงวนกลับมา) - Whiz...", color = Color.White, fontSize = 14.sp, maxLines = 1)
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Icon(Icons.Default.SkipPrevious, contentDescription = "Prev", tint = AccentTeal)
                    Icon(
                        imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                        contentDescription = "Play",
                        tint = AccentTeal,
                        modifier = Modifier.clickable { isPlaying = !isPlaying }
                    )
                    Icon(Icons.Default.SkipNext, contentDescription = "Next", tint = AccentTeal)
                }
            }
            Column(horizontalAlignment = Alignment.End) {
                Text("Trip", color = Color.LightGray, fontSize = 11.sp)
                Text("0.00 km", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                Spacer(modifier = Modifier.height(4.dp))
                Text("Trip Time", color = Color.LightGray, fontSize = 11.sp)
                Text("0m", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            }
        }
    }
}

@Composable
fun WeatherCard(modifier: Modifier = Modifier) {
    GlassCard(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("Weather", color = Color.LightGray, fontSize = 12.sp)
                Text("27°C", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                Text("Partly Cloudy • Bangkok", color = Color.LightGray, fontSize = 12.sp)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text("AQI", color = Color.LightGray, fontSize = 11.sp)
                Text("44 Good", color = AccentTeal, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Humidity", color = Color.LightGray, fontSize = 11.sp)
                Text("29%", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }
        }
    }
}

@Composable
fun DrivingScoreCard(modifier: Modifier = Modifier) {
    GlassCard(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Driving Score", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            Text("Today   7d   30d", color = AccentTeal, fontSize = 12.sp)
        }
        Spacer(modifier = Modifier.height(10.dp))
        Text("• Safety\n• Smooth driving\n• Braking\n• Eco Efficiency", color = Color.LightGray, fontSize = 12.sp, lineHeight = 18.sp)
        Spacer(modifier = Modifier.weight(1f))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("0 km Distance", color = Color.White, fontSize = 11.sp)
            Text("0m Duration", color = Color.White, fontSize = 11.sp)
            Text("0 Events", color = Color.White, fontSize = 11.sp)
        }
    }
}

@Composable
fun MapPanelCard(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFF1A2A2E))
            .border(1.dp, GlassBorder, RoundedCornerShape(20.dp))
    ) {
        Text(
            text = "แผนที่นำทาง (Bangkok)",
            color = Color.White.copy(alpha = 0.7f),
            modifier = Modifier.align(Alignment.Center)
        )

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(Color.Black.copy(alpha = 0.6f))
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Icon(Icons.Default.Bluetooth, contentDescription = "BT", tint = Color.White)
                Icon(Icons.Default.Wifi, contentDescription = "WiFi", tint = Color.White)
                Icon(Icons.Default.SignalCellularAlt, contentDescription = "4G", tint = Color.White)
            }
            Text("18:27", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun BottomDockBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(GlassBackground)
            .border(1.dp, GlassBorder, RoundedCornerShape(18.dp))
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            DockAppIcon(Icons.Default.Apps, "Tools")
            DockAppIcon(Icons.Default.Public, "Brave")
            DockAppIcon(Icons.Default.Add, "Add")
        }

        Row(horizontalArrangement = Arrangement.spacedBy(28.dp)) {
            DockMenuTab(Icons.Default.Home, "Home", isSelected = true)
            DockMenuTab(Icons.Default.DirectionsCar, "Vehicle", isSelected = false)
            DockMenuTab(Icons.Default.Navigation, "Navigation", isSelected = false)
            DockMenuTab(Icons.Default.Settings, "Settings", isSelected = false)
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Icon(Icons.Default.AcUnit, contentDescription = "AC", tint = Color.White)
            Text("26°C", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Icon(Icons.Default.Home, contentDescription = "Home", tint = Color.White)
        }
    }
}

@Composable
fun DockAppIcon(icon: ImageVector, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable { }) {
        Icon(icon, contentDescription = label, tint = Color.White, modifier = Modifier.size(22.dp))
        Text(label, color = Color.LightGray, fontSize = 10.sp)
    }
}

@Composable
fun DockMenuTab(icon: ImageVector, title: String, isSelected: Boolean) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(if (isSelected) AccentTeal.copy(alpha = 0.2f) else Color.Transparent)
            .padding(horizontal = 12.dp, vertical = 8.dp)
            .clickable { }
    ) {
        Icon(icon, contentDescription = title, tint = if (isSelected) AccentTeal else Color.LightGray)
        Spacer(modifier = Modifier.width(8.dp))
        Text(title, color = if (isSelected) Color.White else Color.LightGray, fontSize = 14.sp)
    }
}

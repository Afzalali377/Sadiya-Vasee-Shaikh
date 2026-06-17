package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.IslamicGold

import androidx.navigation.NavController
import com.example.navigation.Routes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(rootNavController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tabligh Connect", fontWeight = FontWeight.Bold) },
                actions = {
                    IconButton(onClick = { /* TODO */ }) {
                        Icon(Icons.Filled.Notifications, contentDescription = "Notifications")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                    actionIconContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding)
        ) {
            item {
                HeroSection()
            }
            item {
                PrayerCard()
            }
            item {
                QuickActionsGrid(rootNavController)
            }
            item {
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "Upcoming Events",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
                // Placeholder event card
                Card(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column {
                        Image(
                            painter = painterResource(id = R.drawable.img_event_banner_1781722768538),
                            contentDescription = "Event Banner",
                            modifier = Modifier.fillMaxWidth().height(150.dp),
                            contentScale = ContentScale.Crop
                        )
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Weekly Taleem", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text("Grand Mosque • Friday, 7:00 PM", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun HeroSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .padding(16.dp)
            .clip(RoundedCornerShape(24.dp))
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_hero_mosque_1781722754642),
            contentDescription = "Mosque background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        // Dark overlay
        Box(
            modifier = Modifier.fillMaxSize().background(
                Brush.verticalGradient(
                    colors = listOf(Color.Black.copy(alpha = 0.2f), Color.Black.copy(alpha = 0.7f))
                )
            )
        )
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.Bottom
        ) {
            Text(
                text = "Assalamu Alaikum",
                style = MaterialTheme.typography.headlineSmall,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "14 Dhul Hijjah 1447",
                style = MaterialTheme.typography.bodyLarge,
                color = IslamicGold,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun PrayerCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = EmeraldGreen),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(24.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Next: Asr",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White.copy(alpha = 0.8f)
                )
                Text(
                    text = "4:30 PM",
                    style = MaterialTheme.typography.headlineLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Timer, contentDescription = null, tint = IslamicGold, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "-01:25:40",
                        style = MaterialTheme.typography.bodyMedium,
                        color = IslamicGold,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
            // Circular Progress Placeholder
            Box(contentAlignment = Alignment.Center) {
                CircularProgressIndicator(
                    progress = { 0.6f },
                    modifier = Modifier.size(80.dp),
                    color = IslamicGold,
                    trackColor = Color.White.copy(alpha = 0.2f),
                    strokeWidth = 6.dp
                )
                Icon(
                    Icons.Filled.Mosque,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(32.dp)
                )
            }
        }
    }
}

data class QuickAction(val title: String, val icon: ImageVector)

@Composable
fun QuickActionsGrid(rootNavController: NavController) {
    val actions = listOf(
        QuickAction("Report", Icons.Filled.Assignment),
        QuickAction("Attendance", Icons.Filled.QrCodeScanner),
        QuickAction("Gasht", Icons.Filled.Explore),
        QuickAction("Events", Icons.Filled.Event),
        QuickAction("Members", Icons.Filled.People),
        QuickAction("Prayer Times", Icons.Filled.WatchLater), // Replaced Qibla
        QuickAction("Analytics", Icons.Filled.BarChart),
        QuickAction("Donate", Icons.Filled.VolunteerActivism)
    )

    Column(modifier = Modifier.padding(top = 16.dp)) {
        Text(
            text = "Quick Actions",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )
        
        Column(modifier = Modifier.padding(horizontal = 8.dp)) {
            val rows = actions.chunked(4)
            rows.forEach { rowActions ->
                Row(modifier = Modifier.fillMaxWidth()) {
                    rowActions.forEach { action ->
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .weight(1f)
                                .padding(8.dp)
                                .clickable { 
                                    when (action.title) {
                                        "Prayer Times" -> rootNavController.navigate(Routes.PRAYER_TIMES)
                                        "Report" -> rootNavController.navigate(Routes.REPORT)
                                        "Attendance" -> rootNavController.navigate(Routes.ATTENDANCE)
                                        "Gasht" -> rootNavController.navigate(Routes.GASHT)
                                        "Events" -> {
                                            // Navigation to Events tab, this can also be handled within the Bottom Navigation setup 
                                            // or via an explicit deep link/tab select callback depending on architecture. For now, pop to main.
                                        }
                                        "Members" -> rootNavController.navigate(Routes.MEMBERS)
                                        "Analytics" -> rootNavController.navigate(Routes.ANALYTICS)
                                        "Donate" -> rootNavController.navigate(Routes.DONATE)
                                    }
                                }
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.surfaceVariant),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = action.icon,
                                    contentDescription = action.title,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = action.title,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    }
}


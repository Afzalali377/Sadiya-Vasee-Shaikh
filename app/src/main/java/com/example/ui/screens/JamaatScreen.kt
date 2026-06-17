package com.example.ui.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.IslamicGold

data class JamaatGroup(val title: String, val destination: String, val duration: String, val date: String, val status: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JamaatScreen() {
    val activeJamaats = listOf(
        JamaatGroup("3 Days Jamaat", "Local Mosque", "3 Days", "Oct 12 - Oct 15", "Active")
    )
    val upcomingJamaats = listOf(
        JamaatGroup("40 Days Jamaat", "Riyadh, SA", "40 Days", "Nov 1 - Dec 10", "Upcoming")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Jamaat Dashboard", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { /* TODO */ }, containerColor = EmeraldGreen) {
                Icon(Icons.Filled.Add, contentDescription = "New Jamaat", tint = MaterialTheme.colorScheme.onPrimary)
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text("Active Jamaats", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            }
            items(activeJamaats) { jamaat ->
                JamaatCard(jamaat)
            }
            item { Spacer(modifier = Modifier.height(8.dp)) }
            item {
                Text("Upcoming Jamaats", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            }
            items(upcomingJamaats) { jamaat ->
                JamaatCard(jamaat)
            }
        }
    }
}

@Composable
fun JamaatCard(jamaat: JamaatGroup) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded }
            .animateContentSize()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text(jamaat.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("${jamaat.destination} • ${jamaat.date}", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                }
                Icon(
                    imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
            }
            if (expanded) {
                Spacer(modifier = Modifier.height(16.dp))
                Divider()
                Spacer(modifier = Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton(onClick = { /* TODO */ }) {
                        Text("View Details")
                    }
                    Button(onClick = { /* TODO */ }, colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreen)) {
                        Text("Mark Attendance")
                    }
                }
            }
        }
    }
}

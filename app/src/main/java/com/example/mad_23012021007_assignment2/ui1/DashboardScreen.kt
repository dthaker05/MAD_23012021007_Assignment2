package com.example.mad_23012021007_assignment2.ui1

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class RecentTest(val title: String, val score: Int, val date: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    userName: String = "Student",
    onLogout: () -> Unit,
    onGoToLibrary: () -> Unit,
    recentTests: List<RecentTest> = remember {
        listOf(
            RecentTest("Physics: Chapter 1", 86, "2025-11-10"),
            RecentTest("Biology: Basics", 72, "2025-11-12"),
            RecentTest("World History: Quiz A", 94, "2025-11-14")
        )
    }
) {
    Scaffold(
        topBar = {
            SmallTopAppBar(
                title = { Text("Dashboard") },
                actions = {
                    TextButton(onClick = onLogout) { Text("Logout") }
                }
            )
        }
    ) { inner ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(inner)
                .padding(16.dp)
        ) {
            // Header card with greeting and quick stats
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primary,
                                MaterialTheme.colorScheme.secondary
                            )
                        ),
                        shape = MaterialTheme.shapes.medium
                    )
                    .padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.align(Alignment.CenterStart)
                ) {
                    Text(
                        text = "Hello, $userName",
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(text = "Keep going — you're doing great!", color = MaterialTheme.colorScheme.onPrimary)
                }

                Button(
                    onClick = onGoToLibrary,
                    modifier = Modifier.align(Alignment.BottomEnd)
                ) {
                    Text("Practice")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Progress row
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard(modifier = Modifier.weight(1f), label = "Total Tests", value = "24")
                StatCard(modifier = Modifier.weight(1f), label = "Avg Score", value = "84%")
                StatCard(modifier = Modifier.weight(1f), label = "Streak", value = "5d")
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Recent tests list
            Text("Recent Tests", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(bottom = 8.dp))

            Card(modifier = Modifier.fillMaxWidth()) {
                LazyColumn(modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                ) {
                    items(recentTests) { test ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(test.title, fontWeight = FontWeight.SemiBold)
                                Text(test.date, style = MaterialTheme.typography.bodySmall)
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text("${test.score}%", fontWeight = FontWeight.Bold)
                                Spacer(modifier = Modifier.height(6.dp))
                                LinearProgressIndicator(
                                    progress = (test.score.coerceIn(0, 100) / 100f),
                                    modifier = Modifier
                                        .width(120.dp)
                                        .height(6.dp)
                                )
                            }
                        }
                        Divider()
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Quick actions
            Text("Quick Actions", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(bottom = 8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ActionChip(text = "Start Test") { /* implement further */ }
                ActionChip(text = "View Progress") { /* implement further */ }
                ActionChip(text = "Settings") { /* implement further */ }
            }
        }
    }
}

@Composable
private fun StatCard(modifier: Modifier = Modifier, label: String, value: String) {
    Card(
        modifier = modifier
            .height(88.dp),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(label, style = MaterialTheme.typography.bodySmall)
            Spacer(modifier = Modifier.height(6.dp))
            Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun ActionChip(text: String, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .wrapContentWidth()
            .height(40.dp)
            .clickable { onClick() },
        tonalElevation = 4.dp,
        shape = MaterialTheme.shapes.small,
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 12.dp)) {
            Text(text, modifier = Modifier.padding(vertical = 8.dp))
        }
    }
}

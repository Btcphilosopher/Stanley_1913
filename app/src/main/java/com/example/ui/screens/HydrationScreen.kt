package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.HydrationLogEntity
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HydrationScreen(
    todayTotalMl: Int,
    hydrationLogs: List<HydrationLogEntity>,
    onLogHydration: (Int) -> Unit,
    onNavigateBack: () -> Unit
) {
    val dailyGoalMl = 2500
    val progress = (todayTotalMl.toFloat() / dailyGoalMl).coerceIn(0f, 1f)
    val animatedProgress by animateFloatAsState(targetValue = progress, label = "waterProgress")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(StanleyCream)
    ) {
        TopAppBar(
            title = { Text("HYDRATION MODE", fontSize = 16.sp, fontWeight = FontWeight.Black) },
            navigationIcon = {
                IconButton(onClick = onNavigateBack) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = StanleyCream)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Animated Water Level Meter
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = StanleyOffWhite),
                border = BorderStroke(1.dp, StanleyWarmBeige)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "DAILY HYDRATION GOAL",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 1.sp,
                        color = StanleyDeepGreen
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "${(todayTotalMl / 1000f).let { String.format("%.2f", it) }}L / 2.50L",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Black,
                        color = StanleyCharcoal
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Progress Bar
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(20.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(StanleyWarmBeige)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .fillMaxWidth(animatedProgress)
                                .background(StanleyBlueCorn, shape = RoundedCornerShape(10.dp))
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "${(progress * 100).toInt()}% of daily intake target reached",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = StanleyCharcoal
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "LOG DRINK INTAKE",
                fontSize = 13.sp,
                fontWeight = FontWeight.Black,
                color = StanleyCharcoal,
                modifier = Modifier.align(Alignment.Start)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Quick Log Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                listOf(250 to "250 ml", 500 to "500 ml (Quencher)", 750 to "750 ml", 1000 to "1.0 L").forEach { (ml, label) ->
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .clickable { onLogHydration(ml) },
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = StanleyWarmBeige)
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 14.dp, horizontal = 4.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(Icons.Filled.WaterDrop, contentDescription = null, tint = StanleyBlueCorn)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("+$ml ml", fontWeight = FontWeight.Black, fontSize = 13.sp, color = StanleyCharcoal)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "TODAY'S LOG HISTORY",
                fontSize = 13.sp,
                fontWeight = FontWeight.Black,
                color = StanleyCharcoal,
                modifier = Modifier.align(Alignment.Start)
            )

            Spacer(modifier = Modifier.height(10.dp))

            if (hydrationLogs.isEmpty()) {
                Text("No drinks logged yet today.", fontSize = 12.sp, color = StanleyCharcoal.copy(alpha = 0.6f))
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    items(hydrationLogs) { log ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(8.dp),
                            colors = CardDefaults.cardColors(containerColor = StanleyOffWhite)
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.LocalDrink, contentDescription = null, tint = StanleyBlueCorn, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Sipped from Stanley", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                }
                                Text("+${log.amountMl} ml", fontWeight = FontWeight.Black, color = StanleyDeepGreen)
                            }
                        }
                    }
                }
            }
        }
    }
}

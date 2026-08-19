package com.example.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

data class ComparisonRow(
    val feature: String,
    val quencherVal: String,
    val iceflowVal: String,
    val travelMugVal: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CompareScreen(
    onNavigateBack: () -> Unit
) {
    val rows = listOf(
        ComparisonRow("Capacity", "40 oz (1.18 L)", "30 oz (0.88 L)", "16 oz (0.47 L)"),
        ComparisonRow("Lid Type", "FlowState™ 3-Position", "Flip Straw Lid", "Trigger Push Button"),
        ComparisonRow("Sip Style", "Reusable Straw", "Flip Straw", "One-Handed Sip"),
        ComparisonRow("100% Leakproof", "No (Splash-resistant)", "Yes (When Closed)", "Yes (Spill-proof)"),
        ComparisonRow("Carry Handle", "Comfort-Grip Handle", "Folding Top Handle", "No Handle"),
        ComparisonRow("Cup Holder Fit", "Fits Standard Holders", "Fits Standard Holders", "Fits Standard Holders"),
        ComparisonRow("Cold Insulation", "48 Hours Cold (Ice)", "30 Hours Cold", "10 Hours Cold"),
        ComparisonRow("Hot Insulation", "7 Hours Hot", "N/A (Cold Drinks)", "7 Hours Hot"),
        ComparisonRow("Best For", "All-Day Hydration & Desk", "Gym & Workouts", "Daily Coffee Commute")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(StanleyCream)
    ) {
        TopAppBar(
            title = { Text("COMPARE STANLEY MODELS", fontSize = 16.sp, fontWeight = FontWeight.Black) },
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
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // Header Titles
            Row(modifier = Modifier.fillMaxWidth()) {
                Box(modifier = Modifier.weight(1f)) {
                    Text("FEATURE", fontSize = 11.sp, fontWeight = FontWeight.Black, color = StanleyDeepGreen)
                }
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    Text("QUENCHER", fontSize = 11.sp, fontWeight = FontWeight.Black, color = StanleyCharcoal)
                }
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    Text("ICEFLOW", fontSize = 11.sp, fontWeight = FontWeight.Black, color = StanleyCharcoal)
                }
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    Text("TRAVEL MUG", fontSize = 11.sp, fontWeight = FontWeight.Black, color = StanleyCharcoal)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            rows.forEachIndexed { idx, row ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (idx % 2 == 0) StanleyOffWhite else StanleyWarmBeige.copy(alpha = 0.5f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = row.feature,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = StanleyCharcoal,
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = row.quencherVal,
                            fontSize = 11.sp,
                            color = StanleyCharcoal,
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = row.iceflowVal,
                            fontSize = 11.sp,
                            color = StanleyCharcoal,
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = row.travelMugVal,
                            fontSize = 11.sp,
                            color = StanleyCharcoal,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

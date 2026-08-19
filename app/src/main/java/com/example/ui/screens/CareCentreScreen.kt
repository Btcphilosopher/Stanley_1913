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
import com.example.model.CareGuideStep
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CareCentreScreen(
    careSteps: List<CareGuideStep>,
    onNavigateBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(StanleyCream)
    ) {
        TopAppBar(
            title = { Text("STANLEY CARE CENTRE", fontSize = 16.sp, fontWeight = FontWeight.Black) },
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
                .padding(20.dp)
        ) {
            Surface(
                color = StanleyDeepGreen,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("KEEP YOUR STANLEY LIKE NEW", fontSize = 18.sp, fontWeight = FontWeight.Black, color = StanleyCream)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("Follow our recommended cleaning routines to ensure maximum insulation performance & fresh taste.", fontSize = 12.sp, color = StanleyWarmBeige)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text("STEP-BY-STEP CLEANING GUIDE", fontWeight = FontWeight.Black, fontSize = 14.sp)

            Spacer(modifier = Modifier.height(12.dp))

            careSteps.forEach { step ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = StanleyOffWhite),
                    border = BorderStroke(1.dp, StanleyWarmBeige)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(step.title, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = StanleyCharcoal)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(step.description, fontSize = 13.sp, color = StanleyCharcoal.copy(alpha = 0.8f))
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = StanleyWarmBeige)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("REPLACEMENT PARTS NEEDED?", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("Lost a straw or rubber lid gasket? Order official Stanley replacement parts directly.", fontSize = 12.sp)
                    Spacer(modifier = Modifier.height(10.dp))
                    Button(
                        onClick = { },
                        colors = ButtonDefaults.buttonColors(containerColor = StanleyCharcoal)
                    ) {
                        Text("Order Replacement Parts")
                    }
                }
            }
        }
    }
}

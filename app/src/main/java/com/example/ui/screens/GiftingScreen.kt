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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GiftingScreen(
    onNavigateBack: () -> Unit
) {
    var recipientName by remember { mutableStateOf("Sarah") }
    var giftMessage by remember { mutableStateOf("Happy Birthday! Enjoy your custom Rose Quartz Quencher for all your workout sessions!") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(StanleyCream)
    ) {
        TopAppBar(
            title = { Text("GIFT A STANLEY", fontSize = 16.sp, fontWeight = FontWeight.Black) },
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
                color = StanleyHotPink,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("THE ULTIMATE LIFESTYLE GIFT", fontSize = 18.sp, fontWeight = FontWeight.Black, color = Color.White)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("Laser-engrave their name, choose premium gift packaging, and write a personalised gift note.", fontSize = 12.sp, color = StanleyCream)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text("GIFT DETAILS", fontWeight = FontWeight.Black, fontSize = 14.sp)

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = recipientName,
                onValueChange = { recipientName = it },
                label = { Text("Recipient Name") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = giftMessage,
                onValueChange = { giftMessage = it },
                label = { Text("Personalised Gift Message Note") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = onNavigateBack,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = StanleyCharcoal, contentColor = StanleyCream),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text("ADD GIFT BOX PACKAGING (£5.00) & PROCEED", fontWeight = FontWeight.Bold)
            }
        }
    }
}

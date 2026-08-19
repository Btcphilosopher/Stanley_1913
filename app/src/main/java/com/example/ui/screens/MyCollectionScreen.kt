package com.example.ui.screens

import androidx.compose.animation.*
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
import com.example.data.RegisteredStanleyEntity
import com.example.ui.theme.*
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyCollectionScreen(
    registeredStanleys: List<RegisteredStanleyEntity>,
    onRegisterNew: (String, String, String, String, String) -> Unit,
    onNavigateToCare: () -> Unit,
    onNavigateBack: () -> Unit
) {
    var showRegisterDialog by remember { mutableStateOf(false) }
    var showScannerDialog by remember { mutableStateOf(false) }

    var nicknameInput by remember { mutableStateOf("My Daily Quencher") }
    var productInput by remember { mutableStateOf("Quencher H2.0 FlowState 40oz") }
    var sizeInput by remember { mutableStateOf("40 oz") }
    var colorInput by remember { mutableStateOf("Rose Quartz") }
    var customTextInput by remember { mutableStateOf("TOM") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(StanleyCream)
    ) {
        TopAppBar(
            title = { Text("MY STANLEY COLLECTION", fontSize = 16.sp, fontWeight = FontWeight.Black) },
            navigationIcon = {
                IconButton(onClick = onNavigateBack) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                }
            },
            actions = {
                IconButton(onClick = { showScannerDialog = true }) {
                    Icon(Icons.Outlined.QrCodeScanner, contentDescription = "Scan Stanley")
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = StanleyCream)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Stats Banner
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = StanleyCharcoal)
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "LIFETIME WARRANTY ACTIVE",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 1.sp,
                            color = StanleyRoseQuartz
                        )
                        Text(
                            text = "${registeredStanleys.size} Registered Stanleys",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Black,
                            color = StanleyCream
                        )
                        Text(
                            text = "Built for life, guaranteed for life.",
                            fontSize = 12.sp,
                            color = StanleyWarmBeige
                        )
                    }

                    Button(
                        onClick = { showRegisterDialog = true },
                        colors = ButtonDefaults.buttonColors(containerColor = StanleyRoseQuartz, contentColor = StanleyCharcoal),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("REGISTER", fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("YOUR REGISTERED DRINKWARE", fontWeight = FontWeight.Black, fontSize = 14.sp)
                TextButton(onClick = onNavigateToCare) {
                    Text("Care & Parts", fontWeight = FontWeight.Bold, color = StanleyDeepGreen)
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            if (registeredStanleys.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Outlined.LocalDrink,
                            contentDescription = null,
                            modifier = Modifier.size(64.dp),
                            tint = StanleyCharcoal.copy(alpha = 0.4f)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text("No Stanleys registered yet.", fontWeight = FontWeight.Bold)
                        Text("Tap 'Register' or use the Stanley Scanner to register your product warranty.", fontSize = 12.sp, color = StanleyCharcoal.copy(alpha = 0.7f))
                    }
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    items(registeredStanleys) { entity ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = StanleyOffWhite),
                            border = BorderStroke(1.dp, StanleyWarmBeige)
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                val parsedColor = remember(entity.colorHex) {
                                    Color(android.graphics.Color.parseColor(entity.colorHex.ifEmpty { "#E8B2B5" }))
                                }

                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(CircleShape)
                                        .background(parsedColor)
                                        .border(1.dp, StanleyCharcoal, CircleShape)
                                )

                                Spacer(modifier = Modifier.width(16.dp))

                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = entity.nickname,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp,
                                        color = StanleyCharcoal
                                    )
                                    Text(
                                        text = "${entity.productName} · ${entity.colorName}",
                                        fontSize = 12.sp,
                                        color = StanleyCharcoal.copy(alpha = 0.8f)
                                    )
                                    Text(
                                        text = "S/N: ${entity.serialNumber}",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = StanleyDeepGreen
                                    )
                                }

                                Icon(Icons.Filled.Verified, contentDescription = "Verified", tint = StanleyDeepGreen)
                            }
                        }
                    }
                }
            }
        }
    }

    // Register Dialog
    if (showRegisterDialog) {
        AlertDialog(
            onDismissRequest = { showRegisterDialog = false },
            title = { Text("Register Stanley Warranty", fontWeight = FontWeight.Bold) },
            text = {
                Column {
                    OutlinedTextField(
                        value = nicknameInput,
                        onValueChange = { nicknameInput = it },
                        label = { Text("Cup Nickname") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = customTextInput,
                        onValueChange = { customTextInput = it },
                        label = { Text("Engraving (Optional)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onRegisterNew(productInput, sizeInput, colorInput, "#E8B2B5", customTextInput)
                        showRegisterDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = StanleyCharcoal)
                ) {
                    Text("Register Product")
                }
            },
            dismissButton = {
                TextButton(onClick = { showRegisterDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    // Stanley Scanner Simulator Dialog
    if (showScannerDialog) {
        var isScanning by remember { mutableStateOf(true) }
        LaunchedEffect(Unit) {
            delay(2000)
            isScanning = false
        }

        AlertDialog(
            onDismissRequest = { showScannerDialog = false },
            title = { Text("Stanley Scanner", fontWeight = FontWeight.Bold) },
            text = {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .size(200.dp)
                            .background(StanleyCharcoal, shape = RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        if (isScanning) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                CircularProgressIndicator(color = StanleyRoseQuartz)
                                Spacer(modifier = Modifier.height(12.dp))
                                Text("Scanning Stanley Base...", color = StanleyCream, fontSize = 12.sp)
                            }
                        } else {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = StanleyRoseQuartz, modifier = Modifier.size(48.dp))
                                Spacer(modifier = Modifier.height(8.dp))
                                Text("GENUINE STANLEY", color = StanleyCream, fontWeight = FontWeight.Bold)
                                Text("S/N: STN1913-882910", color = StanleySteel, fontSize = 10.sp)
                            }
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (!isScanning) {
                            onRegisterNew("Quencher H2.0 40oz", "40 oz", "Rose Quartz", "#E8B2B5", "VERIFIED")
                        }
                        showScannerDialog = false
                    },
                    enabled = !isScanning,
                    colors = ButtonDefaults.buttonColors(containerColor = StanleyCharcoal)
                ) {
                    Text("Register Warranty")
                }
            }
        )
    }
}

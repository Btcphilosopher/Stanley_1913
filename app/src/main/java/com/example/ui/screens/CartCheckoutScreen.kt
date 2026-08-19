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
import com.example.data.CartItemEntity
import com.example.ui.theme.*
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartCheckoutScreen(
    cartItems: List<CartItemEntity>,
    onRemoveItem: (Long) -> Unit,
    onClearCart: () -> Unit,
    onNavigateBack: () -> Unit
) {
    var isCheckingOut by remember { mutableStateOf(false) }
    var orderPlaced by remember { mutableStateOf(false) }

    val subtotal = remember(cartItems) {
        cartItems.sumOf { it.price * it.quantity }
    }
    val shipping = if (subtotal > 50.0 || cartItems.isEmpty()) 0.0 else 4.99
    val grandTotal = subtotal + shipping

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(StanleyCream)
    ) {
        TopAppBar(
            title = { Text("SHOPPING BAG (${cartItems.size})", fontSize = 16.sp, fontWeight = FontWeight.Black) },
            navigationIcon = {
                IconButton(onClick = onNavigateBack) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = StanleyCream)
        )

        if (!orderPlaced) {
            if (cartItems.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Outlined.ShoppingBag, contentDescription = null, modifier = Modifier.size(64.dp), tint = StanleyCharcoal.copy(alpha = 0.3f))
                        Spacer(modifier = Modifier.height(12.dp))
                        Text("Your shopping bag is empty.", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text("Explore our custom 3D studio to create your Stanley.", fontSize = 12.sp, color = StanleyCharcoal.copy(alpha = 0.7f))
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(cartItems) { item ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = StanleyOffWhite),
                            border = BorderStroke(1.dp, StanleyWarmBeige)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        val parsedColor = remember(item.colorHex) {
                                            Color(android.graphics.Color.parseColor(item.colorHex.ifEmpty { "#E8B2B5" }))
                                        }
                                        Box(
                                            modifier = Modifier
                                                .size(36.dp)
                                                .clip(CircleShape)
                                                .background(parsedColor)
                                                .border(1.dp, StanleyCharcoal, CircleShape)
                                        )

                                        Spacer(modifier = Modifier.width(12.dp))

                                        Column {
                                            Text(item.productName, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                            Text("${item.size} · ${item.colorName}", fontSize = 12.sp, color = StanleyCharcoal.copy(alpha = 0.7f))
                                        }
                                    }

                                    IconButton(onClick = { onRemoveItem(item.id) }, modifier = Modifier.size(24.dp)) {
                                        Icon(Icons.Filled.Close, contentDescription = "Remove", tint = StanleyCharcoal)
                                    }
                                }

                                if (item.engravingText.isNotEmpty()) {
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Surface(
                                        color = StanleyWarmBeige,
                                        shape = RoundedCornerShape(6.dp)
                                    ) {
                                        Text(
                                            text = "LASER ENGRAVED: \"${item.engravingText}\"",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = StanleyCharcoal,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("Qty: ${item.quantity}", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                    Text("£${String.format("%.2f", item.price * item.quantity)}", fontWeight = FontWeight.Black, fontSize = 15.sp)
                                }
                            }
                        }
                    }
                }

                // Summary Panel
                Surface(color = StanleyWarmBeige, shadowElevation = 8.dp) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Subtotal")
                            Text("£${String.format("%.2f", subtotal)}")
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Laser Customisation")
                            Text("INCLUDED")
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Shipping")
                            Text(if (shipping == 0.0) "FREE" else "£${String.format("%.2f", shipping)}")
                        }
                        Divider(modifier = Modifier.padding(vertical = 10.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("TOTAL", fontWeight = FontWeight.Black, fontSize = 16.sp)
                            Text("£${String.format("%.2f", grandTotal)}", fontWeight = FontWeight.Black, fontSize = 18.sp)
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Button(
                            onClick = {
                                orderPlaced = true
                                onClearCart()
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = StanleyCharcoal, contentColor = StanleyCream),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("1-CLICK CHECKOUT WITH APPLE PAY / GOOGLE PAY", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        } else {
            // ORDER TRACKING TIMELINE
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(color = StanleyRoseQuartz, shape = CircleShape) {
                    Icon(Icons.Filled.Check, contentDescription = null, tint = StanleyCharcoal, modifier = Modifier.size(48.dp).padding(8.dp))
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text("ORDER #STN-2026-9812 CONFIRMED!", fontSize = 18.sp, fontWeight = FontWeight.Black, color = StanleyCharcoal)
                Text("Your custom Stanley is now being prepared.", fontSize = 12.sp, color = StanleyDeepGreen)

                Spacer(modifier = Modifier.height(28.dp))

                // Timeline
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    TimelineItem("1. Order Placed", "Customisation specs submitted", isComplete = true)
                    TimelineItem("2. 3D Laser Engraving", "Engraving on powder coating in progress", isComplete = true)
                    TimelineItem("3. Quality Control", "Insulation & leakproof seal verification", isComplete = false)
                    TimelineItem("4. Out for Delivery", "Expected arrival in 2 business days", isComplete = false)
                }

                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = onNavigateBack,
                    colors = ButtonDefaults.buttonColors(containerColor = StanleyCharcoal)
                ) {
                    Text("Return to Shop")
                }
            }
        }
    }
}

@Composable
fun TimelineItem(title: String, desc: String, isComplete: Boolean) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = if (isComplete) Icons.Filled.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
            contentDescription = null,
            tint = if (isComplete) StanleyDeepGreen else StanleySteel,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(desc, fontSize = 12.sp, color = StanleyCharcoal.copy(alpha = 0.7f))
        }
    }
}

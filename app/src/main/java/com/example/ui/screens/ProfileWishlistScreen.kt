package com.example.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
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
import com.example.data.SavedDesignEntity
import com.example.data.WishlistItemEntity
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileWishlistScreen(
    savedDesigns: List<SavedDesignEntity>,
    wishlistItems: List<WishlistItemEntity>,
    onNavigateToCollection: () -> Unit,
    onNavigateToHydration: () -> Unit,
    onNavigateToCare: () -> Unit,
    onNavigateToGifting: () -> Unit
) {
    var activeTab by remember { mutableIntStateOf(0) } // 0: Profile & Designs, 1: Saved Wishlist

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(StanleyCream)
    ) {
        // PROFILE HEADER
        Surface(color = StanleyCharcoal, modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .background(StanleyRoseQuartz, shape = CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text("T", fontSize = 24.sp, fontWeight = FontWeight.Black, color = StanleyCharcoal)
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    Text("TOM LOVEITT", fontSize = 18.sp, fontWeight = FontWeight.Black, color = StanleyCream)
                    Text("STANLEY CLUB VIP MEMBER · 4,280 POINTS", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = StanleyRoseQuartz)
                }
            }
        }

        // TABS
        TabRow(selectedTabIndex = activeTab, containerColor = StanleyWarmBeige, contentColor = StanleyCharcoal) {
            Tab(selected = activeTab == 0, onClick = { activeTab = 0 }) {
                Text("MY DESIGNS & ACCOUNT", fontWeight = FontWeight.Bold, modifier = Modifier.padding(12.dp))
            }
            Tab(selected = activeTab == 1, onClick = { activeTab = 1 }) {
                Text("SAVED WISHLIST (${wishlistItems.size})", fontWeight = FontWeight.Bold, modifier = Modifier.padding(12.dp))
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            if (activeTab == 0) {
                // Quick Navigation Cards
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Card(
                        modifier = Modifier.weight(1f).clickable { onNavigateToCollection() },
                        colors = CardDefaults.cardColors(containerColor = StanleyOffWhite)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Icon(Icons.Filled.Verified, contentDescription = null, tint = StanleyDeepGreen)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text("Registered Cups", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            Text("Warranty status", fontSize = 11.sp, color = StanleyCharcoal.copy(alpha = 0.6f))
                        }
                    }

                    Card(
                        modifier = Modifier.weight(1f).clickable { onNavigateToHydration() },
                        colors = CardDefaults.cardColors(containerColor = StanleyOffWhite)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Icon(Icons.Filled.WaterDrop, contentDescription = null, tint = StanleyBlueCorn)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text("Hydration Mode", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            Text("Log daily sip target", fontSize = 11.sp, color = StanleyCharcoal.copy(alpha = 0.6f))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Card(
                        modifier = Modifier.weight(1f).clickable { onNavigateToCare() },
                        colors = CardDefaults.cardColors(containerColor = StanleyOffWhite)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Icon(Icons.Filled.CleaningServices, contentDescription = null, tint = StanleyCharcoal)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text("Care Centre", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            Text("Cleaning & parts", fontSize = 11.sp, color = StanleyCharcoal.copy(alpha = 0.6f))
                        }
                    }

                    Card(
                        modifier = Modifier.weight(1f).clickable { onNavigateToGifting() },
                        colors = CardDefaults.cardColors(containerColor = StanleyOffWhite)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Icon(Icons.Filled.CardGiftcard, contentDescription = null, tint = StanleyHotPink)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text("Gifting Studio", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            Text("Send a Stanley", fontSize = 11.sp, color = StanleyCharcoal.copy(alpha = 0.6f))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text("YOUR SAVED 3D CUSTOM DESIGNS", fontWeight = FontWeight.Black, fontSize = 14.sp)

                Spacer(modifier = Modifier.height(10.dp))

                if (savedDesigns.isEmpty()) {
                    Text("No saved custom 3D designs yet.", fontSize = 12.sp, color = StanleyCharcoal.copy(alpha = 0.6f))
                } else {
                    savedDesigns.forEach { design ->
                        Card(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = StanleyOffWhite),
                            border = BorderStroke(1.dp, StanleyWarmBeige)
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                val parsed = remember(design.colorHex) {
                                    Color(android.graphics.Color.parseColor(design.colorHex.ifEmpty { "#E8B2B5" }))
                                }
                                Box(
                                    modifier = Modifier.size(36.dp).clip(CircleShape).background(parsed).border(1.dp, StanleyCharcoal, CircleShape)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(design.designTitle, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                    Text("${design.productName} · Text: \"${design.text}\"", fontSize = 12.sp, color = StanleyCharcoal.copy(alpha = 0.7f))
                                }
                            }
                        }
                    }
                }
            } else {
                // WISHLIST TAB
                if (wishlistItems.isEmpty()) {
                    Text("Your saved wishlist is empty.", fontSize = 12.sp, color = StanleyCharcoal.copy(alpha = 0.6f))
                } else {
                    wishlistItems.forEach { item ->
                        Card(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = StanleyOffWhite)
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text(item.productName, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                    Text("£${String.format("%.2f", item.price)}", fontWeight = FontWeight.Black, color = StanleyDeepGreen)
                                }
                                Icon(Icons.Filled.Favorite, contentDescription = null, tint = StanleyHotPink)
                            }
                        }
                    }
                }
            }
        }
    }
}

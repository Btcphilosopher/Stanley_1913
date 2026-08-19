package com.example.ui.screens

import androidx.compose.animation.*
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
import com.example.model.CustomizationState
import com.example.model.StanleyColor
import com.example.model.StanleyProduct
import com.example.ui.components.Stanley3DTumblerCanvas
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(
    product: StanleyProduct,
    onNavigateToCreate: (StanleyProduct) -> Unit,
    onAddToCart: (CustomizationState) -> Unit,
    onNavigateBack: () -> Unit
) {
    var selectedColor by remember { mutableStateOf(product.defaultColor) }
    var selectedSize by remember { mutableStateOf(product.sizesAvailable.first()) }
    var activeTab by remember { mutableIntStateOf(0) }

    val defaultCustomization = remember(product, selectedColor, selectedSize) {
        CustomizationState(
            selectedProduct = product,
            selectedSize = selectedSize,
            selectedColor = selectedColor
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(StanleyCream)
    ) {
        TopAppBar(
            title = { Text(product.name, fontSize = 16.sp, fontWeight = FontWeight.Bold, maxLines = 1) },
            navigationIcon = {
                IconButton(onClick = onNavigateBack) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = StanleyCream)
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp)
                    .background(StanleyOffWhite),
                contentAlignment = Alignment.Center
            ) {
                Stanley3DTumblerCanvas(
                    customization = defaultCustomization,
                    modifier = Modifier.fillMaxSize().padding(12.dp)
                )

                Button(
                    onClick = { onNavigateToCreate(product) },
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = StanleyRoseQuartz, contentColor = StanleyCharcoal),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Icon(Icons.Filled.RotateRight, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("3D CUSTOMISER STUDIO", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }

            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = product.name,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Black,
                            color = StanleyCharcoal
                        )
                        Text(
                            text = product.subtitle,
                            fontSize = 13.sp,
                            color = StanleyCharcoal.copy(alpha = 0.7f)
                        )
                    }

                    Text(
                        text = "£${String.format("%.2f", product.price)}",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Black,
                        color = StanleyCharcoal
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    repeat(5) {
                        Icon(
                            imageVector = Icons.Filled.Star,
                            contentDescription = null,
                            tint = StanleyGold,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "${product.rating} · ${product.reviewCount} Reviews",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = StanleyCharcoal
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Surface(
                    color = StanleyWarmBeige,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "WHY YOU'LL LOVE IT",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 1.sp,
                            color = StanleyCharcoal
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        product.claims.forEach { claim ->
                            Row(
                                modifier = Modifier.padding(vertical = 3.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = null,
                                    tint = StanleyDeepGreen,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = claim,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = StanleyCharcoal
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                ScrollableTabRow(
                    selectedTabIndex = activeTab,
                    containerColor = StanleyCream,
                    contentColor = StanleyCharcoal,
                    edgePadding = 0.dp
                ) {
                    val tabs = listOf("Overview", "Features", "Colours", "Reviews", "Care")
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = activeTab == index,
                            onClick = { activeTab = index },
                            text = { Text(title, fontWeight = if (activeTab == index) FontWeight.Bold else FontWeight.Medium) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                when (activeTab) {
                    0 -> Text(text = product.description, fontSize = 14.sp, lineHeight = 20.sp, color = StanleyCharcoal)
                    1 -> Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        product.features.forEach { feature ->
                            Row(verticalAlignment = Alignment.Top) {
                                Text("• ", fontWeight = FontWeight.Bold)
                                Text(feature, fontSize = 13.sp, color = StanleyCharcoal)
                            }
                        }
                    }
                    2 -> Column {
                        Text("Available Colors for this Product:", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            product.colors.forEach { col ->
                                val isSelected = col.name == selectedColor.name
                                val parsed = remember(col.hexCode) {
                                    Color(android.graphics.Color.parseColor(col.hexCode))
                                }
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(CircleShape)
                                        .background(parsed)
                                        .border(if (isSelected) 3.dp else 1.dp, StanleyCharcoal, CircleShape)
                                        .clickable { selectedColor = col }
                                )
                            }
                        }
                    }
                    3 -> Text("4.9 Stars from 4,820 verified owners. Rated #1 drinkware tumbler of 2026.", fontSize = 13.sp)
                    4 -> Text("Dishwasher safe. Top rack recommended for lid and straw components.", fontSize = 13.sp)
                }
            }
        }

        Surface(color = StanleyCream, shadowElevation = 12.dp) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = { onNavigateToCreate(product) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.5.dp, StanleyCharcoal)
                ) {
                    Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = StanleyCharcoal)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("PERSONALISE", fontWeight = FontWeight.Bold, color = StanleyCharcoal)
                }

                Button(
                    onClick = { onAddToCart(defaultCustomization) },
                    modifier = Modifier.weight(1.2f),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = StanleyCharcoal, contentColor = StanleyCream)
                ) {
                    Icon(Icons.Filled.ShoppingBag, contentDescription = null)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("ADD TO BAG", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ProductCategory
import com.example.model.StanleyColor
import com.example.model.StanleyProduct
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShopCatalogScreen(
    products: List<StanleyProduct>,
    colors: List<StanleyColor>,
    initialColorFilter: StanleyColor?,
    onNavigateToProductDetail: (StanleyProduct) -> Unit,
    onNavigateToCreate: (StanleyProduct?) -> Unit,
    onNavigateToCompare: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(ProductCategory.ALL) }
    var selectedColorFilter by remember { mutableStateOf(initialColorFilter) }
    var onlyCustomisable by remember { mutableStateOf(false) }
    var selectedVibePreset by remember { mutableStateOf<String?>(null) } // Minimal, Sporty, Outdoor, Pastel, Bold

    val filteredProducts = remember(searchQuery, selectedCategory, selectedColorFilter, onlyCustomisable, selectedVibePreset) {
        products.filter { p ->
            val matchesSearch = p.name.contains(searchQuery, ignoreCase = true) || p.description.contains(searchQuery, ignoreCase = true)
            val matchesCategory = (selectedCategory == ProductCategory.ALL || p.category == selectedCategory)
            val matchesColor = selectedColorFilter == null || p.colors.any { it.name == selectedColorFilter?.name }
            val matchesCustom = !onlyCustomisable || p.isCustomisable
            val matchesVibe = selectedVibePreset == null || when (selectedVibePreset) {
                "Minimal" -> p.colors.any { it.name == "Cream" || it.name == "Chalk" || it.name == "Matte Black" }
                "Pastel" -> p.colors.any { it.name == "Rose Quartz" || it.name == "Seafoam" || it.name == "Glacial Blue" }
                "Outdoor" -> p.category == ProductCategory.COOLERS || p.category == ProductCategory.FOOD_CONTAINERS || p.colors.any { it.name == "Hammertone Green" }
                else -> true
            }
            matchesSearch && matchesCategory && matchesColor && matchesCustom && matchesVibe
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(StanleyCream)
    ) {
        // --- SEARCH & TOP ACTION BAR ---
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(StanleyOffWhite)
                .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Search Quencher, Travel Mug, Coolers...") },
                leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(Icons.Filled.Close, contentDescription = "Clear")
                        }
                    }
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Compare Products Trigger Button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${filteredProducts.size} Products Available",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = StanleyCharcoal
                )

                TextButton(onClick = onNavigateToCompare) {
                    Icon(Icons.Outlined.Compare, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("COMPARE PRODUCTS", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
            }
        }

        // --- CATEGORY TABS ---
        ScrollableTabRow(
            selectedTabIndex = ProductCategory.entries.indexOf(selectedCategory),
            containerColor = StanleyWarmBeige,
            contentColor = StanleyCharcoal,
            edgePadding = 16.dp
        ) {
            ProductCategory.entries.forEach { cat ->
                Tab(
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = cat },
                    text = {
                        Text(
                            text = cat.displayName,
                            fontWeight = if (selectedCategory == cat) FontWeight.Black else FontWeight.Medium,
                            fontSize = 12.sp
                        )
                    }
                )
            }
        }

        // --- OUTFIT YOUR STANLEY VIBES PRESETS ---
        Column(modifier = Modifier.padding(vertical = 8.dp)) {
            Text(
                text = "  WHAT'S YOUR VIBE?",
                fontSize = 11.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 1.sp,
                color = StanleyCharcoal,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val vibes = listOf("Minimal", "Pastel", "Outdoor", "Bold")
                items(vibes) { vibe ->
                    val isSelected = selectedVibePreset == vibe
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            selectedVibePreset = if (isSelected) null else vibe
                        },
                        label = { Text(vibe) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = StanleyCharcoal,
                            selectedLabelColor = StanleyCream
                        )
                    )
                }
            }
        }

        // --- PRODUCT GRID ---
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(filteredProducts) { product ->
                ShopCatalogItemCard(
                    product = product,
                    onClick = { onNavigateToProductDetail(product) },
                    onCustomiseClick = { onNavigateToCreate(product) }
                )
            }
        }
    }
}

@Composable
fun ShopCatalogItemCard(
    product: StanleyProduct,
    onClick: () -> Unit,
    onCustomiseClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = StanleyOffWhite),
        border = BorderStroke(1.dp, StanleyWarmBeige)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .background(StanleyWarmBeige)
            ) {
                if (product.imageRes != null) {
                    Image(
                        painter = painterResource(id = product.imageRes),
                        contentDescription = product.name,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Filled.LocalDrink,
                            contentDescription = null,
                            tint = StanleyCharcoal.copy(alpha = 0.3f),
                            modifier = Modifier.size(48.dp)
                        )
                    }
                }

                if (product.isNewDrop) {
                    Surface(
                        color = StanleyHotPink,
                        shape = RoundedCornerShape(bottomEnd = 8.dp),
                        modifier = Modifier.align(Alignment.TopStart)
                    ) {
                        Text(
                            text = "NEW",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
            }

            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = product.name,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = StanleyCharcoal,
                    maxLines = 1
                )

                Text(
                    text = product.capacity,
                    fontSize = 11.sp,
                    color = StanleyCharcoal.copy(alpha = 0.6f)
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = null,
                        tint = StanleyGold,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = "${product.rating} (${product.reviewCount})",
                        fontSize = 10.sp,
                        color = StanleyCharcoal
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "£${String.format("%.2f", product.price)}",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Black,
                        color = StanleyCharcoal
                    )

                    Button(
                        onClick = onCustomiseClick,
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                        shape = RoundedCornerShape(6.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = StanleyCharcoal)
                    ) {
                        Text("3D STUDIO", fontSize = 9.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.StanleyColor
import com.example.model.StanleyProduct
import com.example.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun HomeScreen(
    products: List<StanleyProduct>,
    colors: List<StanleyColor>,
    onNavigateToShop: (StanleyColor?) -> Unit,
    onNavigateToCreate: (StanleyProduct?) -> Unit,
    onNavigateToProductDetail: (StanleyProduct) -> Unit,
    onNavigateToQuiz: () -> Unit,
    onNavigateToAiDesigner: () -> Unit,
    onNavigateToGifting: () -> Unit,
    onNavigateToOutdoor: () -> Unit,
    onNavigateToCoffee: () -> Unit
) {
    var selectedColorFilter by remember { mutableStateOf<StanleyColor?>(null) }

    // Countdown state for "NEW DROP"
    var countdownHours by remember { mutableIntStateOf(4) }
    var countdownMinutes by remember { mutableIntStateOf(18) }
    var countdownSeconds by remember { mutableIntStateOf(42) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(1000)
            if (countdownSeconds > 0) {
                countdownSeconds--
            } else {
                countdownSeconds = 59
                if (countdownMinutes > 0) {
                    countdownMinutes--
                } else {
                    countdownMinutes = 59
                    if (countdownHours > 0) countdownHours--
                }
            }
        }
    }

    val filteredProducts = remember(selectedColorFilter) {
        if (selectedColorFilter == null) products
        else products.filter { p -> p.colors.any { it.name == selectedColorFilter?.name } }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(StanleyCream)
            .verticalScroll(rememberScrollState())
            .padding(bottom = 24.dp)
    ) {
        // --- 1. HERO BANNER (Bold Typography Aesthetic) ---
        Box(
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .fillMaxWidth()
                .height(400.dp)
                .clip(RoundedCornerShape(32.dp))
                .background(StanleyCharcoal)
        ) {
            val heroProduct = products.firstOrNull()
            if (heroProduct?.imageRes != null) {
                Image(
                    painter = painterResource(id = heroProduct.imageRes),
                    contentDescription = "The Quencher H2.0",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(StanleyCharcoal, StanleyDeepGreen)
                            )
                        )
                )
            }

            // Dark gradient overlay
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.85f)
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(24.dp)
            ) {
                Text(
                    text = "THE QUENCHER H2.0",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp,
                    color = StanleyGold
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "FIND YOUR\nEVERYDAY\nESSENTIAL.",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = (-1).sp,
                    lineHeight = 32.sp,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = { onNavigateToShop(null) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White,
                            contentColor = Color.Black
                        ),
                        shape = CircleShape,
                        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 12.dp)
                    ) {
                        Text("SHOP NOW", fontWeight = FontWeight.Bold, fontSize = 13.sp, letterSpacing = 0.5.sp)
                    }

                    OutlinedButton(
                        onClick = { onNavigateToCreate(null) },
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                        border = BorderStroke(1.5.dp, Color.White),
                        shape = CircleShape,
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp)
                    ) {
                        Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("CUSTOMISE", fontWeight = FontWeight.Bold, fontSize = 13.sp, letterSpacing = 0.5.sp)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // --- 2. SHOP BY COLOUR ---
        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "SHOP BY COLOUR",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 0.5.sp,
                    color = StanleyCharcoal
                )

                TextButton(onClick = { onNavigateToShop(null) }) {
                    Text("View all", fontSize = 12.sp, fontWeight = FontWeight.Medium, color = StanleyCharcoal.copy(alpha = 0.6f))
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                contentPadding = PaddingValues(vertical = 4.dp)
            ) {
                items(colors) { color ->
                    val isSelected = selectedColorFilter?.name == color.name
                    val parsedColor = remember(color.hexCode) {
                        Color(android.graphics.Color.parseColor(color.hexCode))
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .clickable {
                                selectedColorFilter = if (isSelected) null else color
                            }
                    ) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape)
                                .background(parsedColor)
                                .border(
                                    width = 2.dp,
                                    color = if (isSelected) StanleyCharcoal else Color.White,
                                    shape = CircleShape
                                )
                                .shadow(2.dp, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            if (isSelected) {
                                Icon(
                                    imageVector = Icons.Filled.Check,
                                    contentDescription = "Selected",
                                    tint = if (color.hexCode == "#EAE6DF" || color.hexCode == "#D8D4CC") StanleyCharcoal else Color.White,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = color.name,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = StanleyCharcoal
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // --- 3. CREATE YOUR STANLEY BANNER (Olive Green Aesthetic) ---
        Box(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(28.dp))
                .background(StanleyDeepGreen)
                .clickable { onNavigateToCreate(null) }
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "CREATE YOUR\nSTANLEY",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = (-0.5).sp,
                        lineHeight = 22.sp,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Custom engraving & 3D accessories",
                        fontSize = 11.sp,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                }

                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White.copy(alpha = 0.2f),
                    modifier = Modifier.size(56.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Filled.EditNote,
                            contentDescription = "Edit Note",
                            tint = Color.White,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // --- 4. TRENDING NOW PRODUCTS ---
        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "TRENDING PRODUCTS",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 0.5.sp,
                    color = StanleyCharcoal
                )

                TextButton(onClick = { onNavigateToShop(selectedColorFilter) }) {
                    Text("Explore All", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = StanleyCharcoal)
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(bottom = 8.dp)
            ) {
                items(filteredProducts) { product ->
                    ProductCard(
                        product = product,
                        onClick = { onNavigateToProductDetail(product) },
                        onCustomiseClick = { onNavigateToCreate(product) }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // --- 5. "WHICH STANLEY?" QUIZ TEASER ---
        Card(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth()
                .clickable { onNavigateToQuiz() },
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = StanleyWarmBeige)
        ) {
            Row(
                modifier = Modifier.padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(StanleyCharcoal, shape = CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.QuestionAnswer,
                        contentDescription = "Stanley Quiz",
                        tint = StanleyCream,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "FIND YOUR MATCH",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Black,
                        color = StanleyCharcoal
                    )
                    Text(
                        text = "Take our 60s quiz to find your ideal size & lid style.",
                        fontSize = 11.sp,
                        color = StanleyCharcoal.copy(alpha = 0.7f)
                    )
                }

                Icon(
                    imageVector = Icons.Filled.ChevronRight,
                    contentDescription = null,
                    tint = StanleyCharcoal
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // --- 6. AI DESIGN LAB BANNER ---
        Card(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth()
                .clickable { onNavigateToAiDesigner() },
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = StanleyCharcoal)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.Psychology,
                        contentDescription = "AI Stanley Designer",
                        tint = StanleyGold
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "AI STANLEY DESIGN LAB",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 1.sp,
                        color = StanleyCream
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Prompt Gemini to generate custom 3D colors and pattern themes instantly.",
                    fontSize = 12.sp,
                    color = StanleyWarmBeige
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = { onNavigateToAiDesigner() },
                    colors = ButtonDefaults.buttonColors(containerColor = StanleyRoseQuartz, contentColor = StanleyCharcoal),
                    shape = CircleShape
                ) {
                    Text("TRY AI STUDIO", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun ProductCard(
    product: StanleyProduct,
    onClick: () -> Unit,
    onCustomiseClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(220.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = StanleyOffWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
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
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.LocalDrink,
                            contentDescription = null,
                            tint = StanleyCharcoal.copy(alpha = 0.3f),
                            modifier = Modifier.size(64.dp)
                        )
                    }
                }

                if (product.heroBadge != null) {
                    Surface(
                        color = StanleyCharcoal,
                        shape = RoundedCornerShape(bottomEnd = 12.dp),
                        modifier = Modifier.align(Alignment.TopStart)
                    ) {
                        Text(
                            text = product.heroBadge,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = StanleyCream,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = product.name,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = StanleyCharcoal,
                    maxLines = 1
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = product.capacity,
                    fontSize = 12.sp,
                    color = StanleyCharcoal.copy(alpha = 0.7f)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    product.colors.take(5).forEach { col ->
                        val parsed = remember(col.hexCode) {
                            Color(android.graphics.Color.parseColor(col.hexCode))
                        }
                        Box(
                            modifier = Modifier
                                .size(12.dp)
                                .clip(CircleShape)
                                .background(parsed)
                                .border(0.5.dp, Color.Black.copy(alpha = 0.2f), CircleShape)
                        )
                    }
                    if (product.colors.size > 5) {
                        Text(
                            text = "+${product.colors.size - 5}",
                            fontSize = 10.sp,
                            color = StanleyCharcoal.copy(alpha = 0.6f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "£${String.format("%.2f", product.price)}",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Black,
                        color = StanleyCharcoal
                    )

                    IconButton(
                        onClick = onCustomiseClick,
                        modifier = Modifier
                            .size(32.dp)
                            .background(StanleyWarmBeige, shape = CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Edit,
                            contentDescription = "Customise",
                            tint = StanleyCharcoal,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}

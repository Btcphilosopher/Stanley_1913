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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.*
import com.example.ui.components.Stanley3DTumblerCanvas
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomizerScreen(
    catalogProducts: List<StanleyProduct>,
    allColors: List<StanleyColor>,
    initialProduct: StanleyProduct?,
    onAddToCart: (CustomizationState) -> Unit,
    onSaveDesign: (CustomizationState, String) -> Unit
) {
    var selectedProduct by remember {
        mutableStateOf(initialProduct ?: catalogProducts.first())
    }
    var selectedSize by remember { mutableStateOf("40 oz") }
    var selectedColor by remember { mutableStateOf(selectedProduct.defaultColor) }

    var engravingText by remember { mutableStateOf("TOM") }
    var monogramInitials by remember { mutableStateOf("") }
    var jerseyNumber by remember { mutableStateOf("") }
    var fontStyle by remember { mutableStateOf("Helvetica Modern") }
    var graphicType by remember { mutableStateOf("None") }

    var selectedBootColor by remember { mutableStateOf<StanleyColor?>(null) }
    var selectedStrawTopper by remember { mutableStateOf("Standard") }

    var rotationAngle by remember { mutableFloatStateOf(0f) }
    var isAutoRotating by remember { mutableStateOf(false) }
    var activeStepTab by remember { mutableIntStateOf(0) }

    val currentState = remember(
        selectedProduct, selectedSize, selectedColor, engravingText, monogramInitials,
        jerseyNumber, fontStyle, graphicType, selectedBootColor, selectedStrawTopper
    ) {
        CustomizationState(
            selectedProduct = selectedProduct,
            selectedSize = selectedSize,
            selectedColor = selectedColor,
            engravingText = engravingText,
            monogramInitials = monogramInitials,
            jerseyNumber = jerseyNumber,
            fontStyle = fontStyle,
            graphicType = graphicType,
            bootColor = selectedBootColor,
            strawTopper = selectedStrawTopper
        )
    }

    var showSaveDialog by remember { mutableStateOf(false) }
    var designTitleInput by remember { mutableStateOf("My Rose Quartz Stanley") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(StanleyCream)
    ) {
        Surface(
            color = StanleyCharcoal,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "CREATE YOUR STANLEY",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 1.sp,
                        color = StanleyCream
                    )
                    Text(
                        text = "Make it unmistakably yours.",
                        fontSize = 12.sp,
                        color = StanleyWarmBeige
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    IconButton(
                        onClick = { isAutoRotating = !isAutoRotating },
                        modifier = Modifier
                            .size(36.dp)
                            .background(if (isAutoRotating) StanleyRoseQuartz else StanleyWarmBeige, CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.RotateRight,
                            contentDescription = "Auto Spin 3D",
                            tint = StanleyCharcoal,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    IconButton(
                        onClick = { rotationAngle = 0f },
                        modifier = Modifier
                            .size(36.dp)
                            .background(StanleyWarmBeige, CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.RestartAlt,
                            contentDescription = "Reset View",
                            tint = StanleyCharcoal,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1.1f)
                .background(StanleyOffWhite),
            contentAlignment = Alignment.Center
        ) {
            Stanley3DTumblerCanvas(
                customization = currentState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                rotationYAngle = rotationAngle,
                onRotationChange = { rotationAngle = it },
                isAutoRotating = isAutoRotating
            )

            Surface(
                color = StanleyCharcoal,
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(16.dp)
            ) {
                Text(
                    text = "£${String.format("%.2f", currentState.calculateTotalPrice())}",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Black,
                    color = StanleyCream,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        }

        ScrollableTabRow(
            selectedTabIndex = activeStepTab,
            containerColor = StanleyWarmBeige,
            contentColor = StanleyCharcoal,
            edgePadding = 16.dp
        ) {
            val steps = listOf(
                "1. Product",
                "2. Size",
                "3. Colour",
                "4. Personalise",
                "5. Accessories"
            )
            steps.forEachIndexed { index, title ->
                Tab(
                    selected = activeStepTab == index,
                    onClick = { activeStepTab = index },
                    text = {
                        Text(
                            text = title,
                            fontWeight = if (activeStepTab == index) FontWeight.Black else FontWeight.Medium,
                            fontSize = 12.sp
                        )
                    }
                )
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1.0f)
                .background(StanleyCream)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            when (activeStepTab) {
                0 -> StepChooseProduct(
                    products = catalogProducts,
                    selectedProduct = selectedProduct,
                    onSelect = {
                        selectedProduct = it
                        selectedColor = it.defaultColor
                    }
                )
                1 -> StepChooseSize(
                    availableSizes = selectedProduct.sizesAvailable,
                    selectedSize = selectedSize,
                    onSelect = { selectedSize = it }
                )
                2 -> StepChooseColor(
                    colors = allColors,
                    selectedColor = selectedColor,
                    onSelect = { selectedColor = it }
                )
                3 -> StepPersonalise(
                    engravingText = engravingText,
                    onTextChange = { engravingText = it },
                    monogramInitials = monogramInitials,
                    onMonogramChange = { monogramInitials = it },
                    jerseyNumber = jerseyNumber,
                    onJerseyChange = { jerseyNumber = it },
                    graphicType = graphicType,
                    onGraphicChange = { graphicType = it }
                )
                4 -> StepAccessories(
                    colors = allColors,
                    selectedBootColor = selectedBootColor,
                    onBootSelect = { selectedBootColor = it },
                    strawTopper = selectedStrawTopper,
                    onStrawTopperSelect = { selectedStrawTopper = it }
                )
            }
        }

        Surface(
            color = StanleyCream,
            tonalElevation = 8.dp,
            shadowElevation = 8.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = { showSaveDialog = true },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.5.dp, StanleyCharcoal)
                ) {
                    Icon(Icons.Outlined.BookmarkBorder, contentDescription = null, tint = StanleyCharcoal)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("SAVE DESIGN", fontWeight = FontWeight.Bold, color = StanleyCharcoal)
                }

                Button(
                    onClick = { onAddToCart(currentState) },
                    modifier = Modifier.weight(1.2f),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = StanleyCharcoal,
                        contentColor = StanleyCream
                    )
                ) {
                    Icon(Icons.Filled.ShoppingBag, contentDescription = null)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "ADD TO BAG · £${String.format("%.2f", currentState.calculateTotalPrice())}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }

    if (showSaveDialog) {
        AlertDialog(
            onDismissRequest = { showSaveDialog = false },
            title = { Text("Save Custom Stanley", fontWeight = FontWeight.Bold) },
            text = {
                Column {
                    Text("Give your custom 3D design a title:")
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = designTitleInput,
                        onValueChange = { designTitleInput = it },
                        label = { Text("Design Title") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onSaveDesign(currentState, designTitleInput)
                        showSaveDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = StanleyCharcoal)
                ) {
                    Text("Save to Collection")
                }
            },
            dismissButton = {
                TextButton(onClick = { showSaveDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
fun StepChooseProduct(
    products: List<StanleyProduct>,
    selectedProduct: StanleyProduct,
    onSelect: (StanleyProduct) -> Unit
) {
    Column {
        Text(
            text = "CHOOSE YOUR PRODUCT",
            fontSize = 14.sp,
            fontWeight = FontWeight.Black,
            color = StanleyCharcoal
        )

        Spacer(modifier = Modifier.height(12.dp))

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            products.forEach { product ->
                val isSelected = product.id == selectedProduct.id
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSelect(product) },
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) StanleyWarmBeige else StanleyOffWhite
                    ),
                    border = BorderStroke(
                        width = if (isSelected) 2.dp else 1.dp,
                        color = if (isSelected) StanleyCharcoal else Color.Black.copy(alpha = 0.1f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = isSelected,
                            onClick = { onSelect(product) },
                            colors = RadioButtonDefaults.colors(selectedColor = StanleyCharcoal)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = product.name,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = StanleyCharcoal
                            )
                            Text(
                                text = product.capacity + " · " + product.lidType,
                                fontSize = 12.sp,
                                color = StanleyCharcoal.copy(alpha = 0.7f)
                            )
                        }
                        Text(
                            text = "£${String.format("%.2f", product.price)}",
                            fontWeight = FontWeight.Black,
                            fontSize = 14.sp,
                            color = StanleyCharcoal
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun StepChooseSize(
    availableSizes: List<String>,
    selectedSize: String,
    onSelect: (String) -> Unit
) {
    Column {
        Text(
            text = "CHOOSE YOUR SIZE",
            fontSize = 14.sp,
            fontWeight = FontWeight.Black,
            color = StanleyCharcoal
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            listOf("20 oz", "30 oz", "40 oz", "64 oz").forEach { size ->
                val isAvailable = availableSizes.contains(size)
                val isSelected = selectedSize == size

                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clickable(enabled = isAvailable) { onSelect(size) },
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) StanleyCharcoal else if (isAvailable) StanleyOffWhite else StanleyWarmBeige.copy(alpha = 0.4f)
                    ),
                    border = BorderStroke(
                        width = if (isSelected) 2.dp else 1.dp,
                        color = if (isSelected) StanleyRoseQuartz else Color.Black.copy(alpha = 0.1f)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(vertical = 16.dp, horizontal = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        val heightDp = when (size) {
                            "20 oz" -> 28.dp
                            "30 oz" -> 36.dp
                            "40 oz" -> 46.dp
                            else -> 56.dp
                        }
                        Box(
                            modifier = Modifier
                                .width(22.dp)
                                .height(heightDp)
                                .background(
                                    if (isSelected) StanleyCream else StanleyCharcoal,
                                    shape = RoundedCornerShape(4.dp)
                                )
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = size,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = if (isSelected) StanleyCream else StanleyCharcoal
                        )

                        if (!isAvailable) {
                            Text("N/A", fontSize = 10.sp, color = Color.Gray)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StepChooseColor(
    colors: List<StanleyColor>,
    selectedColor: StanleyColor,
    onSelect: (StanleyColor) -> Unit
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "CHOOSE YOUR COLOUR",
                fontSize = 14.sp,
                fontWeight = FontWeight.Black,
                color = StanleyCharcoal
            )

            Text(
                text = selectedColor.name.uppercase(),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = StanleyDeepGreen
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            colors.chunked(4).forEach { rowColors ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowColors.forEach { color ->
                        val isSelected = selectedColor.name == color.name
                        val parsed = remember(color.hexCode) {
                            Color(android.graphics.Color.parseColor(color.hexCode))
                        }

                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .clickable { onSelect(color) },
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) StanleyWarmBeige else StanleyOffWhite
                            ),
                            border = BorderStroke(
                                width = if (isSelected) 2.5.dp else 1.dp,
                                color = if (isSelected) StanleyCharcoal else Color.Black.copy(alpha = 0.1f)
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(10.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(CircleShape)
                                        .background(parsed)
                                        .border(0.5.dp, Color.Black.copy(alpha = 0.2f), CircleShape)
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = color.name,
                                    fontSize = 10.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = StanleyCharcoal,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                    repeat(4 - rowColors.size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
fun StepPersonalise(
    engravingText: String,
    onTextChange: (String) -> Unit,
    monogramInitials: String,
    onMonogramChange: (String) -> Unit,
    jerseyNumber: String,
    onJerseyChange: (String) -> Unit,
    graphicType: String,
    onGraphicChange: (String) -> Unit
) {
    Column {
        Text(
            text = "PERSONALISE IT (+£10.00)",
            fontSize = 14.sp,
            fontWeight = FontWeight.Black,
            color = StanleyCharcoal
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = engravingText,
            onValueChange = { onTextChange(it.take(12)) },
            label = { Text("Engrave Name / Message (Max 12 chars)") },
            placeholder = { Text("e.g. TOM or LOVEITT") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = StanleyCharcoal,
                unfocusedBorderColor = StanleySteel
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedTextField(
                value = monogramInitials,
                onValueChange = { onMonogramChange(it.take(2).uppercase()) },
                label = { Text("Monogram (e.g. S)") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )

            OutlinedTextField(
                value = jerseyNumber,
                onValueChange = { onJerseyChange(it.take(2)) },
                label = { Text("Jersey # (e.g. 19)") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "CHOOSE GRAPHIC SYMBOL",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = StanleyCharcoal
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            val graphics = listOf("None", "Compass", "Pine Tree", "Flower Power", "Retro Sun")
            items(graphics) { graphic ->
                val isSelected = graphicType == graphic
                FilterChip(
                    selected = isSelected,
                    onClick = { onGraphicChange(graphic) },
                    label = { Text(graphic) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = StanleyCharcoal,
                        selectedLabelColor = StanleyCream
                    )
                )
            }
        }
    }
}

@Composable
fun StepAccessories(
    colors: List<StanleyColor>,
    selectedBootColor: StanleyColor?,
    onBootSelect: (StanleyColor?) -> Unit,
    strawTopper: String,
    onStrawTopperSelect: (String) -> Unit
) {
    Column {
        Text(
            text = "CUSTOMISE YOUR ACCESSORIES",
            fontSize = 14.sp,
            fontWeight = FontWeight.Black,
            color = StanleyCharcoal
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Silicone Protective Boot (+£8.00)",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = StanleyCharcoal
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = selectedBootColor == null,
                    onClick = { onBootSelect(null) },
                    label = { Text("No Boot") }
                )
            }
            items(colors.take(6)) { col ->
                val isSelected = selectedBootColor?.name == col.name
                FilterChip(
                    selected = isSelected,
                    onClick = { onBootSelect(col) },
                    label = { Text(col.name) }
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "Straw Topper (+£6.00)",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = StanleyCharcoal
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            val toppers = listOf("Standard", "Flower Topper", "Bear Topper", "Star Topper")
            items(toppers) { topper ->
                val isSelected = strawTopper == topper
                FilterChip(
                    selected = isSelected,
                    onClick = { onStrawTopperSelect(topper) },
                    label = { Text(topper) }
                )
            }
        }
    }
}

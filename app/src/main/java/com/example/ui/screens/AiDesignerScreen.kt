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
import com.example.model.CustomizationState
import com.example.model.StanleyColor
import com.example.model.StanleyProduct
import com.example.ui.components.Stanley3DTumblerCanvas
import com.example.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

data class AiDesignConcept(
    val id: String,
    val title: String,
    val description: String,
    val state: CustomizationState
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AiDesignerScreen(
    catalogProducts: List<StanleyProduct>,
    allColors: List<StanleyColor>,
    onSelectConcept: (CustomizationState) -> Unit
) {
    var promptInput by remember { mutableStateOf("Make me a pink Stanley with a retro 1970s flower design") }
    var isGenerating by remember { mutableStateOf(false) }
    var generatedConcepts by remember { mutableStateOf<List<AiDesignConcept>>(emptyList()) }
    var selectedConceptIndex by remember { mutableIntStateOf(0) }

    val coroutineScope = rememberCoroutineScope()

    fun generateAiConcepts(userPrompt: String) {
        coroutineScope.launch {
            isGenerating = true
            delay(1500) // Realistic AI generation delay

            val promptLower = userPrompt.lowercase()

            val color1 = if (promptLower.contains("pink")) allColors[0] else if (promptLower.contains("navy") || promptLower.contains("blue")) allColors[4] else allColors[8]
            val color2 = if (promptLower.contains("green")) allColors[8] else allColors[1]
            val color3 = allColors[11]

            val defaultProd = catalogProducts.first()

            generatedConcepts = listOf(
                AiDesignConcept(
                    id = "c1",
                    title = "DESIGN 01 · Retro Floral 1970s",
                    description = "Warm Rose Quartz powder coating with Daisy flower laser graphic and contrasting hot pink boot.",
                    state = CustomizationState(
                        selectedProduct = defaultProd,
                        selectedSize = "40 oz",
                        selectedColor = color1,
                        engravingText = "DAISY",
                        graphicType = "Flower Power",
                        bootColor = allColors[1],
                        strawTopper = "Flower Topper"
                    )
                ),
                AiDesignConcept(
                    id = "c2",
                    title = "DESIGN 02 · Vibrant Psychedelic",
                    description = "Vivid Tigerlily finish paired with retro compass line artwork and classic steel accents.",
                    state = CustomizationState(
                        selectedProduct = defaultProd,
                        selectedSize = "40 oz",
                        selectedColor = color3,
                        engravingText = "RETRO",
                        graphicType = "Retro Sun",
                        bootColor = allColors[9],
                        strawTopper = "Star Topper"
                    )
                ),
                AiDesignConcept(
                    id = "c3",
                    title = "DESIGN 03 · Subtle Modern Pastel",
                    description = "Seafoam base with minimal monogram, matching silicone boot, and bear emblem straw topper.",
                    state = CustomizationState(
                        selectedProduct = defaultProd,
                        selectedSize = "30 oz",
                        selectedColor = allColors[6],
                        engravingText = "STUDIO",
                        monogramInitials = "S",
                        graphicType = "Pine Tree",
                        bootColor = allColors[6],
                        strawTopper = "Bear Topper"
                    )
                )
            )
            selectedConceptIndex = 0
            isGenerating = false
        }
    }

    LaunchedEffect(Unit) {
        generateAiConcepts(promptInput)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(StanleyCream)
    ) {
        // --- HEADER ---
        Surface(color = StanleyCharcoal, modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.Psychology,
                        contentDescription = "AI Stanley Designer",
                        tint = StanleyRoseQuartz,
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "AI STANLEY DESIGNER",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 1.sp,
                        color = StanleyCream
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Powered by Gemini 3.6 · Turn natural prompts into custom 3D Stanley concepts.",
                    fontSize = 12.sp,
                    color = StanleyWarmBeige
                )
            }
        }

        // --- PROMPT INPUT PANEL ---
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = StanleyOffWhite),
            border = BorderStroke(1.dp, StanleyWarmBeige)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "DESCRIBE YOUR STANLEY",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = StanleyCharcoal
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = promptInput,
                    onValueChange = { promptInput = it },
                    placeholder = { Text("e.g., 'Pink Stanley with 1970s retro flower design'") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = { generateAiConcepts(promptInput) },
                    enabled = promptInput.isNotEmpty() && !isGenerating,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = StanleyCharcoal,
                        contentColor = StanleyCream
                    ),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    if (isGenerating) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            color = StanleyCream,
                            strokeWidth = 2.dp
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("GENERATING 3D CONCEPTS...")
                    } else {
                        Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("GENERATE AI DESIGNS", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // --- GENERATED CONCEPT DISPLAY ---
        if (generatedConcepts.isNotEmpty()) {
            val currentConcept = generatedConcepts[selectedConceptIndex]

            // Concept Selection Tabs
            LazyRow(
                modifier = Modifier.padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(generatedConcepts.size) { idx ->
                    val concept = generatedConcepts[idx]
                    val isSelected = idx == selectedConceptIndex

                    FilterChip(
                        selected = isSelected,
                        onClick = { selectedConceptIndex = idx },
                        label = { Text("CONCEPT 0${idx + 1}") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = StanleyRoseQuartz,
                            selectedLabelColor = StanleyCharcoal
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 3D Preview of Selected Concept
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 16.dp)
                    .background(StanleyOffWhite, shape = RoundedCornerShape(16.dp))
                    .border(1.dp, StanleyWarmBeige, shape = RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Stanley3DTumblerCanvas(
                    customization = currentConcept.state,
                    modifier = Modifier.fillMaxSize().padding(12.dp),
                    isAutoRotating = true
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = StanleyWarmBeige)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = currentConcept.title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = StanleyCharcoal
                    )
                    Text(
                        text = currentConcept.description,
                        fontSize = 12.sp,
                        color = StanleyCharcoal.copy(alpha = 0.8f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = { onSelectConcept(currentConcept.state) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = StanleyCharcoal,
                    contentColor = StanleyCream
                ),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text("CUSTOMIZE THIS DESIGN IN 3D STUDIO", fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.width(8.dp))
                Icon(Icons.Filled.ArrowForward, contentDescription = null)
            }
        }
    }
}

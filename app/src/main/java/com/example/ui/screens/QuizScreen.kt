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
import com.example.model.QuizQuestion
import com.example.model.StanleyProduct
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    questions: List<QuizQuestion>,
    catalogProducts: List<StanleyProduct>,
    onSelectMatch: (StanleyProduct) -> Unit,
    onNavigateBack: () -> Unit
) {
    var currentStep by remember { mutableIntStateOf(0) }
    val userAnswers = remember { mutableStateMapOf<Int, String>() }
    var isFinished by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(StanleyCream)
    ) {
        TopAppBar(
            title = { Text("FIND YOUR PERFECT STANLEY", fontSize = 16.sp, fontWeight = FontWeight.Black) },
            navigationIcon = {
                IconButton(onClick = onNavigateBack) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = StanleyCream)
        )

        if (!isFinished) {
            val q = questions[currentStep]

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(20.dp)
            ) {
                // Progress Bar
                LinearProgressIndicator(
                    progress = { (currentStep + 1).toFloat() / questions.size },
                    modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
                    color = StanleyDeepGreen,
                    trackColor = StanleyWarmBeige
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "QUESTION 0${currentStep + 1} OF 0${questions.size}",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 1.sp,
                    color = StanleyDeepGreen
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = q.title,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Black,
                    color = StanleyCharcoal
                )

                Text(
                    text = q.subtitle,
                    fontSize = 13.sp,
                    color = StanleyCharcoal.copy(alpha = 0.7f)
                )

                Spacer(modifier = Modifier.height(24.dp))

                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    q.options.forEach { opt ->
                        val isSelected = userAnswers[currentStep] == opt.tag
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    userAnswers[currentStep] = opt.tag
                                    if (currentStep < questions.size - 1) {
                                        currentStep++
                                    } else {
                                        isFinished = true
                                    }
                                },
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) StanleyCharcoal else StanleyOffWhite
                            ),
                            border = BorderStroke(1.dp, StanleyWarmBeige)
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = isSelected,
                                    onClick = {
                                        userAnswers[currentStep] = opt.tag
                                        if (currentStep < questions.size - 1) {
                                            currentStep++
                                        } else {
                                            isFinished = true
                                        }
                                    },
                                    colors = RadioButtonDefaults.colors(selectedColor = StanleyRoseQuartz)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(
                                        text = opt.label,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp,
                                        color = if (isSelected) StanleyCream else StanleyCharcoal
                                    )
                                    Text(
                                        text = opt.description,
                                        fontSize = 12.sp,
                                        color = if (isSelected) StanleySteel else StanleyCharcoal.copy(alpha = 0.7f)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        } else {
            // MATCH RESULT SCREEN
            val matchedProduct = catalogProducts.first() // Quencher 40oz

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(
                    color = StanleyRoseQuartz,
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Text(
                        text = "98% MATCH FOR YOU",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Black,
                        color = StanleyCharcoal,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "YOUR MATCH IS THE",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp,
                    color = StanleyDeepGreen
                )

                Text(
                    text = matchedProduct.name,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Black,
                    color = StanleyCharcoal
                )

                Spacer(modifier = Modifier.height(20.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = StanleyOffWhite),
                    border = BorderStroke(1.dp, StanleyWarmBeige)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = "Why this is your ideal Stanley:",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "• 40 oz capacity supports your all-day hydration target with fewer refills.\n• FlowState™ 3-position straw lid gives you versatile sipping.\n• Tapered base fits smoothly into car & gym cup holders.",
                            fontSize = 13.sp,
                            lineHeight = 20.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = { onSelectMatch(matchedProduct) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = StanleyCharcoal, contentColor = StanleyCream),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("VIEW & CUSTOMISE YOUR MATCH", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

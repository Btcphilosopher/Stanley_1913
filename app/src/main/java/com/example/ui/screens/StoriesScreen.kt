package com.example.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.CommunityPost
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoriesScreen(
    posts: List<CommunityPost>,
    onNavigateToShop: () -> Unit
) {
    var selectedCategory by remember { mutableStateOf("All") }
    val categories = listOf("All", "Outdoors", "Coffee", "Adventure", "Workout")

    val filteredPosts = remember(selectedCategory) {
        if (selectedCategory == "All") posts
        else posts.filter { it.category == selectedCategory }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(StanleyCream)
    ) {
        // TOP BAR
        Surface(color = StanleyCharcoal, modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "STANLEY COMMUNITY & STORIES",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 1.sp,
                    color = StanleyCream
                )
                Text(
                    text = "Everyday rituals & outdoor adventures from around the globe.",
                    fontSize = 12.sp,
                    color = StanleyWarmBeige
                )
            }
        }

        // CATEGORY FILTER
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categories) { cat ->
                val isSelected = selectedCategory == cat
                FilterChip(
                    selected = isSelected,
                    onClick = { selectedCategory = cat },
                    label = { Text(cat) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = StanleyRoseQuartz,
                        selectedLabelColor = StanleyCharcoal
                    )
                )
            }
        }

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(filteredPosts) { post ->
                CommunityPostCard(post = post, onTagClick = onNavigateToShop)
            }
        }
    }
}

@Composable
fun CommunityPostCard(
    post: CommunityPost,
    onTagClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = StanleyOffWhite),
        border = BorderStroke(1.dp, StanleyWarmBeige)
    ) {
        Column {
            // User Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(StanleyCharcoal, shape = CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(post.userAvatar, color = StanleyCream, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.width(10.dp))

                Column {
                    Text("@${post.username}", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Text(post.location, fontSize = 11.sp, color = StanleyCharcoal.copy(alpha = 0.6f))
                }
            }

            // Image
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp)
                    .background(StanleyWarmBeige)
            ) {
                if (post.imageRes != null) {
                    Image(
                        painter = painterResource(id = post.imageRes),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                // Tagged Product Chip Overlay
                Surface(
                    onClick = onTagClick,
                    shape = RoundedCornerShape(20.dp),
                    color = StanleyCharcoal.copy(alpha = 0.85f),
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val parsedColor = remember(post.tagColor) {
                            Color(android.graphics.Color.parseColor(post.tagColor))
                        }
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(parsedColor)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(post.taggedProduct, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = StanleyCream)
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(Icons.Filled.ShoppingBag, contentDescription = null, tint = StanleyCream, modifier = Modifier.size(12.dp))
                    }
                }
            }

            // Caption & Likes
            Column(modifier = Modifier.padding(14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Favorite, contentDescription = "Likes", tint = StanleyHotPink, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("${post.likesCount} likes", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(post.caption, fontSize = 13.sp, lineHeight = 18.sp, color = StanleyCharcoal)
            }
        }
    }
}

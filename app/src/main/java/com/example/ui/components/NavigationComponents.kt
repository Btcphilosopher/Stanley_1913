package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

enum class StanleyTab(val title: String, val icon: @Composable (Boolean) -> Unit) {
    HOME("Home", { selected ->
        Icon(if (selected) Icons.Filled.Home else Icons.Outlined.Home, contentDescription = "Home")
    }),
    SHOP("Shop", { selected ->
        Icon(if (selected) Icons.Filled.GridView else Icons.Outlined.GridView, contentDescription = "Shop")
    }),
    CREATE("Create", { _ ->
        Icon(Icons.Filled.Add, contentDescription = "Create Your Stanley")
    }),
    STORIES("Stories", { selected ->
        Icon(if (selected) Icons.Filled.AutoStories else Icons.Outlined.AutoStories, contentDescription = "Stanley Stories")
    }),
    PROFILE("Profile", { selected ->
        Icon(if (selected) Icons.Filled.Person else Icons.Outlined.Person, contentDescription = "Profile")
    })
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StanleyTopBar(
    cartCount: Int,
    wishlistCount: Int,
    todayHydrationMl: Int,
    onCartClick: () -> Unit,
    onWishlistClick: () -> Unit,
    onHydrationClick: () -> Unit,
    onSearchClick: () -> Unit,
    onScannerClick: () -> Unit
) {
    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = StanleyCream,
            titleContentColor = StanleyCharcoal
        ),
        title = {
            Column {
                Text(
                    text = "ESTABLISHED 1913",
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp,
                    color = StanleyCharcoal.copy(alpha = 0.6f)
                )
                Text(
                    text = "STANLEY",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Black,
                    fontStyle = FontStyle.Italic,
                    fontFamily = FontFamily.Serif,
                    letterSpacing = (-1).sp,
                    color = StanleyCharcoal
                )
            }
        },
        actions = {
            // Hydration quick chip
            Surface(
                onClick = onHydrationClick,
                shape = CircleShape,
                color = StanleyWarmBeige,
                modifier = Modifier.padding(end = 4.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.WaterDrop,
                        contentDescription = "Hydration Goal",
                        tint = StanleyDeepGreen,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${(todayHydrationMl / 1000f).let { String.format("%.1fL", it) }}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = StanleyCharcoal
                    )
                }
            }

            // Search
            IconButton(onClick = onSearchClick) {
                Icon(Icons.Outlined.Search, contentDescription = "Search", tint = StanleyCharcoal)
            }

            // Wishlist
            IconButton(onClick = onWishlistClick) {
                BadgedBox(
                    badge = {
                        if (wishlistCount > 0) {
                            Badge(containerColor = StanleyRoseQuartz, contentColor = StanleyCharcoal) {
                                Text("$wishlistCount")
                            }
                        }
                    }
                ) {
                    Icon(Icons.Outlined.FavoriteBorder, contentDescription = "Wishlist", tint = StanleyCharcoal)
                }
            }

            // Cart
            IconButton(onClick = onCartClick) {
                BadgedBox(
                    badge = {
                        if (cartCount > 0) {
                            Badge(containerColor = StanleyCharcoal, contentColor = StanleyCream) {
                                Text("$cartCount")
                            }
                        }
                    }
                ) {
                    Icon(Icons.Outlined.ShoppingBag, contentDescription = "Shopping Bag", tint = StanleyCharcoal)
                }
            }
        }
    )
}

@Composable
fun StanleyBottomNav(
    selectedTab: StanleyTab,
    onTabSelected: (StanleyTab) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = StanleyOffWhite,
        tonalElevation = 4.dp,
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier
                .windowInsetsPadding(WindowInsets.navigationBars)
                .fillMaxWidth()
                .padding(vertical = 8.dp, horizontal = 12.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            StanleyTab.entries.forEach { tab ->
                val isSelected = tab == selectedTab

                if (tab == StanleyTab.CREATE) {
                    Surface(
                        onClick = { onTabSelected(tab) },
                        shape = CircleShape,
                        color = StanleyCharcoal,
                        shadowElevation = 8.dp,
                        modifier = Modifier
                            .size(56.dp)
                            .offset(y = (-12).dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Filled.Add,
                                contentDescription = "Create Your Stanley",
                                tint = Color.White,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onTabSelected(tab) }
                            .padding(horizontal = 12.dp, vertical = 6.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CompositionLocalProvider(
                            LocalContentColor provides if (isSelected) StanleyCharcoal else StanleyCharcoal.copy(alpha = 0.4f)
                        ) {
                            tab.icon(isSelected)
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = tab.title.uppercase(),
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.5.sp,
                            color = if (isSelected) StanleyCharcoal else StanleyCharcoal.copy(alpha = 0.4f)
                        )
                    }
                }
            }
        }
    }
}

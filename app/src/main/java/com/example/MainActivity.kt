package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.data.StanleyDatabase
import com.example.data.StanleyRepository
import com.example.model.StanleyColor
import com.example.model.StanleyProduct
import com.example.ui.components.StanleyBottomNav
import com.example.ui.components.StanleyTab
import com.example.ui.components.StanleyTopBar
import com.example.ui.screens.*
import com.example.ui.theme.StanleyTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private lateinit var repository: StanleyRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val db = StanleyDatabase.getDatabase(applicationContext)
        repository = StanleyRepository(db.stanleyDao())

        setContent {
            StanleyTheme {
                val navController = rememberNavController()

                val cartItems by repository.cartItems.collectAsStateWithLifecycle(initialValue = emptyList())
                val wishlistItems by repository.wishlistItems.collectAsStateWithLifecycle(initialValue = emptyList())
                val registeredStanleys by repository.registeredStanleys.collectAsStateWithLifecycle(initialValue = emptyList())
                val savedDesigns by repository.savedDesigns.collectAsStateWithLifecycle(initialValue = emptyList())

                val todayHydrationMl by repository.getTodayHydration().collectAsStateWithLifecycle(initialValue = 0)
                val todayHydrationLogs by repository.getTodayHydrationLogs().collectAsStateWithLifecycle(initialValue = emptyList())

                val currentBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = currentBackStackEntry?.destination?.route ?: "splash"

                var selectedShopColorFilter by remember { mutableStateOf<StanleyColor?>(null) }
                var selectedProductForDetail by remember { mutableStateOf(repository.catalogProducts.first()) }
                var customizerInitialProduct by remember { mutableStateOf<StanleyProduct?>(null) }

                val activeTab = when (currentRoute) {
                    "home" -> StanleyTab.HOME
                    "shop" -> StanleyTab.SHOP
                    "create" -> StanleyTab.CREATE
                    "stories" -> StanleyTab.STORIES
                    "profile" -> StanleyTab.PROFILE
                    else -> StanleyTab.HOME
                }

                val showTopAndBottomBars = currentRoute != "splash"

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        if (showTopAndBottomBars) {
                            StanleyTopBar(
                                cartCount = cartItems.sumOf { it.quantity },
                                wishlistCount = wishlistItems.size,
                                todayHydrationMl = todayHydrationMl ?: 0,
                                onCartClick = { navController.navigate("cart") },
                                onWishlistClick = { navController.navigate("profile") },
                                onHydrationClick = { navController.navigate("hydration") },
                                onSearchClick = { navController.navigate("shop") },
                                onScannerClick = { navController.navigate("collection") }
                            )
                        }
                    },
                    bottomBar = {
                        if (showTopAndBottomBars) {
                            StanleyBottomNav(
                                selectedTab = activeTab,
                                onTabSelected = { tab ->
                                    when (tab) {
                                        StanleyTab.HOME -> navController.navigate("home") { popUpTo("home") { inclusive = true } }
                                        StanleyTab.SHOP -> navController.navigate("shop") { popUpTo("home") }
                                        StanleyTab.CREATE -> navController.navigate("create") { popUpTo("home") }
                                        StanleyTab.STORIES -> navController.navigate("stories") { popUpTo("home") }
                                        StanleyTab.PROFILE -> navController.navigate("profile") { popUpTo("home") }
                                    }
                                }
                            )
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        NavHost(
                            navController = navController,
                            startDestination = "splash"
                        ) {
                            composable("splash") {
                                SplashScreen(
                                    onSplashFinished = {
                                        navController.navigate("home") {
                                            popUpTo("splash") { inclusive = true }
                                        }
                                    }
                                )
                            }

                            composable("home") {
                                HomeScreen(
                                    products = repository.catalogProducts,
                                    colors = repository.allColors,
                                    onNavigateToShop = { colorFilter ->
                                        selectedShopColorFilter = colorFilter
                                        navController.navigate("shop")
                                    },
                                    onNavigateToCreate = { product ->
                                        customizerInitialProduct = product
                                        navController.navigate("create")
                                    },
                                    onNavigateToProductDetail = { product ->
                                        selectedProductForDetail = product
                                        navController.navigate("product_detail")
                                    },
                                    onNavigateToQuiz = { navController.navigate("quiz") },
                                    onNavigateToAiDesigner = { navController.navigate("ai_designer") },
                                    onNavigateToGifting = { navController.navigate("gifting") },
                                    onNavigateToOutdoor = { navController.navigate("stories") },
                                    onNavigateToCoffee = { navController.navigate("shop") }
                                )
                            }

                            composable("shop") {
                                ShopCatalogScreen(
                                    products = repository.catalogProducts,
                                    colors = repository.allColors,
                                    initialColorFilter = selectedShopColorFilter,
                                    onNavigateToProductDetail = { product ->
                                        selectedProductForDetail = product
                                        navController.navigate("product_detail")
                                    },
                                    onNavigateToCreate = { product ->
                                        customizerInitialProduct = product
                                        navController.navigate("create")
                                    },
                                    onNavigateToCompare = { navController.navigate("compare") }
                                )
                            }

                            composable("create") {
                                CustomizerScreen(
                                    catalogProducts = repository.catalogProducts,
                                    allColors = repository.allColors,
                                    initialProduct = customizerInitialProduct,
                                    onAddToCart = { state ->
                                        lifecycleScope.launch {
                                            repository.addToCart(state)
                                            navController.navigate("cart")
                                        }
                                    },
                                    onSaveDesign = { state, title ->
                                        lifecycleScope.launch {
                                            repository.saveDesign(state, title)
                                            navController.navigate("profile")
                                        }
                                    }
                                )
                            }

                            composable("ai_designer") {
                                AiDesignerScreen(
                                    catalogProducts = repository.catalogProducts,
                                    allColors = repository.allColors,
                                    onSelectConcept = { conceptState ->
                                        customizerInitialProduct = conceptState.selectedProduct
                                        navController.navigate("create")
                                    }
                                )
                            }

                            composable("product_detail") {
                                ProductDetailScreen(
                                    product = selectedProductForDetail,
                                    onNavigateToCreate = { product ->
                                        customizerInitialProduct = product
                                        navController.navigate("create")
                                    },
                                    onAddToCart = { state ->
                                        lifecycleScope.launch {
                                            repository.addToCart(state)
                                            navController.navigate("cart")
                                        }
                                    },
                                    onNavigateBack = { navController.popBackStack() }
                                )
                            }

                            composable("quiz") {
                                QuizScreen(
                                    questions = repository.quizQuestions,
                                    catalogProducts = repository.catalogProducts,
                                    onSelectMatch = { product ->
                                        selectedProductForDetail = product
                                        navController.navigate("product_detail")
                                    },
                                    onNavigateBack = { navController.popBackStack() }
                                )
                            }

                            composable("compare") {
                                CompareScreen(
                                    onNavigateBack = { navController.popBackStack() }
                                )
                            }

                            composable("collection") {
                                MyCollectionScreen(
                                    registeredStanleys = registeredStanleys,
                                    onRegisterNew = { pName, size, cName, cHex, custom ->
                                        lifecycleScope.launch {
                                            repository.registerStanley(pName, size, cName, cHex, custom)
                                        }
                                    },
                                    onNavigateToCare = { navController.navigate("care") },
                                    onNavigateBack = { navController.popBackStack() }
                                )
                            }

                            composable("care") {
                                CareCentreScreen(
                                    careSteps = repository.careSteps,
                                    onNavigateBack = { navController.popBackStack() }
                                )
                            }

                            composable("stories") {
                                StoriesScreen(
                                    posts = repository.communityPosts,
                                    onNavigateToShop = { navController.navigate("shop") }
                                )
                            }

                            composable("hydration") {
                                HydrationScreen(
                                    todayTotalMl = todayHydrationMl ?: 0,
                                    hydrationLogs = todayHydrationLogs,
                                    onLogHydration = { ml ->
                                        lifecycleScope.launch {
                                            repository.logHydration(ml)
                                        }
                                    },
                                    onNavigateBack = { navController.popBackStack() }
                                )
                            }

                            composable("gifting") {
                                GiftingScreen(
                                    onNavigateBack = { navController.popBackStack() }
                                )
                            }

                            composable("cart") {
                                CartCheckoutScreen(
                                    cartItems = cartItems,
                                    onRemoveItem = { id ->
                                        lifecycleScope.launch {
                                            repository.removeCartItem(id)
                                        }
                                    },
                                    onClearCart = {
                                        lifecycleScope.launch {
                                            repository.clearCart()
                                        }
                                    },
                                    onNavigateBack = { navController.popBackStack() }
                                )
                            }

                            composable("profile") {
                                ProfileWishlistScreen(
                                    savedDesigns = savedDesigns,
                                    wishlistItems = wishlistItems,
                                    onNavigateToCollection = { navController.navigate("collection") },
                                    onNavigateToHydration = { navController.navigate("hydration") },
                                    onNavigateToCare = { navController.navigate("care") },
                                    onNavigateToGifting = { navController.navigate("gifting") }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

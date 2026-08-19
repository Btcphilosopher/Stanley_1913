package com.example.model

import androidx.annotation.DrawableRes

enum class ProductCategory(val displayName: String) {
    ALL("All Products"),
    DRINKWARE("Drinkware"),
    TUMBLERS("Tumblers"),
    WATER_BOTTLES("Water Bottles"),
    TRAVEL_MUGS("Travel Mugs"),
    FOOD_CONTAINERS("Food & Jars"),
    COOLERS("Coolers & Bags"),
    ACCESSORIES("Accessories")
}

data class StanleyColor(
    val name: String,
    val hexCode: String,
    val isSeasonal: Boolean = false,
    val category: String = "Classic"
)

data class StanleyProduct(
    val id: String,
    val name: String,
    val subtitle: String,
    val category: ProductCategory,
    val price: Double,
    val rating: Float = 4.9f,
    val reviewCount: Int = 1284,
    val capacity: String, // e.g. "40 oz / 1.18 L"
    val sizesAvailable: List<String> = listOf("20 oz", "30 oz", "40 oz", "64 oz"),
    val colors: List<StanleyColor>,
    val defaultColor: StanleyColor,
    val description: String,
    val features: List<String>,
    val claims: List<String>, // BPA-free, Dishwasher safe, Double-wall insulation, etc.
    val lidType: String,
    val isLeakproof: Boolean,
    val hasCupHolderFit: Boolean,
    val bestFor: String,
    val isNewDrop: Boolean = false,
    val isCustomisable: Boolean = true,
    @DrawableRes val imageRes: Int? = null,
    val heroBadge: String? = null
)

data class CustomizationState(
    val selectedProduct: StanleyProduct,
    val selectedSize: String = "40 oz",
    val selectedColor: StanleyColor,
    val engravingText: String = "",
    val monogramInitials: String = "",
    val jerseyNumber: String = "",
    val fontStyle: String = "Helvetica Modern",
    val graphicType: String = "None", // "None", "Compass", "Pine Tree", "Flower Power", "Retro Sun", "Custom Upload"
    val bootColor: StanleyColor? = null,
    val strawTopper: String = "Standard", // "Standard", "Flower Topper", "Star Topper", "Bear Topper"
    val handleColor: StanleyColor? = null,
    val customImageUri: String? = null
) {
    fun calculateTotalPrice(): Double {
        var base = selectedProduct.price
        if (engravingText.isNotEmpty() || monogramInitials.isNotEmpty() || jerseyNumber.isNotEmpty() || graphicType != "None") {
            base += 10.00 // Personalisation fee
        }
        if (bootColor != null) base += 8.00
        if (strawTopper != "Standard") base += 6.00
        return base
    }
}

data class QuizQuestion(
    val id: Int,
    val title: String,
    val subtitle: String,
    val options: List<QuizOption>
)

data class QuizOption(
    val label: String,
    val description: String,
    val iconName: String,
    val tag: String
)

data class CommunityPost(
    val id: String,
    val username: String,
    val userAvatar: String,
    val location: String,
    val caption: String,
    val likesCount: Int,
    val taggedProduct: String,
    val tagColor: String,
    val category: String, // "Adventure", "Travel", "Fitness", "Coffee", "Outdoors"
    @DrawableRes val imageRes: Int? = null
)

data class CareGuideStep(
    val title: String,
    val description: String,
    val iconName: String
)

data class AccessoryItem(
    val id: String,
    val name: String,
    val category: String, // "Boot", "Straw Topper", "Lid", "Handle Strap"
    val price: Double,
    val color: StanleyColor,
    val compatibility: String = "Fits 30 oz & 40 oz Quenchers"
)

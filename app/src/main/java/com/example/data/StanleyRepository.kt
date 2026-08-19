package com.example.data

import com.example.R
import com.example.model.*
import kotlinx.coroutines.flow.Flow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class StanleyRepository(private val dao: StanleyDao) {

    // --- COLOR PALETTE ---
    val allColors = listOf(
        StanleyColor("Rose Quartz", "#E8B2B5", isSeasonal = true, category = "Spring/Summer"),
        StanleyColor("Hot Pink", "#E05282", isSeasonal = true, category = "Bold"),
        StanleyColor("Cream", "#EAE6DF", isSeasonal = false, category = "Classic"),
        StanleyColor("Chalk", "#D8D4CC", isSeasonal = false, category = "Neutral"),
        StanleyColor("Dark Navy", "#233342", isSeasonal = false, category = "Deep"),
        StanleyColor("Blue Corn", "#3B526D", isSeasonal = true, category = "Seasonal Edit"),
        StanleyColor("Seafoam", "#9BC1BC", isSeasonal = true, category = "Pastel"),
        StanleyColor("Glacial Blue", "#A7C7D7", isSeasonal = true, category = "Pastel"),
        StanleyColor("Hammertone Green", "#1E3A2B", isSeasonal = false, category = "Heritage"),
        StanleyColor("Matte Black", "#1F2124", isSeasonal = false, category = "Monochrome"),
        StanleyColor("Eucalyptus", "#728C74", isSeasonal = true, category = "Outdoor"),
        StanleyColor("Tigerlily", "#E05A47", isSeasonal = true, category = "Vivid")
    )

    // --- PRODUCT CATALOG ---
    val catalogProducts = listOf(
        StanleyProduct(
            id = "quencher-h20-40oz",
            name = "Quencher® H2.0 FlowState™ Tumbler",
            subtitle = "The Icon. Designed for all-day hydration.",
            category = ProductCategory.TUMBLERS,
            price = 43.00,
            rating = 4.9f,
            reviewCount = 4820,
            capacity = "40 oz / 1.18 L",
            sizesAvailable = listOf("20 oz", "30 oz", "40 oz", "64 oz"),
            colors = allColors,
            defaultColor = allColors[0], // Rose Quartz
            description = "Constructed of 90% recycled 18/8 stainless steel for sustainable sipping, the Stanley Quencher H2.0 40 oz offers maximum hydration with fewer refills. Commute, studio workouts, day trips or your front porch—you’ll want this tumbler by your side.",
            features = listOf(
                "FlowState™ 3-position lid (straw opening, drink opening, full-cover top)",
                "90% recycled 18/8 food-grade stainless steel",
                "Double-wall vacuum insulation keeps ice cold for 48 hours",
                "Ergonomic handle with comfort-grip inserts",
                "Fits standard car cup holders"
            ),
            claims = listOf(
                "Double-wall insulation",
                "Durable stainless steel",
                "Cup-holder friendly",
                "Dishwasher safe",
                "BPA-free"
            ),
            lidType = "FlowState™ Rotating Lid with Reusable Straw",
            isLeakproof = false,
            hasCupHolderFit = true,
            bestFor = "Everyday Hydration & Commuting",
            isNewDrop = true,
            isCustomisable = true,
            imageRes = R.drawable.img_hero_quencher_1787140600919,
            heroBadge = "MOST POPULAR"
        ),
        StanleyProduct(
            id = "iceflow-flip-straw-30oz",
            name = "IceFlow™ Flip Straw Tumbler",
            subtitle = "Built for active days & gym workouts.",
            category = ProductCategory.WATER_BOTTLES,
            price = 38.00,
            rating = 4.8f,
            reviewCount = 2190,
            capacity = "30 oz / 0.88 L",
            sizesAvailable = listOf("20 oz", "30 oz", "40 oz"),
            colors = listOf(allColors[4], allColors[2], allColors[8], allColors[9], allColors[7]),
            defaultColor = allColors[4], // Dark Navy
            description = "Keep your cool during high-intensity training with IceFlow Flip Straw. Drink on the move with a simple flip of the straw and carry effortlessly with the integrated folding handle.",
            features = listOf(
                "Leakproof flip straw lid",
                "Built-in easy-carry folding handle",
                "Fits seamlessly in car & bike cup holders",
                "100% leakproof when closed"
            ),
            claims = listOf(
                "100% Leakproof flip straw",
                "Ice cold for 30 hours",
                "Car & exercise cup holder ready",
                "Dishwasher safe",
                "BPA-free"
            ),
            lidType = "Flip Straw Lid with Carry Handle",
            isLeakproof = true,
            hasCupHolderFit = true,
            bestFor = "Gym, Sports & Outdoor Trails",
            isNewDrop = false,
            isCustomisable = true,
            imageRes = R.drawable.img_outdoor_campfire_1787140612278
        ),
        StanleyProduct(
            id = "trigger-action-travel-mug",
            name = "Classic Trigger-Action Travel Mug",
            subtitle = "Push-to-sip coffee performance.",
            category = ProductCategory.TRAVEL_MUGS,
            price = 32.00,
            rating = 4.9f,
            reviewCount = 1840,
            capacity = "16 oz / 0.47 L",
            sizesAvailable = listOf("12 oz", "16 oz", "20 oz"),
            colors = listOf(allColors[2], allColors[8], allColors[9], allColors[3]),
            defaultColor = allColors[2], // Cream
            description = "Press the trigger button to drink, release to seal. Engineered for one-handed sipping during busy commutes or morning trail walks with no spill worries.",
            features = listOf(
                "Easy one-handed push button operation",
                "100% spill-proof & leakproof seal",
                "Thermal performance: Hot for 7 hours, Cold for 10 hours",
                "Easy-to-clean disassembling lid"
            ),
            claims = listOf(
                "100% Spill-proof trigger button",
                "Piping hot for 7 hours",
                "Dishwasher safe 2-piece lid",
                "BPA-free"
            ),
            lidType = "Trigger-Action Push Button Lid",
            isLeakproof = true,
            hasCupHolderFit = true,
            bestFor = "Hot Coffee & Daily Commutes",
            isNewDrop = false,
            isCustomisable = true,
            imageRes = R.drawable.img_lifestyle_desk_1787140624846
        ),
        StanleyProduct(
            id = "adventure-stay-hot-camp-mug",
            name = "Camp Mug 12 oz",
            subtitle = "Campfire warmth, classic rugged design.",
            category = ProductCategory.DRINKWARE,
            price = 26.00,
            rating = 4.7f,
            reviewCount = 950,
            capacity = "12 oz / 0.35 L",
            sizesAvailable = listOf("12 oz"),
            colors = listOf(allColors[8], allColors[2], allColors[9], allColors[10]),
            defaultColor = allColors[8], // Hammertone Green
            description = "There's a reason we call this mug Classic. Sturdy, stainless steel construction paired with double-wall vacuum insulation means your campfire brew stays hot to the last drop.",
            features = listOf(
                "Press-fit Tritan™ drink-through lid",
                "Rugged handle for comfortable hold",
                "Double-wall vacuum insulation",
                "Stainless steel construction"
            ),
            claims = listOf(
                "Keeps hot for 1.5 hours",
                "Ice cold for 15 hours",
                "Dishwasher safe",
                "BPA-free"
            ),
            lidType = "Press-Fit Sip Lid",
            isLeakproof = false,
            hasCupHolderFit = false,
            bestFor = "Camping & Porch Morning Coffee",
            isNewDrop = false,
            isCustomisable = true
        ),
        StanleyProduct(
            id = "adventure-outdoor-cooler-16qt",
            name = "Adventure Easy-Carry Outdoor Cooler 16 qt",
            subtitle = "Heavy duty cold storage for road trips.",
            category = ProductCategory.COOLERS,
            price = 95.00,
            rating = 4.9f,
            reviewCount = 630,
            capacity = "16 qt / 15.1 L",
            sizesAvailable = listOf("7 qt", "16 qt", "30 qt"),
            colors = listOf(allColors[8], allColors[4], allColors[9]),
            defaultColor = allColors[8],
            description = "Tough, high-density polyethylene insulation holds 21 cans chilled for nearly 36 hours. Equipped with top tie-downs to secure your Stanley vacuum bottle directly on top.",
            features = listOf(
                "High-density foam insulation keeps contents cold 36 hours",
                "Rugged latches & leak-resistant gasket",
                "Top elastic tie-downs for holding Stanley bottles",
                "Sturdy top handle for heavy loads"
            ),
            claims = listOf(
                "Holds ice for 36 hours",
                "Holds 21 beverage cans",
                "Heavy-duty construction",
                "BPA-free"
            ),
            lidType = "Gasket Sealed Locking Lid",
            isLeakproof = true,
            hasCupHolderFit = false,
            bestFor = "Road Trips, Tailgating & Campsites",
            isNewDrop = true,
            isCustomisable = false
        ),
        StanleyProduct(
            id = "stay-fresh-food-jar-24oz",
            name = "Adventure Stay-Fresh Food Jar 24 oz",
            subtitle = "Hot soup & meals on mountain peaks.",
            category = ProductCategory.FOOD_CONTAINERS,
            price = 35.00,
            rating = 4.8f,
            reviewCount = 410,
            capacity = "24 oz / 0.70 L",
            sizesAvailable = listOf("14 oz", "24 oz"),
            colors = listOf(allColors[8], allColors[9], allColors[2]),
            defaultColor = allColors[8],
            description = "Pack hot chili, soup, or cold pasta salad and know it will stay at prime temperature until lunch time. Wide mouth opening allows easy eating directly from the jar.",
            features = listOf(
                "Wide mouth opening for easy filling & eating",
                "Insulated lid doubles as an eating bowl",
                "Keeps hot or cold for 12 hours"
            ),
            claims = listOf(
                "Keeps meals hot 12 hours",
                "Leakproof travel lock",
                "Dishwasher safe",
                "BPA-free"
            ),
            lidType = "Insulated Bowl Lid",
            isLeakproof = true,
            hasCupHolderFit = false,
            bestFor = "Hiking Lunches & Meal Prep",
            isNewDrop = false,
            isCustomisable = true
        )
    )

    // --- ACCESSORIES LIST ---
    val accessories = listOf(
        AccessoryItem("acc-boot-pink", "Silicone Protective Boot", "Boot", 8.00, allColors[0]),
        AccessoryItem("acc-boot-black", "Heavy-Duty Black Boot", "Boot", 8.00, allColors[9]),
        AccessoryItem("acc-topper-flower", "Retro Daisy Straw Topper", "Straw Topper", 6.00, allColors[0]),
        AccessoryItem("acc-topper-bear", "Winged Bear Straw Topper", "Straw Topper", 6.00, allColors[8]),
        AccessoryItem("acc-straws-pack", "Reusable Glass & Tritan Straws (4-Pack)", "Straws", 12.00, allColors[2]),
        AccessoryItem("acc-strap-carry", "Crossbody Carry Strap & Sleeve", "Handle Strap", 18.00, allColors[4])
    )

    // --- COMMUNITY STORIES FEED ---
    val communityPosts = listOf(
        CommunityPost(
            id = "post-1",
            username = "mountain_chloe",
            userAvatar = "C",
            location = "Yosemite National Park",
            caption = "Sunrise coffee hits different at 7,000 ft with my Rose Quartz Quencher ✨ Hydration on lock for the 10-mile trek! #BuiltForLife #MyStanley",
            likesCount = 3420,
            taggedProduct = "Quencher H2.0 40 oz · Rose Quartz",
            tagColor = "#E8B2B5",
            category = "Outdoors",
            imageRes = R.drawable.img_hero_quencher_1787140600919
        ),
        CommunityPost(
            id = "post-2",
            username = "desk_aesthetic_tom",
            userAvatar = "T",
            location = "London Tech Hub",
            caption = "Monday morning workflow essential. Laser-engraved monogram keeps desk mix-ups impossible ☕️ Stanley Trigger-Action mug keeping cold brew iced.",
            likesCount = 1850,
            taggedProduct = "Trigger-Action Travel Mug · Cream",
            tagColor = "#EAE6DF",
            category = "Coffee",
            imageRes = R.drawable.img_lifestyle_desk_1787140624846
        ),
        CommunityPost(
            id = "post-3",
            username = "overland_sam",
            userAvatar = "S",
            location = "Banff Alberta",
            caption = "Basecamp sunset setup. The 16qt cooler held ice solid across a 3-day backcountry trail run. Unbeatable durability.",
            likesCount = 2940,
            taggedProduct = "Adventure Cooler 16 qt · Hammertone Green",
            tagColor = "#1E3A2B",
            category = "Adventure",
            imageRes = R.drawable.img_outdoor_campfire_1787140612278
        )
    )

    // --- CARE GUIDES ---
    val careSteps = listOf(
        CareGuideStep("1. Separate All Parts", "Remove the lid, pop out the reusable straw, and unscrew the FlowState™ rotating cover.", "ic_disassemble"),
        CareGuideStep("2. Dishwasher or Hand Wash", "Place all components on the top rack of your dishwasher or wash with warm soapy water.", "ic_wash"),
        CareGuideStep("3. Deep Clean Gasket & Straw", "Use a soft bottle brush to gently clean inside the straw tube and around the rubber lid seal.", "ic_brush"),
        CareGuideStep("4. Air Dry Thoroughly", "Allow all parts to dry completely in a ventilated dish rack before reassembling to preserve fresh taste.", "ic_dry")
    )

    // --- QUIZ QUESTIONS ---
    val quizQuestions = listOf(
        QuizQuestion(
            id = 1,
            title = "What is your main daily ritual?",
            subtitle = "Where will your Stanley spend most of its time?",
            options = listOf(
                QuizOption("Desk & Work", "Hydration during calls and computer sessions", "laptop", "Work"),
                QuizOption("Gym & Fitness", "High-intensity sweat sessions and spin class", "fitness_center", "Gym"),
                QuizOption("Commuting & Car", "Fits right into car cup holders for road trips", "directions_car", "Travel"),
                QuizOption("Outdoor Trails", "Hiking, camping, and mountain backcountry", "hiking", "Hiking")
            )
        ),
        QuizQuestion(
            id = 2,
            title = "How do you prefer to drink?",
            subtitle = "Choose your sip style",
            options = listOf(
                QuizOption("Reusable Straw", "Easiest sipping without tipping your head back", "local_bar", "Straw"),
                QuizOption("Flip Straw", "Quick flip for intense active workouts", "sports_score", "Flip lid"),
                QuizOption("Trigger Push-Button", "One-handed leakproof button operation for hot drinks", "touch_app", "Trigger"),
                QuizOption("Direct Open Cup", "Classic mouth rim for camp coffee & soups", "coffee", "Direct")
            )
        ),
        QuizQuestion(
            id = 3,
            title = "How much liquid do you need?",
            subtitle = "Pick your capacity target",
            options = listOf(
                QuizOption("12 – 16 oz", "Compact coffee & espresso size", "height", "A little"),
                QuizOption("30 oz", "Balanced medium all-day hydration", "water_drop", "Medium"),
                QuizOption("40 oz", "The Icon! Maximum hydration with fewer refills", "local_drink", "All day")
            )
        ),
        QuizQuestion(
            id = 4,
            title = "What is your personal style aesthetic?",
            subtitle = "Match your vibe",
            options = listOf(
                QuizOption("Pastel & Floral", "Soft Rose Quartz, Seafoam & cheerful hues", "palette", "Colourful"),
                QuizOption("Minimal Neutral", "Cream, Charcoal, and subtle monochrome elegance", "auto_awesome", "Minimal"),
                QuizOption("Classic Heritage", "Hammertone Green and rugged outdoor steel", "terrain", "Outdoor")
            )
        )
    )

    // --- ROOM DAO METHODS ---
    val registeredStanleys: Flow<List<RegisteredStanleyEntity>> = dao.getAllRegistered()
    val savedDesigns: Flow<List<SavedDesignEntity>> = dao.getAllSavedDesigns()
    val cartItems: Flow<List<CartItemEntity>> = dao.getCartItems()
    val wishlistItems: Flow<List<WishlistItemEntity>> = dao.getWishlistItems()

    suspend fun registerStanley(
        productName: String,
        size: String,
        colorName: String,
        colorHex: String,
        customText: String = "",
        nickname: String = "My Stanley"
    ) {
        val randomSerial = "STN1913-" + (100000..999999).random()
        dao.insertRegistered(
            RegisteredStanleyEntity(
                productName = productName,
                size = size,
                colorName = colorName,
                colorHex = colorHex,
                serialNumber = randomSerial,
                isEngraved = customText.isNotEmpty(),
                customText = customText,
                nickname = nickname
            )
        )
    }

    suspend fun saveDesign(state: CustomizationState, title: String) {
        dao.insertDesign(
            SavedDesignEntity(
                designTitle = title,
                productName = state.selectedProduct.name,
                size = state.selectedSize,
                colorName = state.selectedColor.name,
                colorHex = state.selectedColor.hexCode,
                text = state.engravingText.ifEmpty { state.monogramInitials },
                graphicType = state.graphicType,
                bootColorName = state.bootColor?.name ?: "None",
                strawTopper = state.strawTopper
            )
        )
    }

    suspend fun addToCart(customization: CustomizationState, quantity: Int = 1) {
        val text = customization.engravingText.ifEmpty { customization.monogramInitials.ifEmpty { customization.jerseyNumber } }
        dao.insertCartItem(
            CartItemEntity(
                productId = customization.selectedProduct.id,
                productName = customization.selectedProduct.name,
                size = customization.selectedSize,
                colorName = customization.selectedColor.name,
                colorHex = customization.selectedColor.hexCode,
                engravingText = text,
                graphicType = customization.graphicType,
                bootColorName = customization.bootColor?.name ?: "",
                strawTopper = customization.strawTopper,
                price = customization.calculateTotalPrice(),
                quantity = quantity
            )
        )
    }

    suspend fun toggleWishlist(product: StanleyProduct, color: StanleyColor) {
        dao.insertWishlistItem(
            WishlistItemEntity(
                productId = product.id,
                productName = product.name,
                size = "40 oz",
                colorName = color.name,
                colorHex = color.hexCode,
                price = product.price
            )
        )
    }

    suspend fun removeCartItem(id: Long) = dao.deleteCartItem(id)
    suspend fun clearCart() = dao.clearCart()

    fun getTodayHydration(dateString: String = getTodayDateString()): Flow<Int?> =
        dao.getTotalHydrationForDate(dateString)

    fun getTodayHydrationLogs(dateString: String = getTodayDateString()): Flow<List<HydrationLogEntity>> =
        dao.getHydrationLogsForDate(dateString)

    suspend fun logHydration(amountMl: Int) {
        dao.insertHydrationLog(
            HydrationLogEntity(
                amountMl = amountMl,
                dateString = getTodayDateString()
            )
        )
    }

    fun getTodayDateString(): String {
        return SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
    }
}

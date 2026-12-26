package com.example.shopgrad

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import com.example.shopgrad.ui.components.AppBottomBar
import com.example.shopgrad.ui.components.AppScreen
import com.example.shopgrad.ui.components.CartSheet
import com.example.shopgrad.ui.components.ProductDetailSheet
import com.example.shopgrad.ui.screens.AuthScreen
import com.example.shopgrad.ui.screens.CategoriesScreen
import com.example.shopgrad.ui.screens.CheckoutScreen
import com.example.shopgrad.ui.screens.FavoritesScreen
import com.example.shopgrad.ui.screens.HomeScreen
import com.example.shopgrad.ui.screens.OrdersScreen
import com.example.shopgrad.ui.screens.ProfileScreen
import com.example.shopgrad.ui.screens.SettingsScreen
import com.example.shopgrad.ui.screens.SplashScreen
import com.example.shopgrad.ui.theme.ShopGradTheme
import com.example.shopgrad.viewmodel.ShopViewModel

enum class NavigationDestination {
    MAIN_TABS,
    CHECKOUT,
    ORDERS,
    SETTINGS,
    AUTH
}

class MainActivity : ComponentActivity() {
    private val viewModel: ShopViewModel by viewModels()

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val darkMode by viewModel.darkMode.collectAsState()

            ShopGradTheme(darkTheme = darkMode) {
                MainAppContent(viewModel = viewModel)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppContent(viewModel: ShopViewModel) {
    var currentTab by remember { mutableStateOf(AppScreen.HOME) }
    var destination by remember { mutableStateOf(NavigationDestination.MAIN_TABS) }
    var authReturnDestination by remember { mutableStateOf<NavigationDestination?>(null) }
    var showSplash by remember { mutableStateOf(true) }

    val goToCheckout = {
        if (viewModel.currentUser.value == null) {
            authReturnDestination = NavigationDestination.CHECKOUT
            destination = NavigationDestination.AUTH
        } else {
            destination = NavigationDestination.CHECKOUT
        }
    }

    val favorites by viewModel.favorites.collectAsState()
    val cart by viewModel.cart.collectAsState()
    val isCartOpen by viewModel.isCartOpen.collectAsState()
    val selectedProduct by viewModel.selectedProductForDetail.collectAsState()

    val cartSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val detailSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    // Handle Hardware Back Button
    BackHandler(enabled = destination != NavigationDestination.MAIN_TABS || currentTab != AppScreen.HOME) {
        if (destination != NavigationDestination.MAIN_TABS) {
            destination = NavigationDestination.MAIN_TABS
        } else if (currentTab != AppScreen.HOME) {
            currentTab = AppScreen.HOME
        }
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .testTag("main_scaffold"),
        bottomBar = {
            if (!showSplash && destination == NavigationDestination.MAIN_TABS) {
                AppBottomBar(
                    currentScreen = currentTab,
                    favoritesCount = favorites.size,
                    onNavigate = { screen -> currentTab = screen }
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (showSplash) {
                SplashScreen(onFinished = { showSplash = false })
            } else when (destination) {
                NavigationDestination.MAIN_TABS -> {
                    when (currentTab) {
                        AppScreen.HOME -> HomeScreen(
                            viewModel = viewModel,
                            onOpenCart = { viewModel.openCart() }
                        )

                        AppScreen.CATEGORIES -> CategoriesScreen(
                            categories = viewModel.categories,
                            onSelectCategory = { categoryId ->
                                viewModel.selectCategory(categoryId)
                                currentTab = AppScreen.HOME
                            }
                        )

                        AppScreen.FAVORITES -> FavoritesScreen(
                            viewModel = viewModel,
                            onNavigateToShop = { currentTab = AppScreen.HOME }
                        )

                        AppScreen.PROFILE -> ProfileScreen(
                            viewModel = viewModel,
                            onNavigateToOrders = { destination = NavigationDestination.ORDERS },
                            onNavigateToWishlist = { currentTab = AppScreen.FAVORITES },
                            onNavigateToSettings = { destination = NavigationDestination.SETTINGS },
                            onNavigateToAuth = { destination = NavigationDestination.AUTH }
                        )
                    }
                }

                NavigationDestination.CHECKOUT -> CheckoutScreen(
                    viewModel = viewModel,
                    onNavigateBack = { destination = NavigationDestination.MAIN_TABS },
                    onContinueShopping = {
                        destination = NavigationDestination.MAIN_TABS
                        currentTab = AppScreen.HOME
                    }
                )

                NavigationDestination.ORDERS -> OrdersScreen(
                    viewModel = viewModel,
                    onNavigateBack = { destination = NavigationDestination.MAIN_TABS },
                    onStartShopping = {
                        destination = NavigationDestination.MAIN_TABS
                        currentTab = AppScreen.HOME
                    }
                )

                NavigationDestination.SETTINGS -> SettingsScreen(
                    viewModel = viewModel,
                    onNavigateBack = { destination = NavigationDestination.MAIN_TABS },
                    onNavigateToAuth = { destination = NavigationDestination.AUTH }
                )

                NavigationDestination.AUTH -> AuthScreen(
                    viewModel = viewModel,
                    onNavigateBack = {
                        authReturnDestination = null
                        destination = NavigationDestination.MAIN_TABS
                    },
                    onAuthSuccess = {
                        destination = authReturnDestination ?: NavigationDestination.MAIN_TABS
                        authReturnDestination = null
                    }
                )
            }
        }

        // Cart Drawer / Modal Bottom Sheet
        if (isCartOpen) {
            CartSheet(
                cart = cart,
                sheetState = cartSheetState,
                onDismiss = { viewModel.closeCart() },
                onUpdateQuantity = { id, delta -> viewModel.updateCartQuantity(id, delta) },
                onRemoveItem = { id -> viewModel.removeFromCart(id) },
                onClearCart = { viewModel.clearCart() },
                onCheckout = {
                    viewModel.closeCart()
                    goToCheckout()
                }
            )
        }

        // Product Detail Modal Bottom Sheet
        if (selectedProduct != null) {
            ProductDetailSheet(
                product = selectedProduct,
                isFavorite = favorites.contains(selectedProduct?.id ?: -1),
                sheetState = detailSheetState,
                onDismiss = { viewModel.closeProductDetail() },
                onToggleFavorite = { selectedProduct?.let { viewModel.toggleFavorite(it.id) } },
                onAddToCart = { qty -> selectedProduct?.let { viewModel.addToCart(it, qty) } },
                onBuyNow = { qty ->
                    selectedProduct?.let {
                        viewModel.addToCart(it, qty)
                        goToCheckout()
                    }
                }
            )
        }
    }
}

package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.ProductRepository
import com.example.model.NavigationTab
import com.example.ui.components.CustomizeProductDialog
import com.example.ui.components.MagicBottomNav
import com.example.ui.components.MagicHeader
import com.example.ui.screens.CartScreen
import com.example.ui.screens.CatalogScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.MundoMagicoViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MundoMagicoApp()
            }
        }
    }
}

@Composable
fun MundoMagicoApp(
    viewModel: MundoMagicoViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.feedbackMessage) {
        uiState.feedbackMessage?.let { message ->
            snackbarHostState.showSnackbar(message)
            viewModel.clearFeedback()
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            MagicHeader(
                cartCount = uiState.totalCartCount,
                onCartClick = { viewModel.selectTab(NavigationTab.CART) }
            )
        },
        bottomBar = {
            MagicBottomNav(
                currentTab = uiState.currentTab,
                cartCount = uiState.totalCartCount,
                onTabSelected = { viewModel.selectTab(it) }
            )
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            AnimatedContent(
                targetState = uiState.currentTab,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "tab_transition"
            ) { tab ->
                when (tab) {
                    NavigationTab.HOME -> {
                        HomeScreen(
                            products = uiState.filteredProducts,
                            selectedCategory = uiState.selectedCategory,
                            onCategorySelected = { viewModel.selectCategory(it) },
                            onAddToCart = { viewModel.startCustomizingProduct(it) },
                            onOrderWhatsApp = { product ->
                                viewModel.orderSingleProductViaWhatsApp(context, product)
                            },
                            onProductClick = { viewModel.startCustomizingProduct(it) },
                            onInstagramClick = {
                                viewModel.openSocialLink(
                                    context,
                                    "https://instagram.com/${ProductRepository.INSTAGRAM_HANDLE.removePrefix("@")}"
                                )
                            },
                            onFacebookClick = {
                                viewModel.openSocialLink(
                                    context,
                                    "https://facebook.com/${ProductRepository.FACEBOOK_PAGE}"
                                )
                            },
                            onWhatsAppClick = {
                                viewModel.openSocialLink(
                                    context,
                                    "https://wa.me/${ProductRepository.WHATSAPP_NUMBER}?text=Ol%C3%A1%20Mundo%20M%C3%A1gico!%20Gostaria%20de%20tirar%20uma%20d%C3%BAvida%20sobre%20encomendas."
                                )
                            }
                        )
                    }

                    NavigationTab.CATALOG -> {
                        CatalogScreen(
                            products = uiState.filteredProducts,
                            selectedCategory = uiState.selectedCategory,
                            searchQuery = uiState.searchQuery,
                            onCategorySelected = { viewModel.selectCategory(it) },
                            onSearchQueryChange = { viewModel.updateSearchQuery(it) },
                            onAddToCart = { viewModel.startCustomizingProduct(it) },
                            onOrderWhatsApp = { product ->
                                viewModel.orderSingleProductViaWhatsApp(context, product)
                            },
                            onProductClick = { viewModel.startCustomizingProduct(it) }
                        )
                    }

                    NavigationTab.CART -> {
                        CartScreen(
                            cartItems = uiState.cartItems,
                            clientName = uiState.clientName,
                            eventDateOrCity = uiState.eventDateOrCity,
                            totalCount = uiState.totalCartCount,
                            formattedTotal = uiState.formattedTotalCartValue,
                            onUpdateQuantity = { id, delta ->
                                viewModel.updateCartItemQuantity(id, delta)
                            },
                            onRemoveItem = { id ->
                                viewModel.removeCartItem(id)
                            },
                            onClearCart = { viewModel.clearCart() },
                            onClientDetailsChange = { name, date ->
                                viewModel.updateClientDetails(name, date)
                            },
                            onCheckoutWhatsApp = {
                                viewModel.checkoutCartViaWhatsApp(context)
                            },
                            onExploreProducts = {
                                viewModel.selectTab(NavigationTab.CATALOG)
                            }
                        )
                    }

                    NavigationTab.PROFILE -> {
                        ProfileScreen(
                            onInstagramClick = {
                                viewModel.openSocialLink(
                                    context,
                                    "https://instagram.com/${ProductRepository.INSTAGRAM_HANDLE.removePrefix("@")}"
                                )
                            },
                            onFacebookClick = {
                                viewModel.openSocialLink(
                                    context,
                                    "https://facebook.com/${ProductRepository.FACEBOOK_PAGE}"
                                )
                            },
                            onWhatsAppClick = {
                                viewModel.openSocialLink(
                                    context,
                                    "https://wa.me/${ProductRepository.WHATSAPP_NUMBER}?text=Ol%C3%A1%20Mundo%20M%C3%A1gico!%20Gostaria%20de%20falar%20com%20o%20atendimento."
                                )
                            }
                        )
                    }
                }
            }

            // Customization Dialog Modal
            uiState.customizingProduct?.let { product ->
                CustomizeProductDialog(
                    product = product,
                    onDismiss = { viewModel.dismissCustomizingProduct() },
                    onAddToCart = { prod, qty, name, age, notes ->
                        viewModel.addToCart(prod, qty, name, age, notes)
                    },
                    onOrderWhatsApp = { prod, name, age, notes ->
                        viewModel.orderSingleProductViaWhatsApp(context, prod, name, age, notes)
                        viewModel.dismissCustomizingProduct()
                    }
                )
            }
        }
    }
}

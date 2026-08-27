package com.example.viewmodel

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.lifecycle.ViewModel
import com.example.data.ProductRepository
import com.example.model.CartItem
import com.example.model.NavigationTab
import com.example.model.Product
import com.example.model.ProductCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

data class ShopUiState(
    val currentTab: NavigationTab = NavigationTab.HOME,
    val selectedCategory: ProductCategory = ProductCategory.ALL,
    val searchQuery: String = "",
    val cartItems: List<CartItem> = emptyList(),
    val customizingProduct: Product? = null,
    val clientName: String = "",
    val eventDateOrCity: String = "",
    val feedbackMessage: String? = null
) {
    val totalCartCount: Int
        get() = cartItems.sumOf { it.quantity }

    val totalCartValue: Double
        get() = cartItems.sumOf { it.subtotal }

    val formattedTotalCartValue: String
        get() = String.format("R$ %.2f", totalCartValue).replace(".", ",")

    val filteredProducts: List<Product>
        get() = ProductRepository.products.filter { product ->
            val matchesCategory = (selectedCategory == ProductCategory.ALL || product.category == selectedCategory)
            val matchesSearch = searchQuery.isBlank() ||
                    product.name.contains(searchQuery, ignoreCase = true) ||
                    product.description.contains(searchQuery, ignoreCase = true) ||
                    product.category.displayName.contains(searchQuery, ignoreCase = true)
            matchesCategory && matchesSearch
        }
}

class MundoMagicoViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ShopUiState())
    val uiState: StateFlow<ShopUiState> = _uiState.asStateFlow()

    fun selectTab(tab: NavigationTab) {
        _uiState.update { it.copy(currentTab = tab) }
    }

    fun selectCategory(category: ProductCategory) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun startCustomizingProduct(product: Product) {
        _uiState.update { it.copy(customizingProduct = product) }
    }

    fun dismissCustomizingProduct() {
        _uiState.update { it.copy(customizingProduct = null) }
    }

    fun addToCart(
        product: Product,
        quantity: Int = 1,
        customName: String = "",
        customAgeOrDate: String = "",
        customNotes: String = ""
    ) {
        _uiState.update { state ->
            val existingIndex = state.cartItems.indexOfFirst {
                it.product.id == product.id &&
                        it.customName == customName &&
                        it.customAgeOrDate == customAgeOrDate
            }

            val updatedCart = if (existingIndex >= 0) {
                state.cartItems.toMutableList().apply {
                    val existing = this[existingIndex]
                    this[existingIndex] = existing.copy(quantity = existing.quantity + quantity)
                }
            } else {
                state.cartItems + CartItem(
                    product = product,
                    quantity = quantity,
                    customName = customName,
                    customAgeOrDate = customAgeOrDate,
                    customNotes = customNotes
                )
            }

            state.copy(
                cartItems = updatedCart,
                customizingProduct = null,
                feedbackMessage = "${product.name} adicionado ao carrinho!"
            )
        }
    }

    fun updateCartItemQuantity(cartItemId: String, delta: Int) {
        _uiState.update { state ->
            val updated = state.cartItems.mapNotNull { item ->
                if (item.id == cartItemId) {
                    val newQty = item.quantity + delta
                    if (newQty > 0) item.copy(quantity = newQty) else null
                } else {
                    item
                }
            }
            state.copy(cartItems = updated)
        }
    }

    fun removeCartItem(cartItemId: String) {
        _uiState.update { state ->
            state.copy(
                cartItems = state.cartItems.filterNot { it.id == cartItemId },
                feedbackMessage = "Item removido do carrinho."
            )
        }
    }

    fun clearCart() {
        _uiState.update { it.copy(cartItems = emptyList()) }
    }

    fun updateClientDetails(name: String, eventDate: String) {
        _uiState.update { it.copy(clientName = name, eventDateOrCity = eventDate) }
    }

    fun clearFeedback() {
        _uiState.update { it.copy(feedbackMessage = null) }
    }

    fun orderSingleProductViaWhatsApp(
        context: Context,
        product: Product,
        customName: String = "",
        customAge: String = "",
        notes: String = ""
    ) {
        val message = buildString {
            append("Olá *Mundo Mágico*! ✨\n")
            append("Gostaria de encomendar o seguinte item personalizado:\n\n")
            append("🌸 *Produto:* ${product.name}\n")
            append("💰 *Valor:* ${product.formattedPrice}\n")
            if (customName.isNotBlank()) {
                append("👤 *Nome para personalização:* $customName\n")
            }
            if (customAge.isNotBlank()) {
                append("🎂 *Idade / Data da Festa:* $customAge\n")
            }
            if (notes.isNotBlank()) {
                append("📝 *Observações/Tema:* $notes\n")
            }
            append("\nQual é o prazo de entrega e formas de pagamento? Obrigado(a)!")
        }

        launchWhatsApp(context, message)
    }

    fun checkoutCartViaWhatsApp(context: Context) {
        val state = _uiState.value
        if (state.cartItems.isEmpty()) {
            Toast.makeText(context, "Seu carrinho está vazio!", Toast.LENGTH_SHORT).show()
            return
        }

        val message = buildString {
            append("✨ *NOVO PEDIDO - MUNDO MÁGICO PERSONALIZADOS* ✨\n\n")
            append("Olá! Gostaria de fazer o pedido dos itens abaixo:\n\n")

            state.cartItems.forEachIndexed { index, item ->
                append("${index + 1}. *${item.quantity}x ${item.product.name}*\n")
                append("   • Subtotal: ${item.formattedSubtotal}\n")
                if (item.customName.isNotBlank()) {
                    append("   • Nome: ${item.customName}\n")
                }
                if (item.customAgeOrDate.isNotBlank()) {
                    append("   • Idade/Data: ${item.customAgeOrDate}\n")
                }
                if (item.customNotes.isNotBlank()) {
                    append("   • Obs: ${item.customNotes}\n")
                }
                append("\n")
            }

            append("━━━━━━━━━━━━━━━━━━\n")
            append("🛍️ *Total de itens:* ${state.totalCartCount}\n")
            append("💵 *TOTAL:* ${state.formattedTotalCartValue}\n")
            if (state.clientName.isNotBlank()) {
                append("👤 *Cliente:* ${state.clientName}\n")
            }
            if (state.eventDateOrCity.isNotBlank()) {
                append("📅 *Data do Evento / Cidade:* ${state.eventDateOrCity}\n")
            }
            append("\nPoderiam confirmar a disponibilidade e o valor do frete? Muito obrigado(a)! 💕")
        }

        launchWhatsApp(context, message)
    }

    fun openSocialLink(context: Context, url: String) {
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "Não foi possível abrir o link", Toast.LENGTH_SHORT).show()
        }
    }

    private fun launchWhatsApp(context: Context, message: String) {
        try {
            val encodedMessage = URLEncoder.encode(message, StandardCharsets.UTF_8.toString())
            val whatsappUrl = "https://wa.me/${ProductRepository.WHATSAPP_NUMBER}?text=$encodedMessage"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(whatsappUrl)).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "Abrindo link no navegador...", Toast.LENGTH_SHORT).show()
        }
    }
}

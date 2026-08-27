package com.example.model

import androidx.annotation.DrawableRes

enum class ProductCategory(val displayName: String, val iconName: String) {
    ALL("Todos", "sparkles"),
    CAKE_TOPPER("Topos de Bolo", "cake"),
    GIFT_BOXES("Caixinhas & Lembrancinhas", "gift"),
    TABLE_CENTER("Centros de Mesa", "star"),
    MUGS_GIFTS("Canecas & Brindes", "mug"),
    SPECIAL_DATES("Datas Especiais", "cookie"),
    BAGS("Sacolas & Papelaria", "bag")
}

data class Product(
    val id: String,
    val name: String,
    val price: Double,
    val category: ProductCategory,
    val description: String,
    @DrawableRes val imageRes: Int? = null,
    val iconKey: String = "gift",
    val badge: String? = null,
    val rating: Float = 4.9f,
    val reviewCount: Int = 48,
    val minQuantity: Int = 1,
    val leadTimeDays: Int = 5
) {
    val formattedPrice: String
        get() = String.format("R$ %.2f", price).replace(".", ",")
}

data class CartItem(
    val id: String = java.util.UUID.randomUUID().toString(),
    val product: Product,
    val quantity: Int = 1,
    val customName: String = "",
    val customAgeOrDate: String = "",
    val customNotes: String = ""
) {
    val subtotal: Double
        get() = product.price * quantity

    val formattedSubtotal: String
        get() = String.format("R$ %.2f", subtotal).replace(".", ",")
}

enum class NavigationTab(val title: String) {
    HOME("Início"),
    CATALOG("Catálogo"),
    CART("Carrinho"),
    PROFILE("Ateliê")
}

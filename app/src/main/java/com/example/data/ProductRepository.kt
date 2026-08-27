package com.example.data

import com.example.R
import com.example.model.Product
import com.example.model.ProductCategory

object ProductRepository {

    val products: List<Product> = listOf(
        Product(
            id = "prod_1",
            name = "Topo de Bolo - Unicórnio Mágico",
            price = 39.90,
            category = ProductCategory.CAKE_TOPPER,
            description = "Lindo topo de bolo em camadas 3D com detalhes em lamicote dourado, flores de papel e glitter. Personalizado com nome e idade.",
            imageRes = R.drawable.img_product_unicorn,
            iconKey = "cake",
            badge = "Mais Pedido ✨",
            rating = 5.0f,
            reviewCount = 94
        ),
        Product(
            id = "prod_2",
            name = "Caixinhas Personalizadas - Safari",
            price = 39.90,
            category = ProductCategory.GIFT_BOXES,
            description = "Kit com caixas milk, pirâmide e sushi com apliques em relevo 3D de leãozinho, girafa e elefantinho em papel offset 180g.",
            imageRes = R.drawable.img_product_safari,
            iconKey = "gift",
            badge = "Destaque 🦁",
            rating = 4.9f,
            reviewCount = 76
        ),
        Product(
            id = "prod_3",
            name = "Centro de Mesa Temático",
            price = 45.00,
            category = ProductCategory.TABLE_CENTER,
            description = "Centro de mesa decorativo com suporte para balão ou varetas, laço de cetim luxo com chaton brilhante e personagem em destaque.",
            imageRes = null,
            iconKey = "star",
            badge = "Novidade ⭐",
            rating = 4.8f,
            reviewCount = 52
        ),
        Product(
            id = "prod_4",
            name = "Porta Bis - Páscoa Encantada",
            price = 15.90,
            category = ProductCategory.SPECIAL_DATES,
            description = "Embalagem charmosa para 2 chocolates Bis, com orelhinhas de coelho e mensagem especial de Páscoa e carinho.",
            imageRes = null,
            iconKey = "cookie",
            badge = "Promoção 🐰",
            rating = 4.9f,
            reviewCount = 38
        ),
        Product(
            id = "prod_5",
            name = "Canecas Personalizadas",
            price = 35.00,
            category = ProductCategory.MUGS_GIFTS,
            description = "Caneca de porcelana resinada premium 325ml com estampa mágica de alta definição que não desbota. Acompanha caixinha de presente.",
            imageRes = R.drawable.img_product_mug,
            iconKey = "mug",
            badge = "Presente 🎁",
            rating = 5.0f,
            reviewCount = 112
        ),
        Product(
            id = "prod_6",
            name = "Sacolas Personalizadas - Batizado",
            price = 25.00,
            category = ProductCategory.BAGS,
            description = "Sacolas delicadas em papel fosco com alças de cetim e anjinho com detalhes dourados. Ideal para lembrancinhas de batizado e crisma.",
            imageRes = null,
            iconKey = "bag",
            badge = "Delicado 🕊️",
            rating = 4.9f,
            reviewCount = 63
        ),
        Product(
            id = "prod_7",
            name = "Kit Festa Completo - Princesas",
            price = 89.90,
            category = ProductCategory.GIFT_BOXES,
            description = "Kit luxo com 20 itens: 5 Caixas Milk, 5 Caixas Pirâmide, 5 Caixas Bala e 5 Tubetes decorados com laços e pedrarias finas.",
            imageRes = null,
            iconKey = "sparkles",
            badge = "Kit Luxo 👑",
            rating = 5.0f,
            reviewCount = 45
        ),
        Product(
            id = "prod_8",
            name = "Etiquetas Escolares Personalizadas",
            price = 22.00,
            category = ProductCategory.BAGS,
            description = "Cartela com 60 etiquetas vinílicas impermeáveis, resistentes à água e micro-ondas com nome, série e tema favorito.",
            imageRes = null,
            iconKey = "sparkles",
            badge = "Volta às Aulas 📚",
            rating = 4.8f,
            reviewCount = 89
        )
    )

    const val WHATSAPP_NUMBER = "5511999999999"
    const val INSTAGRAM_HANDLE = "@mundomagicopersonalizados"
    const val FACEBOOK_PAGE = "mundomagicopersonalizados"
}

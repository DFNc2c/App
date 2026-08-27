package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.CartItem
import com.example.ui.components.getProductIcon
import com.example.ui.theme.MagicCardBorder
import com.example.ui.theme.MagicGreen
import com.example.ui.theme.MagicPink
import com.example.ui.theme.MagicPinkSoft
import com.example.ui.theme.MagicTextDark
import com.example.ui.theme.MagicTextMedium
import com.example.ui.theme.MagicTextMuted

@Composable
fun CartScreen(
    cartItems: List<CartItem>,
    clientName: String,
    eventDateOrCity: String,
    totalCount: Int,
    formattedTotal: String,
    onUpdateQuantity: (String, Int) -> Unit,
    onRemoveItem: (String) -> Unit,
    onClearCart: () -> Unit,
    onClientDetailsChange: (String, String) -> Unit,
    onCheckoutWhatsApp: () -> Unit,
    onExploreProducts: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (cartItems.isEmpty()) {
        // Empty Cart View
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(Color(0xFFFAFBFC))
                .padding(24.dp)
                .testTag("empty_cart_view"),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(90.dp)
                    .clip(CircleShape)
                    .background(MagicPinkSoft),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.ShoppingCart,
                    contentDescription = "Carrinho Vazio",
                    tint = MagicPink,
                    modifier = Modifier.size(44.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Seu carrinho está vazio",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = MagicTextDark,
                    fontSize = 18.sp
                )
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Explore nossos personalizados e adicione os itens perfeitos para a sua festa!",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = MagicTextMedium,
                    textAlign = TextAlign.Center
                ),
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = onExploreProducts,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MagicPink,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.testTag("btn_explore_from_cart")
            ) {
                Icon(imageVector = Icons.Default.ShoppingBag, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Ver Catálogo de Produtos", fontWeight = FontWeight.SemiBold)
            }
        }
    } else {
        // Active Cart List
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .background(Color(0xFFFAFBFC))
                .testTag("cart_items_list"),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Cart Header with Clear option
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Itens no Carrinho ($totalCount)",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = MagicTextDark
                        )
                    )

                    OutlinedButton(
                        onClick = onClearCart,
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                        modifier = Modifier.height(30.dp)
                    ) {
                        Text(
                            text = "Limpar",
                            fontSize = 11.sp,
                            color = MagicPink
                        )
                    }
                }
            }

            // Cart Items
            items(cartItems, key = { it.id }) { item ->
                CartItemRow(
                    item = item,
                    onIncrease = { onUpdateQuantity(item.id, 1) },
                    onDecrease = { onUpdateQuantity(item.id, -1) },
                    onRemove = { onRemoveItem(item.id) }
                )
            }

            // Customization Details for WhatsApp message
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .border(1.dp, MagicCardBorder, RoundedCornerShape(16.dp)),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp)
                    ) {
                        Text(
                            text = "👤 Dados para Contato / Encomenda",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = MagicPink
                            ),
                            modifier = Modifier.padding(bottom = 10.dp)
                        )

                        OutlinedTextField(
                            value = clientName,
                            onValueChange = { onClientDetailsChange(it, eventDateOrCity) },
                            label = { Text("Seu Nome") },
                            placeholder = { Text("Ex: Juliana Silva") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("cart_client_name_input"),
                            shape = RoundedCornerShape(10.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = MagicPink,
                                focusedLabelColor = MagicPink
                            ),
                            singleLine = true
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = eventDateOrCity,
                            onValueChange = { onClientDetailsChange(clientName, it) },
                            label = { Text("Data do Evento e/ou CEP/Cidade") },
                            placeholder = { Text("Ex: 10/11 - São Paulo/SP") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("cart_event_date_input"),
                            shape = RoundedCornerShape(10.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = MagicPink,
                                focusedLabelColor = MagicPink
                            ),
                            singleLine = true
                        )
                    }
                }
            }

            // Order Summary & Checkout Button
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .border(1.dp, MagicCardBorder, RoundedCornerShape(16.dp)),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Text(
                            text = "Resumo do Pedido",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = MagicTextDark
                            ),
                            modifier = Modifier.padding(bottom = 8.dp)
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Quantidade total de itens:", color = MagicTextMedium, fontSize = 13.sp)
                            Text("$totalCount un.", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Prazo médio de confecção:", color = MagicTextMedium, fontSize = 13.sp)
                            Text("5 a 7 dias úteis", fontWeight = FontWeight.Medium, fontSize = 13.sp)
                        }

                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 10.dp),
                            color = MagicCardBorder
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Total Estimado:",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = MagicTextDark
                                )
                            )
                            Text(
                                text = formattedTotal,
                                style = MaterialTheme.typography.headlineSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = MagicPink
                                )
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Big WhatsApp Checkout Button
                        Button(
                            onClick = onCheckoutWhatsApp,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("btn_checkout_whatsapp"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MagicGreen,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Chat,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Finalizar Pedido no WhatsApp",
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "✨ Você será redirecionado para o WhatsApp com seu pedido pronto para envio e confirmação de frete.",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MagicTextMuted,
                                fontSize = 11.sp,
                                textAlign = TextAlign.Center
                            ),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
fun CartItemRow(
    item: CartItem,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit,
    onRemove: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .border(1.dp, MagicCardBorder, RoundedCornerShape(14.dp)),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top
            ) {
                // Product Thumbnail
                if (item.product.imageRes != null) {
                    Image(
                        painter = painterResource(id = item.product.imageRes),
                        contentDescription = item.product.name,
                        modifier = Modifier
                            .size(60.dp)
                            .clip(RoundedCornerShape(10.dp)),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .size(60.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFFF7F3F5)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = getProductIcon(item.product.iconKey),
                            contentDescription = null,
                            tint = Color(0xFFD1B2BE),
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                // Product details
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = item.product.name,
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = MagicTextDark,
                            fontSize = 13.5.sp
                        )
                    )

                    Text(
                        text = item.product.formattedPrice + " cada",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MagicTextMedium,
                            fontSize = 11.5.sp
                        )
                    )

                    if (item.customName.isNotBlank()) {
                        Text(
                            text = "👤 Nome: ${item.customName}",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MagicPink,
                                fontWeight = FontWeight.Medium,
                                fontSize = 11.5.sp
                            )
                        )
                    }

                    if (item.customAgeOrDate.isNotBlank()) {
                        Text(
                            text = "🎂 Idade/Data: ${item.customAgeOrDate}",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MagicTextMedium,
                                fontSize = 11.sp
                            )
                        )
                    }
                }

                // Delete Button
                IconButton(
                    onClick = onRemove,
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.DeleteOutline,
                        contentDescription = "Remover",
                        tint = Color(0xFFE57373),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 8.dp),
                color = Color(0xFFF8F4F6)
            )

            // Quantity and Subtotal Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Stepper
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFF7F3F5))
                        .padding(horizontal = 4.dp, vertical = 2.dp)
                ) {
                    IconButton(
                        onClick = onDecrease,
                        modifier = Modifier.size(26.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Remove,
                            contentDescription = "Diminuir",
                            tint = MagicPink,
                            modifier = Modifier.size(14.dp)
                        )
                    }

                    Text(
                        text = "${item.quantity}",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = MagicTextDark
                        ),
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )

                    IconButton(
                        onClick = onIncrease,
                        modifier = Modifier.size(26.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Aumentar",
                            tint = MagicPink,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }

                Text(
                    text = "Subtotal: ${item.formattedSubtotal}",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = MagicPink,
                        fontSize = 13.5.sp
                    )
                )
            }
        }
    }
}

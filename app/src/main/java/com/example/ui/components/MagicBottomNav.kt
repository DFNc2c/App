package com.example.ui.components

import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.NavigationTab
import com.example.ui.theme.MagicPink
import com.example.ui.theme.MagicPinkSoft
import com.example.ui.theme.MagicTextMuted

@Composable
fun MagicBottomNav(
    currentTab: NavigationTab,
    cartCount: Int,
    onTabSelected: (NavigationTab) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationBar(
        modifier = modifier.testTag("bottom_navigation_bar"),
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 6.dp
    ) {
        // Tab Início
        NavigationBarItem(
            selected = currentTab == NavigationTab.HOME,
            onClick = { onTabSelected(NavigationTab.HOME) },
            icon = {
                Icon(
                    imageVector = if (currentTab == NavigationTab.HOME) Icons.Filled.Home else Icons.Outlined.Home,
                    contentDescription = "Início",
                    modifier = Modifier.size(22.dp)
                )
            },
            label = {
                Text(
                    text = "Início",
                    fontSize = 11.sp,
                    fontWeight = if (currentTab == NavigationTab.HOME) FontWeight.Bold else FontWeight.Normal
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = MagicPink,
                selectedTextColor = MagicPink,
                indicatorColor = MagicPinkSoft,
                unselectedIconColor = MagicTextMuted,
                unselectedTextColor = MagicTextMuted
            ),
            modifier = Modifier.testTag("nav_tab_home")
        )

        // Tab Catálogo
        NavigationBarItem(
            selected = currentTab == NavigationTab.CATALOG,
            onClick = { onTabSelected(NavigationTab.CATALOG) },
            icon = {
                Icon(
                    imageVector = if (currentTab == NavigationTab.CATALOG) Icons.Filled.Inventory2 else Icons.Outlined.Inventory2,
                    contentDescription = "Catálogo",
                    modifier = Modifier.size(22.dp)
                )
            },
            label = {
                Text(
                    text = "Catálogo",
                    fontSize = 11.sp,
                    fontWeight = if (currentTab == NavigationTab.CATALOG) FontWeight.Bold else FontWeight.Normal
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = MagicPink,
                selectedTextColor = MagicPink,
                indicatorColor = MagicPinkSoft,
                unselectedIconColor = MagicTextMuted,
                unselectedTextColor = MagicTextMuted
            ),
            modifier = Modifier.testTag("nav_tab_catalog")
        )

        // Tab Carrinho
        NavigationBarItem(
            selected = currentTab == NavigationTab.CART,
            onClick = { onTabSelected(NavigationTab.CART) },
            icon = {
                BadgedBox(
                    badge = {
                        if (cartCount > 0) {
                            Badge(
                                containerColor = MagicPink,
                                contentColor = Color.White,
                                modifier = Modifier.offset(x = (-4).dp, y = 4.dp)
                            ) {
                                Text(
                                    text = "$cartCount",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                ) {
                    Icon(
                        imageVector = if (currentTab == NavigationTab.CART) Icons.Filled.ShoppingCart else Icons.Outlined.ShoppingCart,
                        contentDescription = "Carrinho",
                        modifier = Modifier.size(22.dp)
                    )
                }
            },
            label = {
                Text(
                    text = "Carrinho",
                    fontSize = 11.sp,
                    fontWeight = if (currentTab == NavigationTab.CART) FontWeight.Bold else FontWeight.Normal
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = MagicPink,
                selectedTextColor = MagicPink,
                indicatorColor = MagicPinkSoft,
                unselectedIconColor = MagicTextMuted,
                unselectedTextColor = MagicTextMuted
            ),
            modifier = Modifier.testTag("nav_tab_cart")
        )

        // Tab Perfil / Ateliê
        NavigationBarItem(
            selected = currentTab == NavigationTab.PROFILE,
            onClick = { onTabSelected(NavigationTab.PROFILE) },
            icon = {
                Icon(
                    imageVector = if (currentTab == NavigationTab.PROFILE) Icons.Filled.Person else Icons.Outlined.Person,
                    contentDescription = "Ateliê",
                    modifier = Modifier.size(22.dp)
                )
            },
            label = {
                Text(
                    text = "Ateliê",
                    fontSize = 11.sp,
                    fontWeight = if (currentTab == NavigationTab.PROFILE) FontWeight.Bold else FontWeight.Normal
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = MagicPink,
                selectedTextColor = MagicPink,
                indicatorColor = MagicPinkSoft,
                unselectedIconColor = MagicTextMuted,
                unselectedTextColor = MagicTextMuted
            ),
            modifier = Modifier.testTag("nav_tab_profile")
        )
    }
}

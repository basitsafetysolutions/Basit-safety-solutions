package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.components.HeaderBar
import com.example.ui.components.WhatsAppFloatingButton
import com.example.ui.screens.*
import com.example.ui.theme.*
import com.example.ui.viewmodel.SafetyViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: SafetyViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                val context = LocalContext.current

                val currentTab by viewModel.currentTab.collectAsStateWithLifecycle()
                val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
                val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
                val selectedProduct by viewModel.selectedProduct.collectAsStateWithLifecycle()

                val filteredProducts by viewModel.filteredProducts.collectAsStateWithLifecycle()
                val featuredProducts by viewModel.featuredProducts.collectAsStateWithLifecycle()
                val allProducts by viewModel.allProducts.collectAsStateWithLifecycle()
                val inquiryItems by viewModel.inquiryItems.collectAsStateWithLifecycle()
                val cartCount by viewModel.cartCount.collectAsStateWithLifecycle()
                val quotationRequests by viewModel.quotationRequests.collectAsStateWithLifecycle()
                val configuredServices by viewModel.configuredServices.collectAsStateWithLifecycle()
                val allServices by viewModel.allServices.collectAsStateWithLifecycle()
                val companyInfo by viewModel.companyInfo.collectAsStateWithLifecycle()

                val isAdminUnlocked by viewModel.isAdminUnlocked.collectAsStateWithLifecycle()
                val editingProduct by viewModel.editingProduct.collectAsStateWithLifecycle()
                val lastSubmittedRef by viewModel.lastSubmittedRef.collectAsStateWithLifecycle()

                Scaffold(
                    topBar = {
                        HeaderBar(
                            searchQuery = searchQuery,
                            onSearchQueryChange = {
                                viewModel.setSearchQuery(it)
                                if (currentTab != "products") viewModel.setTab("products")
                            },
                            cartCount = cartCount,
                            isAdminUnlocked = isAdminUnlocked,
                            onCartClick = { viewModel.setTab("inquiry") },
                            onAccountClick = { viewModel.setTab("account") },
                            onAdminClick = { viewModel.setTab("admin") }
                        )
                    },
                    bottomBar = {
                        NavigationBar(
                            containerColor = BssNavyPrimary,
                            contentColor = Color.White,
                            tonalElevation = 8.dp,
                            modifier = Modifier.testTag("bottom_navigation_bar")
                        ) {
                            NavigationBarItem(
                                selected = currentTab == "home",
                                onClick = {
                                    viewModel.selectProduct(null)
                                    viewModel.setTab("home")
                                },
                                icon = { Icon(if (currentTab == "home") Icons.Filled.Home else Icons.Outlined.Home, contentDescription = "Home") },
                                label = { Text("Home", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = Color.White,
                                    selectedTextColor = Color.White,
                                    indicatorColor = BssRedPrimary,
                                    unselectedIconColor = Color.White.copy(alpha = 0.65f),
                                    unselectedTextColor = Color.White.copy(alpha = 0.65f)
                                ),
                                modifier = Modifier.testTag("nav_home")
                            )

                            NavigationBarItem(
                                selected = currentTab == "categories",
                                onClick = {
                                    viewModel.selectProduct(null)
                                    viewModel.setTab("categories")
                                },
                                icon = { Icon(if (currentTab == "categories") Icons.Filled.GridView else Icons.Outlined.GridView, contentDescription = "Categories") },
                                label = { Text("Categories", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = Color.White,
                                    selectedTextColor = Color.White,
                                    indicatorColor = BssRedPrimary,
                                    unselectedIconColor = Color.White.copy(alpha = 0.65f),
                                    unselectedTextColor = Color.White.copy(alpha = 0.65f)
                                ),
                                modifier = Modifier.testTag("nav_categories")
                            )

                            NavigationBarItem(
                                selected = currentTab == "products",
                                onClick = {
                                    viewModel.selectProduct(null)
                                    viewModel.setTab("products")
                                },
                                icon = { Icon(if (currentTab == "products") Icons.Filled.Inventory2 else Icons.Outlined.Inventory2, contentDescription = "Products") },
                                label = { Text("Products", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = Color.White,
                                    selectedTextColor = Color.White,
                                    indicatorColor = BssRedPrimary,
                                    unselectedIconColor = Color.White.copy(alpha = 0.65f),
                                    unselectedTextColor = Color.White.copy(alpha = 0.65f)
                                ),
                                modifier = Modifier.testTag("nav_products")
                            )

                            NavigationBarItem(
                                selected = currentTab == "inquiry",
                                onClick = {
                                    viewModel.selectProduct(null)
                                    viewModel.setTab("inquiry")
                                },
                                icon = {
                                    BadgedBox(
                                        badge = {
                                            if (cartCount > 0) {
                                                Badge(containerColor = BssRedPrimary, contentColor = Color.White) {
                                                    Text(cartCount.toString(), fontSize = 9.sp, fontWeight = FontWeight.Bold)
                                                }
                                            }
                                        }
                                    ) {
                                        Icon(if (currentTab == "inquiry") Icons.Filled.ReceiptLong else Icons.Outlined.ReceiptLong, contentDescription = "Inquiry")
                                    }
                                },
                                label = { Text("Inquiry", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = Color.White,
                                    selectedTextColor = Color.White,
                                    indicatorColor = BssRedPrimary,
                                    unselectedIconColor = Color.White.copy(alpha = 0.65f),
                                    unselectedTextColor = Color.White.copy(alpha = 0.65f)
                                ),
                                modifier = Modifier.testTag("nav_inquiry")
                            )

                            NavigationBarItem(
                                selected = currentTab == "account",
                                onClick = {
                                    viewModel.selectProduct(null)
                                    viewModel.setTab("account")
                                },
                                icon = { Icon(if (currentTab == "account") Icons.Filled.Business else Icons.Outlined.Business, contentDescription = "Account") },
                                label = { Text("Account", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = Color.White,
                                    selectedTextColor = Color.White,
                                    indicatorColor = BssRedPrimary,
                                    unselectedIconColor = Color.White.copy(alpha = 0.65f),
                                    unselectedTextColor = Color.White.copy(alpha = 0.65f)
                                ),
                                modifier = Modifier.testTag("nav_account")
                            )
                        }
                    },
                    floatingActionButton = {
                        // Persistent Floating WhatsApp Button
                        WhatsAppFloatingButton(
                            onClick = {
                                viewModel.launchWhatsApp(context, selectedProduct?.name)
                            }
                        )
                    },
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        // If a product is actively selected for Detail view
                        if (selectedProduct != null) {
                            ProductDetailScreen(
                                product = selectedProduct!!,
                                relatedProducts = allProducts.filter { it.category == selectedProduct!!.category },
                                onBackClick = { viewModel.selectProduct(null) },
                                onRequestQuoteClick = {
                                    viewModel.addToInquiry(selectedProduct!!)
                                    viewModel.selectProduct(null)
                                    viewModel.setTab("inquiry")
                                },
                                onWhatsAppClick = { viewModel.launchWhatsApp(context, selectedProduct!!.name) },
                                onCallClick = { viewModel.launchPhoneCall(context) },
                                onSelectRelatedProduct = { viewModel.selectProduct(it) }
                            )
                        } else {
                            // Otherwise render current tab screen
                            when (currentTab) {
                                "home" -> HomeScreen(
                                    featuredProducts = featuredProducts,
                                    configuredServices = configuredServices,
                                    onExploreProductsClick = { viewModel.setTab("products") },
                                    onRequestQuoteClick = { viewModel.setTab("inquiry") },
                                    onCategoryClick = { category ->
                                        viewModel.setSelectedCategory(category)
                                        viewModel.setTab("products")
                                    },
                                    onProductClick = { product -> viewModel.selectProduct(product) },
                                    onAddInquiry = { product ->
                                        viewModel.addToInquiry(product)
                                        viewModel.setTab("inquiry")
                                    },
                                    onWhatsAppClick = { product -> viewModel.launchWhatsApp(context, product?.name) },
                                    onCallClick = { viewModel.launchPhoneCall(context) },
                                    onWebsiteClick = { viewModel.launchWebsite(context) }
                                )

                                "categories" -> CategoriesScreen(
                                    onCategoryClick = { category ->
                                        viewModel.setSelectedCategory(category)
                                        viewModel.setTab("products")
                                    }
                                )

                                "products" -> ProductsScreen(
                                    products = filteredProducts,
                                    selectedCategory = selectedCategory,
                                    searchQuery = searchQuery,
                                    onCategorySelected = { viewModel.setSelectedCategory(it) },
                                    onProductClick = { product -> viewModel.selectProduct(product) },
                                    onAddInquiry = { product ->
                                        viewModel.addToInquiry(product)
                                        viewModel.setTab("inquiry")
                                    },
                                    onWhatsAppClick = { product -> viewModel.launchWhatsApp(context, product.name) },
                                    onResetFilters = {
                                        viewModel.setSelectedCategory("All")
                                        viewModel.setSearchQuery("")
                                    }
                                )

                                "inquiry" -> InquiryCartScreen(
                                    inquiryItems = inquiryItems,
                                    lastSubmittedRef = lastSubmittedRef,
                                    onUpdateQuantity = { item, qty -> viewModel.updateInquiryQuantity(item, qty) },
                                    onRemoveItem = { item -> viewModel.removeInquiryItem(item) },
                                    onSubmitQuotation = { name, company, phone, wa, email, city, loc, req ->
                                        viewModel.submitQuotationRequest(name, company, phone, wa, email, city, loc, req) {
                                            // Callback on success handled via lastSubmittedRef state
                                        }
                                    },
                                    onClearSubmittedRef = { viewModel.clearLastSubmittedRef() },
                                    onWhatsAppFollowup = { ref ->
                                        viewModel.launchWhatsApp(context, "Quotation Inquiry Ref: $ref")
                                    },
                                    onCallFollowup = { viewModel.launchPhoneCall(context) },
                                    onBrowseProductsClick = { viewModel.setTab("products") }
                                )

                                "account" -> AccountContactScreen(
                                    companyInfo = companyInfo,
                                    quotationRequests = quotationRequests,
                                    onCallClick = { viewModel.launchPhoneCall(context) },
                                    onWhatsAppClick = { viewModel.launchWhatsApp(context) },
                                    onWebsiteClick = { viewModel.launchWebsite(context) },
                                    onAdminAccessClick = { viewModel.setTab("admin") }
                                )

                                "admin" -> AdminDashboardScreen(
                                    isAdminUnlocked = isAdminUnlocked,
                                    allProducts = allProducts,
                                    quotationRequests = quotationRequests,
                                    allServices = allServices,
                                    companyInfo = companyInfo,
                                    editingProduct = editingProduct,
                                    onUnlock = { pin -> viewModel.unlockAdmin(pin) },
                                    onLock = { viewModel.lockAdmin() },
                                    onStartAddProduct = {
                                        viewModel.startEditingProduct(
                                            com.example.data.model.Product(
                                                name = "",
                                                category = "Fire Fighting Equipment",
                                                brand = "Basit Safety",
                                                productCode = "BSS-${(100..999).random()}",
                                                shortDescription = "",
                                                fullDescription = "",
                                                specifications = "",
                                                applications = "",
                                                availability = "In Stock",
                                                certification = "CE Certified"
                                            )
                                        )
                                    },
                                    onStartEditProduct = { product -> viewModel.startEditingProduct(product) },
                                    onSaveProduct = { product -> viewModel.saveProduct(product) },
                                    onDeleteProduct = { product -> viewModel.deleteProduct(product) },
                                    onUpdateQuotationStatus = { id, status -> viewModel.updateQuotationStatus(id, status) },
                                    onToggleService = { service -> viewModel.toggleServiceConfiguration(service) },
                                    onUpdateCompanyInfo = { info -> viewModel.updateCompanyInfo(info) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

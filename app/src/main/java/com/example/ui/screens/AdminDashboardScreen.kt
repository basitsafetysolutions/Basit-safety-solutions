package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.*
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminDashboardScreen(
    isAdminUnlocked: Boolean,
    allProducts: List<Product>,
    quotationRequests: List<QuotationRequest>,
    allServices: List<CompanyService>,
    companyInfo: CompanyInfo?,
    editingProduct: Product?,
    onUnlock: (String) -> Boolean,
    onLock: () -> Unit,
    onStartAddProduct: () -> Unit,
    onStartEditProduct: (Product) -> Unit,
    onSaveProduct: (Product) -> Unit,
    onDeleteProduct: (Product) -> Unit,
    onUpdateQuotationStatus: (Int, String) -> Unit,
    onToggleService: (CompanyService) -> Unit,
    onUpdateCompanyInfo: (CompanyInfo) -> Unit,
    modifier: Modifier = Modifier
) {
    var pinInput by remember { mutableStateOf("") }
    var pinError by remember { mutableStateOf<String?>(null) }

    var selectedAdminTab by remember { mutableStateOf(0) } // 0: Products, 1: Inquiries, 2: Services & Info

    // Unlocked Admin View vs PIN Lock View
    if (!isAdminUnlocked) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = modifier
                .fillMaxSize()
                .background(BssBgLight)
                .padding(24.dp)
        ) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(24.dp)
                ) {
                    Icon(
                        Icons.Outlined.Lock,
                        contentDescription = null,
                        tint = BssRedPrimary,
                        modifier = Modifier.size(48.dp)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Admin Security Portal",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = BssTextDark
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Enter Administrator Security PIN to manage products & inquiries (Default PIN: 1234)",
                        fontSize = 12.sp,
                        color = BssTextMuted,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    if (pinError != null) {
                        Text(
                            text = pinError!!,
                            color = BssRedPrimary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                    }

                    OutlinedTextField(
                        value = pinInput,
                        onValueChange = { pinInput = it; pinError = null },
                        label = { Text("Enter PIN") },
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.NumberPassword,
                            imeAction = ImeAction.Done
                        ),
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("admin_pin_input")
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = {
                            if (!onUnlock(pinInput)) {
                                pinError = "Invalid PIN. Try '1234'"
                            } else {
                                pinInput = ""
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = BssRedPrimary),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(46.dp)
                            .testTag("admin_pin_submit_button")
                    ) {
                        Text("UNLOCK ADMIN DASHBOARD", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    } else {
        // UNLOCKED DASHBOARD
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(BssBgLight)
        ) {
            // Admin Top Header
            Surface(
                color = BssNavyPrimary,
                tonalElevation = 4.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.AdminPanelSettings, contentDescription = null, tint = BssRedPrimary)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Admin Management Portal",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = Color.White
                        )
                    }

                    IconButton(onClick = onLock) {
                        Icon(Icons.Default.Lock, contentDescription = "Lock", tint = Color.White)
                    }
                }
            }

            // Sub Navigation Bar for Admin
            TabRow(
                selectedTabIndex = selectedAdminTab,
                containerColor = Color.White,
                contentColor = BssRedPrimary
            ) {
                Tab(
                    selected = selectedAdminTab == 0,
                    onClick = { selectedAdminTab = 0 },
                    text = { Text("Products (${allProducts.size})", fontWeight = FontWeight.Bold, fontSize = 12.sp) }
                )
                Tab(
                    selected = selectedAdminTab == 1,
                    onClick = { selectedAdminTab = 1 },
                    text = { Text("Inquiries (${quotationRequests.size})", fontWeight = FontWeight.Bold, fontSize = 12.sp) }
                )
                Tab(
                    selected = selectedAdminTab == 2,
                    onClick = { selectedAdminTab = 2 },
                    text = { Text("Services & Info", fontWeight = FontWeight.Bold, fontSize = 12.sp) }
                )
            }

            // Tab 0: Manage Products
            if (selectedAdminTab == 0) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Product Catalog Management",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = BssTextDark
                            )

                            Button(
                                onClick = onStartAddProduct,
                                colors = ButtonDefaults.buttonColors(containerColor = BssRedPrimary),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.testTag("add_product_button")
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Text("ADD PRODUCT", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            items(allProducts) { product ->
                                Card(
                                    shape = RoundedCornerShape(12.dp),
                                    colors = CardDefaults.cardColors(containerColor = Color.White),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(12.dp)
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                                Surface(shape = RoundedCornerShape(4.dp), color = BssRedPrimary, contentColor = Color.White) {
                                                    Text(product.brand, fontSize = 9.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp))
                                                }
                                                Surface(shape = RoundedCornerShape(4.dp), color = BssNavySecondary, contentColor = Color.White) {
                                                    Text(product.productCode, fontSize = 9.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp))
                                                }
                                                if (product.isFeatured) {
                                                    Surface(shape = RoundedCornerShape(4.dp), color = BssAmberCert, contentColor = Color.White) {
                                                        Text("FEATURED", fontSize = 9.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp))
                                                    }
                                                }
                                            }

                                            Spacer(modifier = Modifier.height(4.dp))

                                            Text(product.name, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = BssTextDark)
                                            Text(product.category, fontSize = 11.sp, color = BssTextMuted)
                                        }

                                        Row {
                                            IconButton(onClick = { onStartEditProduct(product) }) {
                                                Icon(Icons.Outlined.Edit, contentDescription = "Edit", tint = BssNavyPrimary)
                                            }
                                            IconButton(onClick = { onDeleteProduct(product) }) {
                                                Icon(Icons.Outlined.Delete, contentDescription = "Delete", tint = BssRedPrimary)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Tab 1: Manage Inquiries
            if (selectedAdminTab == 1) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "Customer Quotation Inquiries",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = BssTextDark
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    if (quotationRequests.isEmpty()) {
                        Text("No inquiries received yet.", color = BssTextMuted, fontSize = 13.sp)
                    } else {
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            items(quotationRequests) { req ->
                                Card(
                                    shape = RoundedCornerShape(12.dp),
                                    colors = CardDefaults.cardColors(containerColor = Color.White),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(14.dp)) {
                                        Row(
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Text(req.referenceNo, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp, color = BssNavyPrimary)
                                            Text(req.status, fontWeight = FontWeight.Bold, fontSize = 11.sp, color = BssRedPrimary)
                                        }

                                        Spacer(modifier = Modifier.height(6.dp))

                                        Text("${req.customerName} - ${req.companyName}", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        Text("Phone: ${req.phone} | City: ${req.city}", fontSize = 12.sp, color = BssTextMuted)

                                        Spacer(modifier = Modifier.height(8.dp))

                                        Surface(
                                            shape = RoundedCornerShape(6.dp),
                                            color = BssBgLight,
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Text(
                                                text = req.itemsSummary,
                                                fontSize = 11.sp,
                                                color = BssTextDark,
                                                modifier = Modifier.padding(8.dp)
                                            )
                                        }

                                        Spacer(modifier = Modifier.height(10.dp))

                                        // Status Update Action Buttons
                                        Row(
                                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            listOf("New", "In Progress", "Quotation Sent", "Completed").forEach { status ->
                                                val isCurrent = req.status == status
                                                Button(
                                                    onClick = { onUpdateQuotationStatus(req.id, status) },
                                                    colors = ButtonDefaults.buttonColors(
                                                        containerColor = if (isCurrent) BssRedPrimary else BssNavySecondary
                                                    ),
                                                    contentPadding = PaddingValues(horizontal = 6.dp, vertical = 2.dp),
                                                    modifier = Modifier.weight(1f)
                                                ) {
                                                    Text(status, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Tab 2: Manage Services & Info
            if (selectedAdminTab == 2) {
                val scrollState = rememberScrollState()
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(scrollState)
                        .padding(16.dp)
                ) {
                    Text(
                        text = "Configured Services",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = BssTextDark
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    allServices.forEach { service ->
                        Card(
                            shape = RoundedCornerShape(10.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.padding(12.dp)
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(service.title, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                    Text(service.description, fontSize = 11.sp, color = BssTextMuted)
                                }

                                Switch(
                                    checked = service.isConfiguredByAdmin,
                                    onCheckedChange = { onToggleService(service) },
                                    colors = SwitchDefaults.colors(checkedThumbColor = BssRedPrimary)
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    // Product Add/Edit Dialog
    if (editingProduct != null) {
        var name by remember { mutableStateOf(editingProduct.name) }
        var category by remember { mutableStateOf(editingProduct.category) }
        var brand by remember { mutableStateOf(editingProduct.brand) }
        var productCode by remember { mutableStateOf(editingProduct.productCode) }
        var shortDescription by remember { mutableStateOf(editingProduct.shortDescription) }
        var fullDescription by remember { mutableStateOf(editingProduct.fullDescription) }
        var specifications by remember { mutableStateOf(editingProduct.specifications) }
        var applications by remember { mutableStateOf(editingProduct.applications) }
        var certification by remember { mutableStateOf(editingProduct.certification) }
        var isFeatured by remember { mutableStateOf(editingProduct.isFeatured) }

        AlertDialog(
            onDismissRequest = { onSaveProduct(editingProduct) },
            title = { Text(if (editingProduct.id == 0) "Add Safety Product" else "Edit Product", fontWeight = FontWeight.Bold) },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                ) {
                    OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Product Name") }, modifier = Modifier.fillMaxWidth())
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(value = category, onValueChange = { category = it }, label = { Text("Category") }, modifier = Modifier.fillMaxWidth())
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(value = brand, onValueChange = { brand = it }, label = { Text("Brand") }, modifier = Modifier.fillMaxWidth())
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(value = productCode, onValueChange = { productCode = it }, label = { Text("Product Code") }, modifier = Modifier.fillMaxWidth())
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(value = shortDescription, onValueChange = { shortDescription = it }, label = { Text("Short Description") }, modifier = Modifier.fillMaxWidth())
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(value = fullDescription, onValueChange = { fullDescription = it }, label = { Text("Full Description") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(value = specifications, onValueChange = { specifications = it }, label = { Text("Specifications") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(value = applications, onValueChange = { applications = it }, label = { Text("Applications") }, modifier = Modifier.fillMaxWidth())
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(value = certification, onValueChange = { certification = it }, label = { Text("Certification") }, modifier = Modifier.fillMaxWidth())
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = isFeatured, onCheckedChange = { isFeatured = it })
                        Text("Featured Product", fontSize = 13.sp)
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onSaveProduct(
                            editingProduct.copy(
                                name = name,
                                category = category,
                                brand = brand,
                                productCode = productCode,
                                shortDescription = shortDescription,
                                fullDescription = fullDescription,
                                specifications = specifications,
                                applications = applications,
                                certification = certification,
                                isFeatured = isFeatured
                            )
                        )
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = BssRedPrimary)
                ) {
                    Text("Save")
                }
            },
            dismissButton = {
                TextButton(onClick = { onSaveProduct(editingProduct) }) {
                    Text("Cancel")
                }
            }
        )
    }
}

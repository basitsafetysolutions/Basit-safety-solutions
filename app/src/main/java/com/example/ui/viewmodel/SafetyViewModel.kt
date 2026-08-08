package com.example.ui.viewmodel

import android.app.Application
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.db.SafetyDatabase
import com.example.data.model.*
import com.example.data.repository.SafetyRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class SafetyViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: SafetyRepository

    val companyPhone = "03218444798"
    val companyWhatsApp = "03218444798"
    val companyWebsite = "http://www.basitsafetysolutions.com"

    init {
        val database = SafetyDatabase.getDatabase(application)
        repository = SafetyRepository(database.safetyDao())
    }

    // --- Search & Filters ---
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _selectedProduct = MutableStateFlow<Product?>(null)
    val selectedProduct: StateFlow<Product?> = _selectedProduct.asStateFlow()

    // --- Selected Tab ---
    private val _currentTab = MutableStateFlow("home") // "home", "categories", "products", "inquiry", "account", "admin"
    val currentTab: StateFlow<String> = _currentTab.asStateFlow()

    // --- Admin State ---
    private val _isAdminUnlocked = MutableStateFlow(false)
    val isAdminUnlocked: StateFlow<Boolean> = _isAdminUnlocked.asStateFlow()

    private val _editingProduct = MutableStateFlow<Product?>(null)
    val editingProduct: StateFlow<Product?> = _editingProduct.asStateFlow()

    private val _lastSubmittedRef = MutableStateFlow<String?>(null)
    val lastSubmittedRef: StateFlow<String?> = _lastSubmittedRef.asStateFlow()

    // --- Data Streams ---
    val companyInfo: StateFlow<CompanyInfo?> = repository.companyInfo
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val featuredProducts: StateFlow<List<Product>> = repository.featuredProducts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allProducts: StateFlow<List<Product>> = repository.allProducts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val inquiryItems: StateFlow<List<InquiryItem>> = repository.inquiryItems
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val quotationRequests: StateFlow<List<QuotationRequest>> = repository.allQuotationRequests
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val configuredServices: StateFlow<List<CompanyService>> = repository.configuredServices
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allServices: StateFlow<List<CompanyService>> = repository.allServices
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    @OptIn(ExperimentalCoroutinesApi::class)
    val filteredProducts: StateFlow<List<Product>> = combine(_searchQuery, _selectedCategory, repository.allProducts) { query, category, list ->
        list.filter { product ->
            val matchesQuery = query.isBlank() ||
                    product.name.contains(query, ignoreCase = true) ||
                    product.productCode.contains(query, ignoreCase = true) ||
                    product.brand.contains(query, ignoreCase = true) ||
                    product.category.contains(query, ignoreCase = true) ||
                    product.specifications.contains(query, ignoreCase = true)

            val matchesCategory = category == "All" || product.category.equals(category, ignoreCase = true)

            matchesQuery && matchesCategory
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val cartCount: StateFlow<Int> = inquiryItems.map { items -> items.sumOf { it.quantity } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)


    // --- Actions ---
    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setSelectedCategory(category: String) {
        _selectedCategory.value = category
    }

    fun selectProduct(product: Product?) {
        _selectedProduct.value = product
    }

    fun setTab(tab: String) {
        _currentTab.value = tab
    }

    fun unlockAdmin(pin: String): Boolean {
        if (pin == "1234" || pin == "0321") {
            _isAdminUnlocked.value = true
            return true
        }
        return false
    }

    fun lockAdmin() {
        _isAdminUnlocked.value = false
    }

    fun startEditingProduct(product: Product?) {
        _editingProduct.value = product
    }

    fun addToInquiry(product: Product, quantity: Int = 1) {
        viewModelScope.launch {
            repository.addToInquiry(product, quantity)
        }
    }

    fun updateInquiryQuantity(item: InquiryItem, newQty: Int) {
        viewModelScope.launch {
            if (newQty <= 0) {
                repository.removeInquiryItem(item.id)
            } else {
                repository.updateInquiryItem(item.copy(quantity = newQty))
            }
        }
    }

    fun removeInquiryItem(item: InquiryItem) {
        viewModelScope.launch {
            repository.removeInquiryItem(item.id)
        }
    }

    fun clearInquiryCart() {
        viewModelScope.launch {
            repository.clearInquiryCart()
        }
    }

    fun submitQuotationRequest(
        customerName: String,
        companyName: String,
        phone: String,
        whatsapp: String,
        email: String,
        city: String,
        deliveryLocation: String,
        requirements: String,
        onSuccess: (String) -> Unit
    ) {
        viewModelScope.launch {
            val items = inquiryItems.value
            if (items.isNotEmpty()) {
                val refNo = repository.submitQuotationRequest(
                    customerName = customerName,
                    companyName = companyName,
                    phone = phone,
                    whatsapp = whatsapp,
                    email = email,
                    city = city,
                    deliveryLocation = deliveryLocation,
                    requirements = requirements,
                    items = items
                )
                _lastSubmittedRef.value = refNo
                onSuccess(refNo)
            }
        }
    }

    fun clearLastSubmittedRef() {
        _lastSubmittedRef.value = null
    }

    // --- Admin Operations ---
    fun saveProduct(product: Product) {
        viewModelScope.launch {
            repository.saveProduct(product)
            _editingProduct.value = null
        }
    }

    fun deleteProduct(product: Product) {
        viewModelScope.launch {
            repository.deleteProduct(product)
        }
    }

    fun updateQuotationStatus(id: Int, status: String) {
        viewModelScope.launch {
            repository.updateQuotationStatus(id, status)
        }
    }

    fun toggleServiceConfiguration(service: CompanyService) {
        viewModelScope.launch {
            repository.updateService(service.copy(isConfiguredByAdmin = !service.isConfiguredByAdmin))
        }
    }

    fun updateCompanyInfo(info: CompanyInfo) {
        viewModelScope.launch {
            repository.updateCompanyInfo(info)
        }
    }


    // --- Intent Helpers ---
    fun launchWhatsApp(context: Context, productName: String? = null) {
        val number = companyWhatsApp.replace("+", "").replace(" ", "").trim()
        val message = if (!productName.isNullOrBlank()) {
            "Hello Basit Safety Solutions, I am interested in $productName. Please share the latest price and availability."
        } else {
            "Hello Basit Safety Solutions, I would like to inquire about your fire and safety products/services."
        }
        val encodedMsg = Uri.encode(message)
        val url = "https://api.whatsapp.com/send?phone=92${number.removePrefix("0")}&text=$encodedMsg"

        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            context.startActivity(intent)
        } catch (e: Exception) {
            val genericIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/92${number.removePrefix("0")}?text=$encodedMsg"))
            context.startActivity(genericIntent)
        }
    }

    fun launchPhoneCall(context: Context) {
        try {
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$companyPhone"))
            context.startActivity(intent)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun launchWebsite(context: Context) {
        try {
            val url = if (companyWebsite.startsWith("http")) companyWebsite else "http://$companyWebsite"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            context.startActivity(intent)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}

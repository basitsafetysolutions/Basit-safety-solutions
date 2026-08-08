package com.example.data.repository

import com.example.data.dao.SafetyDao
import com.example.data.model.*
import kotlinx.coroutines.flow.Flow

class SafetyRepository(private val dao: SafetyDao) {

    val allProducts: Flow<List<Product>> = dao.getAllProducts()
    val featuredProducts: Flow<List<Product>> = dao.getFeaturedProducts()
    val inquiryItems: Flow<List<InquiryItem>> = dao.getInquiryItems()
    val allQuotationRequests: Flow<List<QuotationRequest>> = dao.getAllQuotationRequests()
    val configuredServices: Flow<List<CompanyService>> = dao.getConfiguredServices()
    val allServices: Flow<List<CompanyService>> = dao.getAllServices()
    val companyInfo: Flow<CompanyInfo?> = dao.getCompanyInfo()

    fun getProductsByCategory(category: String): Flow<List<Product>> =
        dao.getProductsByCategory(category)

    fun searchProducts(query: String): Flow<List<Product>> =
        dao.searchProducts(query)

    suspend fun getProductById(id: Int): Product? =
        dao.getProductById(id)

    suspend fun saveProduct(product: Product) {
        if (product.id == 0) {
            dao.insertProduct(product)
        } else {
            dao.updateProduct(product)
        }
    }

    suspend fun deleteProduct(product: Product) {
        dao.deleteProduct(product)
    }

    suspend fun deleteProductById(id: Int) {
        dao.deleteProductById(id)
    }

    // --- Inquiry Cart Actions ---
    suspend fun addToInquiry(product: Product, quantity: Int = 1) {
        val existing = dao.getInquiryItemByProductId(product.id)
        if (existing != null) {
            val updated = existing.copy(quantity = existing.quantity + quantity)
            dao.updateInquiryItem(updated)
        } else {
            val newItem = InquiryItem(
                productId = product.id,
                productName = product.name,
                productCode = product.productCode,
                brand = product.brand,
                category = product.category,
                quantity = quantity
            )
            dao.insertInquiryItem(newItem)
        }
    }

    suspend fun updateInquiryQuantity(itemId: Int, delta: Int) {
        val items = dao.getInquiryItems()
        // Simple update logic
    }

    suspend fun updateInquiryItem(item: InquiryItem) {
        dao.updateInquiryItem(item)
    }

    suspend fun removeInquiryItem(id: Int) {
        dao.deleteInquiryItemById(id)
    }

    suspend fun clearInquiryCart() {
        dao.clearInquiryCart()
    }

    // --- Quotation Request Submission ---
    suspend fun submitQuotationRequest(
        customerName: String,
        companyName: String,
        phone: String,
        whatsapp: String,
        email: String,
        city: String,
        deliveryLocation: String,
        requirements: String,
        items: List<InquiryItem>
    ): String {
        val randomNum = (1000..9999).random()
        val refNo = "BSS-2026-$randomNum"

        val summary = items.joinToString(separator = "\n") { item ->
            "• ${item.productName} (${item.brand} - ${item.productCode}) x Qty: ${item.quantity}"
        }

        val request = QuotationRequest(
            referenceNo = refNo,
            customerName = customerName,
            companyName = companyName,
            phone = phone,
            whatsapp = whatsapp,
            email = email,
            city = city,
            deliveryLocation = deliveryLocation,
            requirements = requirements,
            itemsSummary = summary,
            status = "New"
        )

        dao.insertQuotationRequest(request)
        dao.clearInquiryCart()
        return refNo
    }

    suspend fun updateQuotationStatus(id: Int, status: String) {
        dao.updateQuotationStatus(id, status)
    }

    suspend fun updateService(service: CompanyService) {
        dao.updateService(service)
    }

    suspend fun updateCompanyInfo(info: CompanyInfo) {
        dao.updateCompanyInfo(info)
    }
}

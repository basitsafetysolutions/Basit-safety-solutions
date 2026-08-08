package com.example.data.dao

import androidx.room.*
import com.example.data.model.*
import kotlinx.coroutines.flow.Flow

@Dao
interface SafetyDao {

    // --- PRODUCTS ---
    @Query("SELECT * FROM products ORDER BY id DESC")
    fun getAllProducts(): Flow<List<Product>>

    @Query("SELECT * FROM products WHERE isFeatured = 1 ORDER BY id DESC")
    fun getFeaturedProducts(): Flow<List<Product>>

    @Query("SELECT * FROM products WHERE category = :category ORDER BY id DESC")
    fun getProductsByCategory(category: String): Flow<List<Product>>

    @Query("SELECT * FROM products WHERE id = :id LIMIT 1")
    suspend fun getProductById(id: Int): Product?

    @Query("SELECT * FROM products WHERE name LIKE '%' || :query || '%' OR productCode LIKE '%' || :query || '%' OR brand LIKE '%' || :query || '%' OR category LIKE '%' || :query || '%'")
    fun searchProducts(query: String): Flow<List<Product>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(product: Product): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProducts(products: List<Product>)

    @Update
    suspend fun updateProduct(product: Product)

    @Delete
    suspend fun deleteProduct(product: Product)

    @Query("DELETE FROM products WHERE id = :id")
    suspend fun deleteProductById(id: Int)


    // --- INQUIRY CART ---
    @Query("SELECT * FROM inquiry_items")
    fun getInquiryItems(): Flow<List<InquiryItem>>

    @Query("SELECT * FROM inquiry_items WHERE productId = :productId LIMIT 1")
    suspend fun getInquiryItemByProductId(productId: Int): InquiryItem?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertInquiryItem(item: InquiryItem)

    @Update
    suspend fun updateInquiryItem(item: InquiryItem)

    @Query("DELETE FROM inquiry_items WHERE id = :id")
    suspend fun deleteInquiryItemById(id: Int)

    @Query("DELETE FROM inquiry_items")
    suspend fun clearInquiryCart()


    // --- QUOTATION REQUESTS ---
    @Query("SELECT * FROM quotation_requests ORDER BY timestamp DESC")
    fun getAllQuotationRequests(): Flow<List<QuotationRequest>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuotationRequest(request: QuotationRequest): Long

    @Query("UPDATE quotation_requests SET status = :status WHERE id = :id")
    suspend fun updateQuotationStatus(id: Int, status: String)


    // --- COMPANY SERVICES ---
    @Query("SELECT * FROM company_services WHERE isConfiguredByAdmin = 1")
    fun getConfiguredServices(): Flow<List<CompanyService>>

    @Query("SELECT * FROM company_services")
    fun getAllServices(): Flow<List<CompanyService>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertServices(services: List<CompanyService>)

    @Update
    suspend fun updateService(service: CompanyService)


    // --- COMPANY INFO ---
    @Query("SELECT * FROM company_info WHERE id = 1 LIMIT 1")
    fun getCompanyInfo(): Flow<CompanyInfo?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun updateCompanyInfo(info: CompanyInfo)
}

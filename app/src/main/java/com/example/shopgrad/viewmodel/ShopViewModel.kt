package com.example.shopgrad.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.shopgrad.model.CartItem
import com.example.shopgrad.model.Category
import com.example.shopgrad.model.Order
import com.example.shopgrad.model.OrderStatus
import com.example.shopgrad.model.Product
import com.example.shopgrad.model.SampleData
import com.example.shopgrad.model.ShippingAddress
import com.example.shopgrad.model.User
import com.example.shopgrad.network.ApiResult
import com.example.shopgrad.network.ShopGradApi
import com.example.shopgrad.network.SignInResult
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

enum class CheckoutStep {
    SHIPPING,
    PAYMENT,
    CONFIRMATION
}

enum class OtpStatus {
    IDLE,
    CODE_SENT,
    VERIFIED,
    EXPIRED,
    LOCKED
}

enum class OtpSmsStatus {
    IDLE,
    SENDING,
    SENT,
    FAILED
}

data class OtpSession(
    val phone: String? = null,
    val expiresAtMillis: Long = 0L,
    val resendAvailableAtMillis: Long = 0L,
    val status: OtpStatus = OtpStatus.IDLE,
    val smsStatus: OtpSmsStatus = OtpSmsStatus.IDLE
)

enum class OtpVerificationResult {
    SUCCESS,
    WRONG_CODE,
    EXPIRED,
    LOCKED,
    NOT_REGISTERED,
    NO_PENDING_SESSION
}

private const val OTP_TTL_MILLIS = 5 * 60 * 1000L
private const val OTP_RESEND_COOLDOWN_MILLIS = 30 * 1000L

class ShopViewModel(app: Application) : AndroidViewModel(app) {

    private val prefs = app.getSharedPreferences("shopgrad_prefs", Application.MODE_PRIVATE)

    // Catalog state
    val categories: List<Category> = SampleData.categories
    private val _products = MutableStateFlow(SampleData.products)
    val products: StateFlow<List<Product>> = _products.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow<String?>(null)
    val selectedCategory: StateFlow<String?> = _selectedCategory.asStateFlow()

    val filteredProducts: StateFlow<List<Product>> = combine(
        _products,
        _searchQuery,
        _selectedCategory
    ) { allProducts, query, category ->
        allProducts.filter { product ->
            val matchesCategory = category == null || product.category.equals(category, ignoreCase = true)
            val matchesQuery = query.isBlank() || product.name.contains(query, ignoreCase = true) ||
                    product.description.contains(query, ignoreCase = true)
            matchesCategory && matchesQuery
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), SampleData.products)

    // Cart state
    private val _cart = MutableStateFlow<List<CartItem>>(
        listOf(
            CartItem(product = SampleData.products[0], quantity = 1),
            CartItem(product = SampleData.products[5], quantity = 1)
        )
    )
    val cart: StateFlow<List<CartItem>> = _cart.asStateFlow()

    val cartTotal: StateFlow<Double> = _cart.combine(_cart) { items, _ ->
        items.sumOf { it.product.price * it.quantity }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val cartItemCount: StateFlow<Int> = _cart.combine(_cart) { items, _ ->
        items.sumOf { it.quantity }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    // Favorites state
    private val _favorites = MutableStateFlow<Set<Int>>(setOf(108, 109, 61, 95))
    val favorites: StateFlow<Set<Int>> = _favorites.asStateFlow()

    // Auth & User state
    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()

    // Phone OTP state
    private val _otpSession = MutableStateFlow(OtpSession())
    val otpSession: StateFlow<OtpSession> = _otpSession.asStateFlow()

    private val _otpRequestError = MutableStateFlow<String?>(null)
    val otpRequestError: StateFlow<String?> = _otpRequestError.asStateFlow()

    // Orders state — loaded from the API for the signed-in user
    private val _orders = MutableStateFlow<List<Order>>(emptyList())
    val orders: StateFlow<List<Order>> = _orders.asStateFlow()

    // Checkout State
    private val _checkoutStep = MutableStateFlow(CheckoutStep.SHIPPING)
    val checkoutStep: StateFlow<CheckoutStep> = _checkoutStep.asStateFlow()

    private val _shippingInfo = MutableStateFlow(
        ShippingAddress(
            fullName = "Paul Lawu",
            address = "12 Independence Ave",
            city = "Accra",
            state = "Greater Accra",
            zipCode = "GA-183-4921",
            country = "Ghana",
            phone = "+233241234567"
        )
    )
    val shippingInfo: StateFlow<ShippingAddress> = _shippingInfo.asStateFlow()

    private val _isPaymentProcessing = MutableStateFlow(false)
    val isPaymentProcessing: StateFlow<Boolean> = _isPaymentProcessing.asStateFlow()

    private val _lastConfirmedOrder = MutableStateFlow<Order?>(null)
    val lastConfirmedOrder: StateFlow<Order?> = _lastConfirmedOrder.asStateFlow()

    // UI sheet & selection state
    private val _selectedProductForDetail = MutableStateFlow<Product?>(null)
    val selectedProductForDetail: StateFlow<Product?> = _selectedProductForDetail.asStateFlow()

    private val _isCartOpen = MutableStateFlow(false)
    val isCartOpen: StateFlow<Boolean> = _isCartOpen.asStateFlow()

    // Settings
    private val _darkMode = MutableStateFlow(false)
    val darkMode: StateFlow<Boolean> = _darkMode.asStateFlow()

    private val _notifications = MutableStateFlow(true)
    val notifications: StateFlow<Boolean> = _notifications.asStateFlow()

    private val _emailPromotions = MutableStateFlow(false)
    val emailPromotions: StateFlow<Boolean> = _emailPromotions.asStateFlow()

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun selectCategory(categoryId: String?) {
        _selectedCategory.value = categoryId
    }

    fun openProductDetail(product: Product) {
        _selectedProductForDetail.value = product
    }

    fun closeProductDetail() {
        _selectedProductForDetail.value = null
    }

    fun openCart() {
        _isCartOpen.value = true
    }

    fun closeCart() {
        _isCartOpen.value = false
    }

    // Cart actions
    fun addToCart(product: Product, quantity: Int = 1) {
        val current = _cart.value.toMutableList()
        val existingIndex = current.indexOfFirst { it.product.id == product.id }
        if (existingIndex >= 0) {
            val existing = current[existingIndex]
            current[existingIndex] = existing.copy(quantity = existing.quantity + quantity)
        } else {
            current.add(CartItem(product = product, quantity = quantity))
        }
        _cart.value = current
    }

    fun updateCartQuantity(productId: Int, delta: Int) {
        val current = _cart.value.toMutableList()
        val index = current.indexOfFirst { it.product.id == productId }
        if (index >= 0) {
            val item = current[index]
            val newQty = item.quantity + delta
            if (newQty <= 0) {
                current.removeAt(index)
            } else {
                current[index] = item.copy(quantity = newQty)
            }
            _cart.value = current
        }
    }

    fun removeFromCart(productId: Int) {
        _cart.value = _cart.value.filterNot { it.product.id == productId }
    }

    fun clearCart() {
        _cart.value = emptyList()
    }

    // Favorites actions
    fun toggleFavorite(productId: Int) {
        val current = _favorites.value.toMutableSet()
        if (current.contains(productId)) {
            current.remove(productId)
        } else {
            current.add(productId)
        }
        _favorites.value = current
    }

    fun isFavorite(productId: Int): Boolean {
        return _favorites.value.contains(productId)
    }

    fun clearFavorites() {
        _favorites.value = emptySet()
    }

    fun addAllFavoritesToCart() {
        val favProducts = SampleData.products.filter { _favorites.value.contains(it.id) }
        favProducts.forEach { addToCart(it) }
    }

    // Checkout actions
    fun updateShippingInfo(info: ShippingAddress) {
        _shippingInfo.value = info
    }

    fun setCheckoutStep(step: CheckoutStep) {
        _checkoutStep.value = step
    }

    fun processPayment(onComplete: () -> Unit) {
        val user = _currentUser.value ?: return
        viewModelScope.launch {
            _isPaymentProcessing.value = true
            delay(1500) // simulate Paystack gateway authorization

            val orderId = "ORD-${SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(Date())}"
            val total = _cart.value.sumOf { it.product.price * it.quantity } + 10.0 + (_cart.value.sumOf { it.product.price * it.quantity } * 0.12)
            val newOrder = Order(
                id = orderId,
                date = SimpleDateFormat("MMM dd, yyyy", Locale.US).format(Date()),
                status = OrderStatus.PROCESSING,
                total = total,
                itemsCount = _cart.value.sumOf { it.quantity },
                items = _cart.value,
                shippingAddress = _shippingInfo.value
            )

            // Persist the order on the server; fall back to the local copy if offline
            val savedOrder = when (val res = ShopGradApi.createOrder(
                userId = user.id,
                total = total,
                shippingAddress = _shippingInfo.value,
                items = _cart.value
            )) {
                is ApiResult.Success -> res.data
                is ApiResult.Error -> newOrder
            }

            _orders.value = listOf(savedOrder) + _orders.value
            _lastConfirmedOrder.value = savedOrder
            _cart.value = emptyList()
            _isPaymentProcessing.value = false
            _checkoutStep.value = CheckoutStep.CONFIRMATION
            onComplete()
        }
    }

    fun resetCheckout() {
        _checkoutStep.value = CheckoutStep.SHIPPING
        _lastConfirmedOrder.value = null
    }

    fun reorder(order: Order) {
        order.items.forEach { addToCart(it.product, it.quantity) }
        _isCartOpen.value = true
    }

    // Profile & Settings
    fun updateProfile(name: String, email: String, phone: String) {
        val user = _currentUser.value ?: return
        _currentUser.value = user.copy(name = name, email = email, phone = phone)
    }

    suspend fun saveProfile(name: String, email: String, phone: String): ApiResult<User> {
        val user = _currentUser.value ?: return ApiResult.Error(null, "Not signed in")
        return when (val res = ShopGradApi.updateProfile(user.id, name, email, phone)) {
            is ApiResult.Success -> {
                _currentUser.value = res.data
                res
            }
            is ApiResult.Error -> res
        }
    }

    suspend fun changePassword(currentPassword: String, newPassword: String): ApiResult<Unit> {
        val user = _currentUser.value ?: return ApiResult.Error(null, "Not signed in")
        return ShopGradApi.changePassword(user.id, currentPassword, newPassword)
    }

    suspend fun deleteAccount(): ApiResult<Unit> {
        val user = _currentUser.value ?: return ApiResult.Error(null, "Not signed in")
        return ShopGradApi.deleteAccount(user.id)
    }

    fun loadOrders() {
        val user = _currentUser.value ?: run {
            _orders.value = emptyList()
            return
        }
        viewModelScope.launch {
            when (val res = ShopGradApi.getOrders(user.id)) {
                is ApiResult.Success -> _orders.value = res.data
                is ApiResult.Error -> Unit
            }
        }
    }

    fun toggleDarkMode(enable: Boolean) {
        _darkMode.value = enable
        prefs.edit().putBoolean("dark_mode", enable).apply()
    }

    fun toggleNotifications(enable: Boolean) {
        _notifications.value = enable
        prefs.edit().putBoolean("notifications", enable).apply()
    }

    fun toggleEmailPromotions(enable: Boolean) {
        _emailPromotions.value = enable
        prefs.edit().putBoolean("email_promotions", enable).apply()
    }

    suspend fun toggleTwoFactor(enable: Boolean): ApiResult<Boolean> {
        val user = _currentUser.value ?: return ApiResult.Error(null, "Not signed in")
        return when (val res = ShopGradApi.toggleTwoFactor(user.id, enable)) {
            is ApiResult.Success -> {
                _currentUser.value = user.copy(twoFactorEnabled = res.data)
                res
            }
            is ApiResult.Error -> res
        }
    }

    suspend fun signUp(name: String, email: String, password: String, phone: String): ApiResult<User> {
        return when (val res = ShopGradApi.signUp(name, email, password, phone)) {
            is ApiResult.Success -> {
                _currentUser.value = res.data
                loadOrders()
                res
            }
            is ApiResult.Error -> res
        }
    }

    suspend fun signIn(email: String, password: String): ApiResult<SignInResult> {
        return when (val res = ShopGradApi.signIn(email, password)) {
            is ApiResult.Success -> {
                res.data.user?.let {
                    _currentUser.value = it
                    loadOrders()
                }
                res
            }
            is ApiResult.Error -> res
        }
    }

    // Phone OTP auth
    fun normalizeGhanaPhone(raw: String): String? {
        val digits = raw.filter { it.isDigit() }
        val national = when {
            digits.length == 12 && digits.startsWith("233") -> digits.substring(3)
            digits.length == 10 && digits.startsWith("0") -> digits.substring(1)
            digits.length == 9 -> digits
            else -> null
        } ?: return null
        return "+233$national"
    }

    fun requestPhoneOtp(rawPhone: String): Boolean {
        val phone = normalizeGhanaPhone(rawPhone) ?: return false
        _otpSession.value = OtpSession(
            phone = phone,
            expiresAtMillis = System.currentTimeMillis() + OTP_TTL_MILLIS,
            resendAvailableAtMillis = System.currentTimeMillis() + OTP_RESEND_COOLDOWN_MILLIS,
            status = OtpStatus.CODE_SENT,
            smsStatus = OtpSmsStatus.SENDING
        )
        _otpRequestError.value = null
        viewModelScope.launch {
            when (val res = ShopGradApi.sendOtp(phone)) {
                is ApiResult.Success ->
                    _otpSession.value = _otpSession.value.copy(smsStatus = OtpSmsStatus.SENT)
                is ApiResult.Error -> {
                    _otpSession.value = _otpSession.value.copy(smsStatus = OtpSmsStatus.FAILED)
                    _otpRequestError.value = res.message
                }
            }
        }
        return true
    }

    suspend fun verifyPhoneOtp(code: String): OtpVerificationResult {
        val session = _otpSession.value
        val phone = session.phone ?: return OtpVerificationResult.NO_PENDING_SESSION
        when (session.status) {
            OtpStatus.EXPIRED -> return OtpVerificationResult.EXPIRED
            OtpStatus.LOCKED -> return OtpVerificationResult.LOCKED
            OtpStatus.IDLE, OtpStatus.VERIFIED -> return OtpVerificationResult.NO_PENDING_SESSION
            OtpStatus.CODE_SENT -> Unit
        }
        if (System.currentTimeMillis() > session.expiresAtMillis) {
            _otpSession.value = session.copy(status = OtpStatus.EXPIRED)
            return OtpVerificationResult.EXPIRED
        }
        return when (val res = ShopGradApi.verifyOtp(phone, code)) {
            is ApiResult.Success -> {
                _currentUser.value = res.data
                _otpSession.value = session.copy(status = OtpStatus.VERIFIED)
                loadOrders()
                OtpVerificationResult.SUCCESS
            }
            is ApiResult.Error -> when (res.code) {
                "expired" -> {
                    _otpSession.value = session.copy(status = OtpStatus.EXPIRED)
                    OtpVerificationResult.EXPIRED
                }
                "locked" -> {
                    _otpSession.value = session.copy(status = OtpStatus.LOCKED)
                    OtpVerificationResult.LOCKED
                }
                "not_registered" -> OtpVerificationResult.NOT_REGISTERED
                "wrong_code" -> OtpVerificationResult.WRONG_CODE
                else -> OtpVerificationResult.NO_PENDING_SESSION
            }
        }
    }

    fun resetOtpSession() {
        _otpSession.value = OtpSession()
        _otpRequestError.value = null
    }

    fun logout() {
        _currentUser.value = null
        _orders.value = emptyList()
        resetOtpSession()
    }

    init {
        _darkMode.value = prefs.getBoolean("dark_mode", false)
        _notifications.value = prefs.getBoolean("notifications", true)
        _emailPromotions.value = prefs.getBoolean("email_promotions", false)
    }
}

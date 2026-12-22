package com.example.shopgrad.network

import com.example.shopgrad.model.CartItem
import com.example.shopgrad.model.Order
import com.example.shopgrad.model.OrderStatus
import com.example.shopgrad.model.ShippingAddress
import com.example.shopgrad.model.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

sealed interface ApiResult<out T> {
    data class Success<T>(val data: T) : ApiResult<T>
    data class Error(val code: String?, val message: String) : ApiResult<Nothing>
}

data class SignInResult(
    val user: User?,
    val requiresOtp: Boolean,
    val phone: String?
)

object ShopGradApi {

    private const val BASE_URL = "https://shopgrad.vercel.app"

    suspend fun signUp(name: String, email: String, password: String, phone: String): ApiResult<User> =
        withContext(Dispatchers.IO) {
            when (val res = post(
                "/api/auth/register",
                JSONObject()
                    .put("name", name)
                    .put("email", email)
                    .put("password", password)
                    .put("phone", phone)
            )) {
                is ApiResult.Success -> ApiResult.Success(userFromJson(res.data))
                is ApiResult.Error -> res
            }
        }

    suspend fun signIn(email: String, password: String): ApiResult<SignInResult> = withContext(Dispatchers.IO) {
        when (val res = post(
            "/api/auth/login",
            JSONObject().put("email", email).put("password", password)
        )) {
            is ApiResult.Success -> {
                val json = res.data
                if (json.optBoolean("requiresOtp")) {
                    ApiResult.Success(SignInResult(user = null, requiresOtp = true, phone = json.optString("phone")))
                } else {
                    ApiResult.Success(SignInResult(user = userFromJson(json), requiresOtp = false, phone = null))
                }
            }
            is ApiResult.Error -> res
        }
    }

    suspend fun sendOtp(phone: String): ApiResult<Unit> = withContext(Dispatchers.IO) {
        when (val res = post(
            "/api/auth/send-otp",
            JSONObject().put("phone", phone).put("method", "sms")
        )) {
            is ApiResult.Success -> ApiResult.Success(Unit)
            is ApiResult.Error -> res
        }
    }

    suspend fun verifyOtp(phone: String, code: String): ApiResult<User> = withContext(Dispatchers.IO) {
        when (val res = post(
            "/api/auth/verify-otp",
            JSONObject().put("phone", phone).put("otp", code).put("method", "sms")
        )) {
            is ApiResult.Success -> ApiResult.Success(userFromJson(res.data))
            is ApiResult.Error -> ApiResult.Error(mapVerifyError(res.message), res.message)
        }
    }

    suspend fun getOrders(userId: String): ApiResult<List<Order>> = withContext(Dispatchers.IO) {
        when (val res = get("/api/orders?userId=$userId")) {
            is ApiResult.Success -> {
                val arr = res.data.optJSONArray("orders") ?: JSONArray()
                val orders = (0 until arr.length()).mapNotNull { i ->
                    runCatching { orderFromJson(arr.getJSONObject(i)) }.getOrNull()
                }
                ApiResult.Success(orders)
            }
            is ApiResult.Error -> res
        }
    }

    suspend fun createOrder(
        userId: String,
        total: Double,
        shippingAddress: ShippingAddress,
        items: List<CartItem>
    ): ApiResult<Order> = withContext(Dispatchers.IO) {
        val itemsJson = Json.encodeToString(kotlinx.serialization.builtins.ListSerializer(CartItem.serializer()), items)
        val body = JSONObject()
            .put("userId", userId)
            .put("total", total)
            .put("status", "processing")
            .put("shippingAddress", JSONObject(Json.encodeToString(ShippingAddress.serializer(), shippingAddress)))
            .put("items", JSONArray(itemsJson))
        when (val res = post("/api/orders", body)) {
            is ApiResult.Success -> ApiResult.Success(orderFromJson(res.data.optJSONObject("order") ?: res.data))
            is ApiResult.Error -> res
        }
    }

    suspend fun updateProfile(userId: String, name: String, email: String, phone: String): ApiResult<User> =
        withContext(Dispatchers.IO) {
            when (val res = post(
                "/api/auth/update-profile",
                JSONObject()
                    .put("userId", userId)
                    .put("name", name)
                    .put("email", email)
                    .put("phone", phone)
            )) {
                is ApiResult.Success -> ApiResult.Success(userFromJson(res.data))
                is ApiResult.Error -> res
            }
        }

    suspend fun changePassword(userId: String, currentPassword: String, newPassword: String): ApiResult<Unit> =
        withContext(Dispatchers.IO) {
            when (val res = post(
                "/api/auth/change-password",
                JSONObject()
                    .put("userId", userId)
                    .put("currentPassword", currentPassword)
                    .put("newPassword", newPassword)
            )) {
                is ApiResult.Success -> ApiResult.Success(Unit)
                is ApiResult.Error -> res
            }
        }

    suspend fun toggleTwoFactor(userId: String, enabled: Boolean): ApiResult<Boolean> =
        withContext(Dispatchers.IO) {
            when (val res = post(
                "/api/auth/toggle-2fa",
                JSONObject().put("userId", userId).put("enabled", enabled)
            )) {
                is ApiResult.Success -> ApiResult.Success(res.data.optBoolean("twoFactorEnabled", enabled))
                is ApiResult.Error -> res
            }
        }

    suspend fun deleteAccount(userId: String): ApiResult<Unit> = withContext(Dispatchers.IO) {
        when (val res = post("/api/auth/delete-account", JSONObject().put("userId", userId))) {
            is ApiResult.Success -> ApiResult.Success(Unit)
            is ApiResult.Error -> res
        }
    }

    private fun orderFromJson(o: JSONObject): Order {
        val itemsArr = o.optJSONArray("items") ?: JSONArray()
        val items = (0 until itemsArr.length()).mapNotNull { i ->
            runCatching {
                json.decodeFromString(CartItem.serializer(), itemsArr.get(i).toString())
            }.getOrNull()
        }
        val shipping = o.optJSONObject("shipping_address") ?: o.optJSONObject("shippingAddress")
        return Order(
            id = o.optString("id"),
            date = o.optString("created_at").take(10).ifBlank { "" },
            status = runCatching {
                OrderStatus.valueOf(o.optString("status").uppercase())
            }.getOrDefault(OrderStatus.PROCESSING),
            total = o.optDouble("total", 0.0),
            itemsCount = items.sumOf { it.quantity },
            items = items,
            shippingAddress = shipping?.let {
                runCatching { json.decodeFromString(ShippingAddress.serializer(), it.toString()) }.getOrNull()
            }
        )
    }

    private val json = Json { ignoreUnknownKeys = true }

    private fun mapVerifyError(message: String): String = when {
        message.contains("expired", ignoreCase = true) -> "expired"
        message.contains("Invalid OTP", ignoreCase = true) -> "wrong_code"
        message.contains("not found", ignoreCase = true) ||
            message.contains("sign up", ignoreCase = true) -> "not_registered"
        else -> "error"
    }

    private fun userFromJson(json: JSONObject): User {
        val u = json.optJSONObject("user") ?: json
        return User(
            id = u.optString("id"),
            name = u.optString("name").ifBlank { "User" },
            email = u.optString("email"),
            phone = u.optString("phone").takeIf { it.isNotBlank() },
            twoFactorEnabled = u.optBoolean("two_factor_enabled", u.optBoolean("twoFactorEnabled", false))
        )
    }

    private fun get(path: String): ApiResult<JSONObject> {
        return try {
            val connection = URL("$BASE_URL$path").openConnection() as HttpURLConnection
            try {
                connection.requestMethod = "GET"
                connection.connectTimeout = 15000
                connection.readTimeout = 30000
                val status = connection.responseCode
                val text = (if (status in 200..299) connection.inputStream else connection.errorStream)
                    ?.bufferedReader()?.readText().orEmpty()
                val json = runCatching { JSONObject(text) }.getOrNull()
                if (status in 200..299 && json != null) {
                    ApiResult.Success(json)
                } else {
                    ApiResult.Error(
                        null,
                        json?.optString("error")?.takeIf { it.isNotBlank() && it != "null" }
                            ?: "Request failed ($status)"
                    )
                }
            } finally {
                connection.disconnect()
            }
        } catch (e: Exception) {
            ApiResult.Error(null, "Network error: ${e.message}")
        }
    }

    private fun post(path: String, body: JSONObject): ApiResult<JSONObject> {
        return try {
            val connection = URL("$BASE_URL$path").openConnection() as HttpURLConnection
            try {
                connection.requestMethod = "POST"
                connection.setRequestProperty("Content-Type", "application/json")
                connection.connectTimeout = 15000
                connection.readTimeout = 30000
                connection.doOutput = true

                connection.outputStream.use { it.write(body.toString().toByteArray(Charsets.UTF_8)) }

                val status = connection.responseCode
                val text = (if (status in 200..299) connection.inputStream else connection.errorStream)
                    ?.bufferedReader()
                    ?.readText()
                    .orEmpty()
                val json = runCatching { JSONObject(text) }.getOrNull()

                if (status in 200..299 && json?.optBoolean("success") == true) {
                    ApiResult.Success(json)
                } else {
                    val message = json?.optString("error")?.takeIf { it.isNotBlank() && it != "null" }
                        ?: json?.optString("details")?.takeIf { it.isNotBlank() && it != "null" }
                        ?: "Request failed ($status)"
                    ApiResult.Error(null, message)
                }
            } finally {
                connection.disconnect()
            }
        } catch (e: Exception) {
            ApiResult.Error(null, "Network error: ${e.message}")
        }
    }
}

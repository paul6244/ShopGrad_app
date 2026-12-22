package com.example.shopgrad.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shopgrad.model.ShippingAddress
import com.example.shopgrad.ui.theme.RosePrimary
import com.example.shopgrad.ui.theme.SuccessGreen
import com.example.shopgrad.viewmodel.CheckoutStep
import com.example.shopgrad.viewmodel.ShopViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(
    viewModel: ShopViewModel,
    onNavigateBack: () -> Unit,
    onContinueShopping: () -> Unit,
    modifier: Modifier = Modifier
) {
    val step by viewModel.checkoutStep.collectAsState()
    val shippingInfo by viewModel.shippingInfo.collectAsState()
    val cart by viewModel.cart.collectAsState()
    val isProcessing by viewModel.isPaymentProcessing.collectAsState()
    val confirmedOrder by viewModel.lastConfirmedOrder.collectAsState()

    val subtotal = cart.sumOf { it.product.price * it.quantity }
    val shippingCost = if (cart.isEmpty() && confirmedOrder == null) 0.0 else 10.0
    val tax = subtotal * 0.12
    val grandTotal = subtotal + shippingCost + tax

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Top Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (step != CheckoutStep.CONFIRMATION) {
                IconButton(onClick = onNavigateBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
            } else {
                Spacer(modifier = Modifier.width(48.dp))
            }

            Text(
                text = when (step) {
                    CheckoutStep.SHIPPING -> "Checkout: Shipping"
                    CheckoutStep.PAYMENT -> "Checkout: Payment"
                    CheckoutStep.CONFIRMATION -> "Order Confirmed"
                },
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        // Stepper Progress Indicator (Steps 1, 2, 3)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            StepCircle(number = "1", label = "Shipping", isActive = step == CheckoutStep.SHIPPING, isDone = step != CheckoutStep.SHIPPING)
            Divider(modifier = Modifier.weight(1f).padding(horizontal = 8.dp), color = RosePrimary.copy(alpha = 0.5f))
            StepCircle(number = "2", label = "Payment", isActive = step == CheckoutStep.PAYMENT, isDone = step == CheckoutStep.CONFIRMATION)
            Divider(modifier = Modifier.weight(1f).padding(horizontal = 8.dp), color = RosePrimary.copy(alpha = 0.5f))
            StepCircle(number = "3", label = "Done", isActive = step == CheckoutStep.CONFIRMATION, isDone = false)
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Body Content based on Step
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 16.dp)
        ) {
            when (step) {
                CheckoutStep.SHIPPING -> {
                    ShippingStepContent(
                        initialInfo = shippingInfo,
                        onProceed = { updated ->
                            viewModel.updateShippingInfo(updated)
                            viewModel.setCheckoutStep(CheckoutStep.PAYMENT)
                        }
                    )
                }

                CheckoutStep.PAYMENT -> {
                    PaymentStepContent(
                        totalAmount = grandTotal,
                        itemsCount = cart.sumOf { it.quantity },
                        shippingInfo = shippingInfo,
                        isProcessing = isProcessing,
                        onPay = {
                            viewModel.processPayment {
                                // Handled inside viewModel
                            }
                        }
                    )
                }

                CheckoutStep.CONFIRMATION -> {
                    ConfirmationStepContent(
                        orderId = confirmedOrder?.id ?: "ORD-SUCCESS",
                        shipping = shippingInfo,
                        total = confirmedOrder?.total ?: grandTotal,
                        onContinueShopping = {
                            viewModel.resetCheckout()
                            onContinueShopping()
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun StepCircle(number: String, label: String, isActive: Boolean, isDone: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(34.dp)
                .clip(CircleShape)
                .background(
                    when {
                        isDone -> SuccessGreen
                        isActive -> RosePrimary
                        else -> MaterialTheme.colorScheme.surfaceVariant
                    }
                ),
            contentAlignment = Alignment.Center
        ) {
            if (isDone) {
                Icon(Icons.Filled.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
            } else {
                Text(
                    text = number,
                    color = if (isActive) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = if (isActive || isDone) RosePrimary else MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Composable
private fun ShippingStepContent(
    initialInfo: ShippingAddress,
    onProceed: (ShippingAddress) -> Unit
) {
    var fullName by remember { mutableStateOf(initialInfo.fullName) }
    var address by remember { mutableStateOf(initialInfo.address) }
    var city by remember { mutableStateOf(initialInfo.city) }
    var state by remember { mutableStateOf(initialInfo.state) }
    var zipCode by remember { mutableStateOf(initialInfo.zipCode) }
    var phone by remember { mutableStateOf(initialInfo.phone) }
    var country by remember { mutableStateOf(initialInfo.country) }
    var error by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 24.dp)
    ) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("Shipping Information", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(16.dp))

                if (error.isNotBlank()) {
                    Text(
                        text = error,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }

                OutlinedTextField(
                    value = fullName,
                    onValueChange = { fullName = it },
                    label = { Text("Full Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("shipping_name_input")
                )
                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = address,
                    onValueChange = { address = it },
                    label = { Text("Street Address") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("shipping_address_input")
                )
                Spacer(modifier = Modifier.height(12.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = city,
                        onValueChange = { city = it },
                        label = { Text("City") },
                        singleLine = true,
                        modifier = Modifier.weight(1f).testTag("shipping_city_input")
                    )
                    OutlinedTextField(
                        value = state,
                        onValueChange = { state = it },
                        label = { Text("Region / State") },
                        singleLine = true,
                        modifier = Modifier.weight(1f).testTag("shipping_state_input")
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = zipCode,
                        onValueChange = { zipCode = it },
                        label = { Text("Digital Address / Zip") },
                        singleLine = true,
                        modifier = Modifier.weight(1f).testTag("shipping_zip_input")
                    )
                    OutlinedTextField(
                        value = country,
                        onValueChange = { country = it },
                        label = { Text("Country") },
                        singleLine = true,
                        modifier = Modifier.weight(1f).testTag("shipping_country_input")
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    label = { Text("Phone Number (+233XXXXXXXXX)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("shipping_phone_input")
                )
                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {
                        if (fullName.isBlank() || address.isBlank() || phone.isBlank()) {
                            error = "Please fill in all required shipping fields."
                        } else {
                            error = ""
                            onProceed(
                                ShippingAddress(
                                    fullName = fullName,
                                    address = address,
                                    city = city,
                                    state = state,
                                    zipCode = zipCode,
                                    country = country,
                                    phone = phone
                                )
                            )
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("shipping_continue_btn"),
                    colors = ButtonDefaults.buttonColors(containerColor = RosePrimary),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Continue to Payment", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun PaymentStepContent(
    totalAmount: Double,
    itemsCount: Int,
    shippingInfo: ShippingAddress,
    isProcessing: Boolean,
    onPay: () -> Unit
) {
    var selectedMethod by remember { mutableStateOf("momo") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 24.dp)
    ) {
        // Order Summary Card
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("Order Summary", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(10.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Items count:", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("$itemsCount items", fontWeight = FontWeight.Medium)
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Deliver to:", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("${shippingInfo.fullName}, ${shippingInfo.city}", fontWeight = FontWeight.Medium)
                }
                Divider(modifier = Modifier.padding(vertical = 10.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Total Amount:", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(
                        "GH₵${String.format("%,.2f", totalAmount)}",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = RosePrimary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Payment Method Card
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("Select Payment Gateway", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(12.dp))

                // Mobile Money option
                PaymentOptionRow(
                    title = "Mobile Money (MTN / Telecel / AT)",
                    description = "Instant MoMo prompt to your phone",
                    isSelected = selectedMethod == "momo",
                    icon = Icons.Filled.PhoneAndroid,
                    onSelect = { selectedMethod = "momo" }
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Paystack / Card option
                PaymentOptionRow(
                    title = "Paystack Card / Bank Transfer",
                    description = "Visa, MasterCard, Verve via Paystack Ghana",
                    isSelected = selectedMethod == "card",
                    icon = Icons.Filled.CreditCard,
                    onSelect = { selectedMethod = "card" }
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = onPay,
                    enabled = !isProcessing,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("pay_now_btn"),
                    colors = ButtonDefaults.buttonColors(containerColor = RosePrimary),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    if (isProcessing) {
                        CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Text("Verifying with Paystack...", color = Color.White)
                    } else {
                        Text(
                            text = "Authorize & Pay GH₵${String.format("%,.2f", totalAmount)}",
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PaymentOptionRow(
    title: String,
    description: String,
    isSelected: Boolean,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onSelect: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .border(
                width = if (isSelected) 2.dp else 1.dp,
                color = if (isSelected) RosePrimary else MaterialTheme.colorScheme.outlineVariant,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable { onSelect() }
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = if (isSelected) RosePrimary else MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
            Text(description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        RadioButton(
            selected = isSelected,
            onClick = onSelect,
            colors = RadioButtonDefaults.colors(selectedColor = RosePrimary)
        )
    }
}

@Composable
private fun ConfirmationStepContent(
    orderId: String,
    shipping: ShippingAddress,
    total: Double,
    onContinueShopping: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(80.dp)
                .background(SuccessGreen.copy(alpha = 0.15f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Filled.Check, contentDescription = "Success", tint = SuccessGreen, modifier = Modifier.size(44.dp))
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Order Confirmed!", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Thank you for your purchase. Your order has been placed successfully.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 24.dp),
            lineHeight = 20.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.LocalShipping, contentDescription = null, tint = RosePrimary)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Estimated delivery: 3-5 business days", fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text("Order Reference: $orderId", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("Total Paid: GH₵${String.format("%,.2f", total)}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("Ship to: ${shipping.fullName}, ${shipping.address}, ${shipping.city}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        Button(
            onClick = onContinueShopping,
            colors = ButtonDefaults.buttonColors(containerColor = RosePrimary),
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .testTag("continue_shopping_btn")
        ) {
            Icon(Icons.Outlined.ShoppingBag, contentDescription = null, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Continue Shopping", fontWeight = FontWeight.Bold)
        }
    }
}

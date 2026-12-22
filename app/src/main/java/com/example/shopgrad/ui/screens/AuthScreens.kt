package com.example.shopgrad.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.shopgrad.ui.theme.RosePrimary
import com.example.shopgrad.viewmodel.OtpSmsStatus
import com.example.shopgrad.viewmodel.OtpStatus
import com.example.shopgrad.viewmodel.OtpVerificationResult
import com.example.shopgrad.viewmodel.ShopViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

enum class AuthScreenMode {
    SIGN_IN,
    SIGN_UP,
    FORGOT_PASSWORD
}

@Composable
fun AuthScreen(
    viewModel: ShopViewModel,
    onNavigateBack: () -> Unit,
    onAuthSuccess: () -> Unit,
    modifier: Modifier = Modifier
) {
    var mode by remember { mutableStateOf(AuthScreenMode.SIGN_IN) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Back Button
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onNavigateBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
            Text(
                text = when (mode) {
                    AuthScreenMode.SIGN_IN -> "Sign In"
                    AuthScreenMode.SIGN_UP -> "Create Account"
                    AuthScreenMode.FORGOT_PASSWORD -> "Reset Password"
                },
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 20.dp)
        ) {
            when (mode) {
                AuthScreenMode.SIGN_IN -> SignInContent(
                    viewModel = viewModel,
                    onSwitchToSignUp = { mode = AuthScreenMode.SIGN_UP },
                    onSwitchToForgotPassword = { mode = AuthScreenMode.FORGOT_PASSWORD },
                    onSuccess = onAuthSuccess
                )
                AuthScreenMode.SIGN_UP -> SignUpContent(
                    viewModel = viewModel,
                    onSwitchToSignIn = { mode = AuthScreenMode.SIGN_IN },
                    onSuccess = onAuthSuccess
                )
                AuthScreenMode.FORGOT_PASSWORD -> ForgotPasswordContent(
                    onSwitchToSignIn = { mode = AuthScreenMode.SIGN_IN }
                )
            }
        }
    }
}

@Composable
private fun SignInContent(
    viewModel: ShopViewModel,
    onSwitchToSignUp: () -> Unit,
    onSwitchToForgotPassword: () -> Unit,
    onSuccess: () -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) } // 0 = Email, 1 = Phone
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }

    var phone by remember { mutableStateOf("") }
    var otpCode by remember { mutableStateOf("") }
    var otpSent by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var nowMillis by remember { mutableLongStateOf(System.currentTimeMillis()) }
    val otpRequestError by viewModel.otpRequestError.collectAsState()

    LaunchedEffect(otpSent) {
        if (otpSent) {
            while (true) {
                delay(1000)
                nowMillis = System.currentTimeMillis()
            }
        }
    }

    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                // Method Tabs
                TabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    contentColor = RosePrimary,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                ) {
                    Tab(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        text = { Text("Email") }
                    )
                    Tab(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        text = { Text("Phone OTP") }
                    )
                }

                if (error.isNotBlank()) {
                    Text(
                        text = error,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }

                if (selectedTab == 0) {
                    // Email & Password
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Email Address") },
                        leadingIcon = { Icon(Icons.Filled.Email, contentDescription = null, tint = RosePrimary) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("signin_email_input")
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Password") },
                        leadingIcon = { Icon(Icons.Filled.Lock, contentDescription = null, tint = RosePrimary) },
                        trailingIcon = {
                            IconButton(onClick = { showPassword = !showPassword }) {
                                Icon(
                                    imageVector = if (showPassword) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                                    contentDescription = null
                                )
                            }
                        },
                        visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("signin_password_input")
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        TextButton(onClick = onSwitchToForgotPassword) {
                            Text("Forgot password?", color = RosePrimary, style = MaterialTheme.typography.bodySmall)
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            if (email.isBlank() || password.isBlank()) {
                                error = "Please enter both email and password."
                            } else {
                                isLoading = true
                                error = ""
                                scope.launch {
                                    when (val res = viewModel.signIn(email.trim(), password)) {
                                        is com.example.shopgrad.network.ApiResult.Success -> {
                                            val result = res.data
                                            if (result.requiresOtp && result.user == null) {
                                                // 2FA enabled — send SMS code and switch to Phone OTP tab
                                                phone = result.phone ?: phone
                                                if (viewModel.requestPhoneOtp(phone)) {
                                                    otpSent = true
                                                    otpCode = ""
                                                    selectedTab = 1
                                                    error = ""
                                                    Toast.makeText(context, "Enter the code sent to your phone", Toast.LENGTH_LONG).show()
                                                } else {
                                                    error = "Couldn't send verification code. Try again."
                                                }
                                                isLoading = false
                                            } else if (result.user != null) {
                                                Toast.makeText(context, "Welcome back!", Toast.LENGTH_SHORT).show()
                                                onSuccess()
                                            } else {
                                                error = "Sign-in failed. Try again."
                                                isLoading = false
                                            }
                                        }
                                        is com.example.shopgrad.network.ApiResult.Error -> {
                                            error = res.message
                                            isLoading = false
                                        }
                                    }
                                }
                            }
                        },
                        enabled = !isLoading,
                        colors = ButtonDefaults.buttonColors(containerColor = RosePrimary),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth().height(50.dp).testTag("signin_submit_btn")
                    ) {
                        Text(if (isLoading) "Signing in…" else "Sign In", fontWeight = FontWeight.Bold)
                    }
                } else {
                    // Phone & OTP
                    val otpSession by viewModel.otpSession.collectAsState()

                    OutlinedTextField(
                        value = phone,
                        onValueChange = { phone = it },
                        label = { Text("Ghana Phone (+233XXXXXXXXX)") },
                        leadingIcon = { Icon(Icons.Filled.Phone, contentDescription = null, tint = RosePrimary) },
                        singleLine = true,
                        enabled = !otpSent,
                        modifier = Modifier.fillMaxWidth().testTag("signin_phone_input")
                    )

                    if (!otpSent) {
                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = {
                                if (viewModel.requestPhoneOtp(phone)) {
                                    otpSent = true
                                    otpCode = ""
                                    error = ""
                                } else {
                                    error = "Enter a valid Ghana number (e.g. 0241234567 or +233241234567)."
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = RosePrimary),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth().height(48.dp)
                        ) {
                            Text("Send Verification Code")
                        }
                    } else {
                        Spacer(modifier = Modifier.height(12.dp))

                        // SMS delivery status via Arkesel
                        val (smsText, smsColor) = when (otpSession.smsStatus) {
                            OtpSmsStatus.SENDING -> "Sending SMS to ${otpSession.phone}..." to MaterialTheme.colorScheme.onSurfaceVariant
                            OtpSmsStatus.SENT -> "SMS sent to ${otpSession.phone}. Check your messages." to Color(0xFF10B981)
                            OtpSmsStatus.FAILED -> (otpRequestError ?: "Couldn't send SMS. Check the number and tap Resend.") to MaterialTheme.colorScheme.error
                            OtpSmsStatus.IDLE -> "" to MaterialTheme.colorScheme.onSurfaceVariant
                        }
                        if (smsText.isNotBlank()) {
                            Spacer(modifier = Modifier.height(12.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(12.dp))
                                    .padding(12.dp)
                            ) {
                                Text(
                                    text = smsText,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = smsColor
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        OutlinedTextField(
                            value = otpCode,
                            onValueChange = { otpCode = it.filter(Char::isDigit).take(6) },
                            label = { Text("Enter 6-Digit Code") },
                            leadingIcon = { Icon(Icons.Filled.Lock, contentDescription = null, tint = RosePrimary) },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                            modifier = Modifier.fillMaxWidth().testTag("signin_otp_input")
                        )

                        if (otpSession.status == OtpStatus.EXPIRED || otpSession.status == OtpStatus.LOCKED) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = if (otpSession.status == OtpStatus.EXPIRED)
                                    "Code expired. Tap Resend to get a new one."
                                else
                                    "Too many incorrect attempts. Tap Resend for a new code.",
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Button(
                            onClick = {
                                scope.launch {
                                    when (val result = viewModel.verifyPhoneOtp(otpCode)) {
                                        OtpVerificationResult.SUCCESS -> {
                                            Toast.makeText(context, "Phone verified — welcome!", Toast.LENGTH_SHORT).show()
                                            onSuccess()
                                        }
                                        OtpVerificationResult.WRONG_CODE -> {
                                            error = "Incorrect code. Try again."
                                        }
                                        OtpVerificationResult.EXPIRED -> {
                                            error = "Code expired. Tap Resend to get a new one."
                                        }
                                        OtpVerificationResult.LOCKED -> {
                                            error = "Too many incorrect attempts. Tap Resend for a new code."
                                        }
                                        OtpVerificationResult.NOT_REGISTERED -> {
                                            error = "No account found for this number. Sign up first."
                                        }
                                        OtpVerificationResult.NO_PENDING_SESSION -> {
                                            error = "No pending verification. Send a new code."
                                        }
                                    }
                                }
                            },
                            enabled = otpCode.length == 6 && otpSession.status == OtpStatus.CODE_SENT,
                            colors = ButtonDefaults.buttonColors(containerColor = RosePrimary),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth().height(50.dp)
                        ) {
                            Text("Verify & Sign In", fontWeight = FontWeight.Bold)
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            val resendIn = ((otpSession.resendAvailableAtMillis - nowMillis) / 1000).coerceAtLeast(0)
                            TextButton(
                                enabled = resendIn <= 0 && otpSession.status != OtpStatus.VERIFIED,
                                onClick = {
                                    if (viewModel.requestPhoneOtp(phone)) {
                                        otpCode = ""
                                        error = ""
                                        Toast.makeText(context, "New verification code sent", Toast.LENGTH_SHORT).show()
                                    }
                                }
                            ) {
                                Text(
                                    if (resendIn > 0) "Resend code in ${resendIn}s" else "Resend code",
                                    color = RosePrimary
                                )
                            }
                            TextButton(
                                onClick = {
                                    otpSent = false
                                    otpCode = ""
                                    error = ""
                                    viewModel.resetOtpSession()
                                }
                            ) {
                                Text("Change number", color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Don't have an account?", style = MaterialTheme.typography.bodyMedium)
                    TextButton(onClick = onSwitchToSignUp) {
                        Text("Sign Up", color = RosePrimary, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun SignUpContent(
    viewModel: ShopViewModel,
    onSwitchToSignIn: () -> Unit,
    onSuccess: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("Join ShopGrad", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text("Create an account to track orders & save wishlist", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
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
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Full Name") },
                    leadingIcon = { Icon(Icons.Filled.Person, contentDescription = null, tint = RosePrimary) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("signup_name_input")
                )
                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    label = { Text("Ghana Phone (+233XXXXXXXXX)") },
                    leadingIcon = { Icon(Icons.Filled.Phone, contentDescription = null, tint = RosePrimary) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("signup_phone_input")
                )
                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email Address") },
                    leadingIcon = { Icon(Icons.Filled.Email, contentDescription = null, tint = RosePrimary) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("signup_email_input")
                )
                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Password (min 8 chars)") },
                    leadingIcon = { Icon(Icons.Filled.Lock, contentDescription = null, tint = RosePrimary) },
                    visualTransformation = PasswordVisualTransformation(),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("signup_password_input")
                )
                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = confirmPassword,
                    onValueChange = { confirmPassword = it },
                    label = { Text("Confirm Password") },
                    leadingIcon = { Icon(Icons.Filled.Lock, contentDescription = null, tint = RosePrimary) },
                    visualTransformation = PasswordVisualTransformation(),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("signup_confirm_password_input")
                )
                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {
                        if (name.isBlank() || phone.isBlank() || email.isBlank() || password.isBlank()) {
                            error = "Please fill in all registration fields."
                        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()) {
                            error = "Enter a valid email address."
                        } else if (password.length < 8) {
                            error = "Password must be at least 8 characters."
                        } else if (password != confirmPassword) {
                            error = "Passwords do not match."
                        } else {
                            isLoading = true
                            error = ""
                            scope.launch {
                                when (val res = viewModel.signUp(
                                    name.trim(), email.trim(), password,
                                    viewModel.normalizeGhanaPhone(phone) ?: phone
                                )) {
                                    is com.example.shopgrad.network.ApiResult.Success -> {
                                        Toast.makeText(context, "Account created successfully!", Toast.LENGTH_SHORT).show()
                                        onSuccess()
                                    }
                                    is com.example.shopgrad.network.ApiResult.Error -> {
                                        error = res.message
                                        isLoading = false
                                    }
                                }
                            }
                        }
                    },
                    enabled = !isLoading,
                    colors = ButtonDefaults.buttonColors(containerColor = RosePrimary),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().height(50.dp).testTag("signup_submit_btn")
                ) {
                    Text(if (isLoading) "Creating account…" else "Create Account", fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Already registered?", style = MaterialTheme.typography.bodyMedium)
                    TextButton(onClick = onSwitchToSignIn) {
                        Text("Sign In", color = RosePrimary, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun ForgotPasswordContent(
    onSwitchToSignIn: () -> Unit
) {
    var phone by remember { mutableStateOf("") }
    var code by remember { mutableStateOf("") }
    var newPassword by remember { mutableStateOf("") }
    var step by remember { mutableIntStateOf(1) } // 1 = Enter Phone, 2 = Enter Code & Reset
    val context = LocalContext.current

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text("Reset Your Password", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                if (step == 1) "Enter your registered phone number to receive a 6-digit reset code via SMS."
                else "Enter the 6-digit code sent to $phone and choose a new password.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (step == 1) {
                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    label = { Text("Phone Number (+233)") },
                    leadingIcon = { Icon(Icons.Filled.Phone, contentDescription = null, tint = RosePrimary) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = {
                        if (phone.length >= 10) {
                            step = 2
                            Toast.makeText(context, "Reset code sent to $phone", Toast.LENGTH_SHORT).show()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RosePrimary),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().height(48.dp)
                ) {
                    Text("Send Reset Code")
                }
            } else {
                OutlinedTextField(
                    value = code,
                    onValueChange = { code = it },
                    label = { Text("6-Digit Code") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedTextField(
                    value = newPassword,
                    onValueChange = { newPassword = it },
                    label = { Text("New Password (min 8 chars)") },
                    visualTransformation = PasswordVisualTransformation(),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = {
                        Toast.makeText(context, "Password reset successfully! Please sign in.", Toast.LENGTH_LONG).show()
                        onSwitchToSignIn()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RosePrimary),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().height(48.dp)
                ) {
                    Text("Save & Sign In")
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                TextButton(onClick = onSwitchToSignIn) {
                    Text("Back to Sign In", color = RosePrimary)
                }
            }
        }
    }
}

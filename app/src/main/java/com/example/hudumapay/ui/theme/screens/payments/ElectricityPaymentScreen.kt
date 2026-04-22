package com.example.hudumapay.ui.screens.payments

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.delay
import kotlin.random.Random

@Composable
fun ElectricityPaymentScreen(navController: NavController) {

    var meterNumber by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var isProcessing by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Kenya Power Token Purchase",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = meterNumber,
            onValueChange = { meterNumber = it },
            label = { Text("Meter Number") },
            leadingIcon = { Icon(Icons.Default.Bolt, null) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Amount (KES)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        if (error.isNotEmpty()) {
            Text(error, color = MaterialTheme.colorScheme.error)
            Spacer(modifier = Modifier.height(8.dp))
        }

        Button(
            onClick = {

                if (meterNumber.isBlank() || amount.isBlank()) {
                    error = "All fields are required"
                    return@Button
                }

                error = ""
                isProcessing = true
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Pay with M-Pesa")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (isProcessing) {
            Spacer(modifier = Modifier.height(16.dp))
            CircularProgressIndicator()
            Text("Processing STK Push...", modifier = Modifier.padding(top = 8.dp))
        }
    }

    // Simulate STK Processing
    if (isProcessing) {
        LaunchedEffect(Unit) {
            delay(3000)

            val token = generateToken()
            val units = calculateUnits(amount.toDouble())

            navController.navigate(
                "electricity_receipt/$meterNumber/$amount/$units/$token"
            )

            isProcessing = false
        }
    }
}

fun generateToken(): String {
    return (1..20)
        .map { Random.nextInt(0, 10) }
        .joinToString("")
}

fun calculateUnits(amount: Double): Double {
    val netAmount = amount * 0.85
    return String.format("%.2f", netAmount / 25).toDouble()
}
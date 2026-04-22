package com.example.hudumapay.ui.screens.payments

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.delay
import kotlin.random.Random

@Composable
fun InternetPaymentScreen(navController: NavController) {

    var accountNumber by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var isProcessing by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Internet Subscription Payment",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = accountNumber,
            onValueChange = { accountNumber = it },
            label = { Text("Phone / Account Number") },
            leadingIcon = { Icon(Icons.Default.Wifi, null) },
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
                if (accountNumber.isBlank() || amount.isBlank()) {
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

        if (isProcessing) {
            Spacer(modifier = Modifier.height(16.dp))
            CircularProgressIndicator()
            Text("Processing STK Push...", modifier = Modifier.padding(top = 8.dp))
        }
    }

    // Simulated STK
    if (isProcessing) {
        LaunchedEffect(Unit) {
            delay(3000)

            val transactionId = "INT" + Random.nextInt(100000, 999999)

            navController.navigate(
                "bill_receipt/Internet/$accountNumber/$amount/$transactionId"
            )

            isProcessing = false
        }
    }
}
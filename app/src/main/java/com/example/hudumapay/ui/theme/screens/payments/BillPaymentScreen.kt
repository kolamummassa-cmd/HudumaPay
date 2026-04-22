package com.example.hudumapay.ui.screens.payments

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.delay
import kotlin.random.Random

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BillPaymentScreen(navController: NavController) {

    var accountNumber by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var selectedService by remember { mutableStateOf("Water") }
    var expanded by remember { mutableStateOf(false) }
    var isProcessing by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf("") }

    val services = listOf("Water", "Safaricom Internet", "Airtel Internet")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Pay Utility Bill",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Service Dropdown
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {

            OutlinedTextField(
                value = selectedService,
                onValueChange = {},
                readOnly = true,
                label = { Text("Select Service") },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                services.forEach { service ->
                    DropdownMenuItem(
                        text = { Text(service) },
                        onClick = {
                            selectedService = service
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = accountNumber,
            onValueChange = { accountNumber = it },
            label = { Text("Account Number") },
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

    // Simulate STK
    if (isProcessing) {
        LaunchedEffect(Unit) {
            delay(3000)

            val transactionId = generateTransactionId()

            navController.navigate(
                "bill_receipt/$selectedService/$accountNumber/$amount/$transactionId"
            )

            isProcessing = false
        }
    }
}

fun generateTransactionId(): String {
    return "TXN" + (100000..999999).random()
}

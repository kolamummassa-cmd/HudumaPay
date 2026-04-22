package com.example.hudumapay.ui.screens.payments

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun BillReceiptScreen(
    navController: NavController,
    service: String,
    accountNumber: String,
    amount: String,
    transactionId: String
) {

    val date = SimpleDateFormat("dd MMM yyyy HH:mm", Locale.getDefault())
        .format(Date())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Payment Successful",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {

                Text("Service: $service")
                Text("Account Number: $accountNumber")
                Text("Amount Paid: KES $amount")
                Text("Transaction ID: $transactionId")
                Text("Date: $date")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                navController.popBackStack("home", inclusive = false)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Done")
        }
    }
}

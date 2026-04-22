package com.example.hudumapay.ui.screens.main

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.lang.ref.Reference

//import com.example.hudumapay.data.model.Transaction

@Composable
fun HistoryScreen() {

    var selectedFilter by remember { mutableStateOf("All") }

    val transactions = listOf(
        Transaction("1", "Electricity", 1000.0, "22 Apr 2026", "12345678901234567890"),
        Transaction("2", "Water", 500.0, "21 Apr 2026", "WTR345678"),
        Transaction("3", "Internet", 2000.0, "20 Apr 2026", "INT567890")
    )

    val filteredTransactions = if (selectedFilter == "All") {
        transactions
    } else {
        transactions.filter { it.type == selectedFilter }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Transaction History",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Filter Chips
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip("All", selectedFilter) { selectedFilter = "All" }
            FilterChip("Electricity", selectedFilter) { selectedFilter = "Electricity" }
            FilterChip("Water", selectedFilter) { selectedFilter = "Water" }
            FilterChip("Internet", selectedFilter) { selectedFilter = "Internet" }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(filteredTransactions) { transaction ->
                TransactionCard(transaction)
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
fun FilterChip(
    label: String,
    selectedFilter: String,
    onClick: () -> Unit
) {
    AssistChip(
        onClick = onClick,
        label = { Text(label) },
        colors = AssistChipDefaults.assistChipColors(
            containerColor = if (label == selectedFilter)
                MaterialTheme.colorScheme.primary
            else
                MaterialTheme.colorScheme.surfaceVariant,
            labelColor = if (label == selectedFilter)
                MaterialTheme.colorScheme.onPrimary
            else
                MaterialTheme.colorScheme.onSurface
        )
    )
}
@Composable
fun TransactionCard(transaction: Transaction) {

    val icon = when (transaction.type) {
        "Electricity" -> Icons.Default.Bolt
        "Water" -> Icons.Default.WaterDrop
        else -> Icons.Default.Wifi
    }

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Row {
                Icon(
                    imageVector = icon,
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(transaction.type)
                    Text(
                        text = transaction.date,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            Column {
                Text("KES ${transaction.amount}")
            }
        }
    }
}


data class Transaction(
    val id: String,
    val type: String,
    val amount: Double,
    val date: String,
    val reference: String
)
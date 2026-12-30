package com.example.myfinancecompanydemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class DemoLoan(val customer: String, val loanId: String, val principal: String, val emi: String, val status: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { FinanceDemoApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FinanceDemoApp() {
    val loans = listOf(
        DemoLoan("Sample Customer A", "DEMO-001", "₹20,000", "₹1,000", "Active"),
        DemoLoan("Sample Customer B", "DEMO-002", "₹35,000", "₹1,750", "Active"),
        DemoLoan("Sample Customer C", "DEMO-003", "₹10,000", "₹500", "Completed")
    )
    var tab by remember { mutableStateOf("Dashboard") }
    var showNotice by remember { mutableStateOf(true) }

    MaterialTheme {
        Scaffold(topBar = { TopAppBar(title = { Text("My Finance Company") }) }) { pad ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(pad).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text("DEMO VERSION", style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary)
                    Text("Offline sample interface", style = MaterialTheme.typography.headlineSmall)
                }
                if (showNotice) item {
                    Card {
                        Column(Modifier.padding(14.dp)) {
                            Text("For learning and demonstration only")
                            Text("Do not enter real customer details, identity documents, bank data, or collect real payments in this demo.")
                            TextButton(onClick = { showNotice = false }) { Text("Dismiss") }
                        }
                    }
                }
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Dashboard", "Loans", "Collection", "Reports").forEach { label ->
                            FilterChip(selected = tab == label, onClick = { tab = label }, label = { Text(label) })
                        }
                    }
                }
                when (tab) {
                    "Dashboard" -> {
                        item { SummaryCard("Demo loan accounts", "3") }
                        item { SummaryCard("Demo EMI collected today", "₹2,500") }
                        item { SummaryCard("Demo outstanding", "₹42,500") }
                    }
                    "Loans" -> {
                        item { Text("Sample loan register", style = MaterialTheme.typography.titleLarge) }
                        items(loans) { loan ->
                            Card {
                                Column(Modifier.padding(14.dp)) {
                                    Text(loan.customer, style = MaterialTheme.typography.titleMedium)
                                    Text("Account: ${loan.loanId}")
                                    Text("Principal: ${loan.principal}  •  EMI: ${loan.emi}")
                                    Text("Status: ${loan.status}")
                                }
                            }
                        }
                    }
                    "Collection" -> item {
                        Card { Column(Modifier.padding(14.dp)) {
                            Text("Daily EMI collection (sample)")
                            Text("Sample receipt: DEMO-RCPT-0001")
                            Text("Collected: ₹2,500")
                            Text("No real payment processing is connected.")
                        } }
                    }
                    "Reports" -> item {
                        Card { Column(Modifier.padding(14.dp)) {
                            Text("Demo reports")
                            Text("Daily collection: ₹2,500")
                            Text("Cashbook closing: ₹2,500")
                            Text("These figures are fictional sample data.")
                        } }
                    }
                }
                item {
                    Text("Next development stage: secure sign-in, local database, role permissions, encrypted backups and legally reviewed workflows.",
                        style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
fun SummaryCard(label: String, value: String) {
    Card {
        Column(Modifier.fillMaxWidth().padding(16.dp)) {
            Text(label, style = MaterialTheme.typography.bodyMedium)
            Text(value, style = MaterialTheme.typography.headlineMedium)
        }
    }
}

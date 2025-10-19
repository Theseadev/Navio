package id.antasari.p4appnavigation_230104040057.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActivityCScreen(onSend: (String, String) -> Unit) {
    var name by rememberSaveable { mutableStateOf("") }
    var nim by rememberSaveable { mutableStateOf("") }

    val scrollState = rememberScrollState()
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card {
                Column(
                    Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        "Data Input Form",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )

                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Name") },
                        leadingIcon = {
                            Icon(Icons.Outlined.Person, contentDescription = null)
                        },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = nim,
                        onValueChange = { nim = it },
                        label = { Text("Student ID") },
                        leadingIcon = {
                            Icon(Icons.Outlined.CreditCard, contentDescription = null)
                        },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    CodeBlock(
                        """
                        // Contoh pengiriman data via Intent / Navigation
                        """.trimIndent()
                    )

                    Button(
                        onClick = {
                            if (name.isBlank() || nim.isBlank()) {
                                coroutineScope.launch {
                                    snackbarHostState.showSnackbar(
                                        message = "Nama dan NIM tidak boleh kosong!",
                                        withDismissAction = true
                                    )
                                }
                            } else {
                                onSend(name.trim(), nim.trim())
                            }
                        },
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Text("Send to Detail")
                    }
                }
            }

            InfoCard(
                title = "Intent Extras",
                bullets = listOf(
                    "Data dikirim sebagai key-value pairs",
                    "Mendukung primitif, String, Parcelable",
                    "Di Compose Navigation, kita gunakan argumen route"
                )
            )
        }
    }
}

@Composable
fun ActivityDScreen(name: String, nim: String, onResend: () -> Unit) {
    val scrollState = rememberScrollState()

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card {
            Column(
                Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    "Received Data",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )

                ElevatedCard {
                    ListItem(
                        headlineContent = { Text("Name") },
                        supportingContent = { Text(name) },
                        leadingContent = { Icon(Icons.Outlined.Person, contentDescription = null) }
                    )
                }

                ElevatedCard {
                    ListItem(
                        headlineContent = { Text("Student ID") },
                        supportingContent = { Text(nim) },
                        leadingContent = { Icon(Icons.Outlined.CreditCard, contentDescription = null) }
                    )
                }

                CodeBlock(
                    """
                    // Ambil data dari Intent / Nav args
                    """.trimIndent()
                )

                OutlinedButton(onClick = onResend) {
                    Text("Resend / Edit")
                }
            }
        }

        InfoCard(
            title = "Data Flow",
            bullets = listOf(
                "Activity C: user input",
                "Data dikemas (argumen route)",
                "Activity D: tampilkan hasil"
            )
        )
    }
}

/* --- Komponen kecil lokal --- */
@Composable
private fun CodeBlock(text: String) {
    Surface(
        tonalElevation = 2.dp,
        shape = MaterialTheme.shapes.medium
    ) {
        Text(
            text = text,
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun InfoCard(title: String, bullets: List<String>) {
    Card {
        Column(
            Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                title,
                style = MaterialTheme.typography.titleMedium
            )
            bullets.forEach { item ->
                Text("- $item")
            }
        }
    }
}

package com.example.e_com2

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaymentScreen(
    onDone: () -> Unit,
    onBack: () -> Unit
) {

    var selected by remember { mutableStateOf("UPI") }

    var upiId by remember { mutableStateOf("") }
    var cardNumber by remember { mutableStateOf("") }
    var expiry by remember { mutableStateOf("") }
    var cvv by remember { mutableStateOf("") }

    var error by remember { mutableStateOf("") }

    // ================= VALIDATION =================
    val isValid = when (selected) {
        "UPI" -> upiId.contains("@")
        "Credit Card" ->
            cardNumber.length >= 12 &&
                    expiry.isNotBlank() &&
                    cvv.length >= 3
        else -> true
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Select Payment") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Text("Back")
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            Text("Choose Payment Method", style = MaterialTheme.typography.titleMedium)

            Spacer(Modifier.height(16.dp))

            PaymentOption("UPI", selected) {
                selected = it
                error = ""
            }
            PaymentOption("Credit Card", selected) {
                selected = it
                error = ""
            }
            PaymentOption("Cash on Delivery", selected) {
                selected = it
                error = ""
            }

            Spacer(Modifier.height(20.dp))

            // ================= FIELDS =================
            when (selected) {

                "UPI" -> {
                    OutlinedTextField(
                        value = upiId,
                        onValueChange = {
                            upiId = it
                            error = ""
                        },
                        label = { Text("Enter UPI ID (example@upi)") },
                        isError = error.isNotEmpty(),
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                "Credit Card" -> {
                    OutlinedTextField(
                        value = cardNumber,
                        onValueChange = {
                            cardNumber = it
                            error = ""
                        },
                        label = { Text("Card Number") },
                        isError = error.isNotEmpty(),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(8.dp))

                    Row {
                        OutlinedTextField(
                            value = expiry,
                            onValueChange = {
                                expiry = it
                                error = ""
                            },
                            label = { Text("MM/YY") },
                            modifier = Modifier.weight(1f)
                        )

                        Spacer(Modifier.width(8.dp))

                        OutlinedTextField(
                            value = cvv,
                            onValueChange = {
                                cvv = it
                                error = ""
                            },
                            label = { Text("CVV") },
                            visualTransformation = PasswordVisualTransformation(),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                "Cash on Delivery" -> {
                    Text("Pay with cash when your order arrives.")
                }
            }

            if (error.isNotEmpty()) {
                Spacer(Modifier.height(10.dp))
                Text(error, color = MaterialTheme.colorScheme.error)
            }

            Spacer(Modifier.height(30.dp))

            Button(
                onClick = {
                    if (isValid) {
                        onDone()
                    } else {
                        error = when (selected) {
                            "UPI" -> "Please enter valid UPI ID"
                            "Credit Card" -> "Enter valid card details"
                            else -> "Invalid payment details"
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = isValid
            ) {
                Text("Done")
            }
        }
    }
}

@Composable
fun PaymentOption(text: String, selected: String, onSelect: (String) -> Unit) {
    Row(Modifier.fillMaxWidth()) {
        RadioButton(
            selected = selected == text,
            onClick = { onSelect(text) }
        )
        Spacer(Modifier.width(8.dp))
        Text(text)
    }
}
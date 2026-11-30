package com.app.minggu4

import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

@Composable
fun KolomTeks(label: String, value: String, onValueChange: (String) -> Unit) {
    var isi by remember { mutableStateOf(value) }
    OutlinedTextField(
        value = isi,
        onValueChange = { isi = it; onValueChange(it) },
        label = { Text(label) }
    )
}
package com.app.minggu4

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun App() = MaterialTheme {
    Box(modifier = Modifier.statusBarsPadding().padding(16.dp)) {
        FormLaporan()
    }
}
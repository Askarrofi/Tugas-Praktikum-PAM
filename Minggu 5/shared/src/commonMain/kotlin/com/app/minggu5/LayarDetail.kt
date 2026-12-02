package com.app.minggu5

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.minggu4.LabelStatus
import com.app.minggu4.PenyimpananLaporan
import com.app.minggu4.StatusLaporan
import com.app.minggu4.label

@Composable
fun LayarDetail(state: DetailUiState, kembali: () -> Unit) {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        TextButton(onClick = {
            PenyimpananLaporan.ubahStatus(
                state.laporan.id,
                StatusLaporan.Selesai("Sudah diperbaiki")
            )
        }) {
            Text("Tandai Selesai")
        }
    }
}
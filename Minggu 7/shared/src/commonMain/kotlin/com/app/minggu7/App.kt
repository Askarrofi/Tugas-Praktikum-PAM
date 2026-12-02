package com.app.minggu7

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import id.ac.itera.laporkampus.db.LaporKampusDb
import id.ac.itera.laporkampus.db.LaporanEntity

@Composable
fun App(driverFactory: DriverFactory) = MaterialTheme {
    val db = remember { LaporKampusDb(driverFactory.createDriver()) }
    val q = db.laporanQueries

    LaunchedEffect(Unit) {
        q.simpan(7, "AC mati", "GKU 1 R201", "Diproses", "Pak Joko")
        q.simpan(8, "Kursi patah", "GKU 2 R305", "Baru", null)

        val semua: List<LaporanEntity> = q.semua().executeAsList()
        val satu: LaporanEntity? = q.byId(7).executeAsOneOrNull()
        println("Semua: $semua")
        println("Satu: $satu")
    }

    Text("Cek hasil query di Logcat / Terminal")
}
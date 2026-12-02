package com.app.minggu5

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.app.minggu4.FormLaporanScreen

@Composable
fun App() = MaterialTheme {
    LaporKampusApp()
}

@Composable
fun LaporKampusApp() {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = RuteBeranda) {
        composable<RuteBeranda> {
            LayarDaftar(
                bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                bukaForm = { nav.navigate(RuteForm) }
            )
        }
        composable<RuteDetail> { entry ->
            val rute: RuteDetail = entry.toRoute()
            LayarDetail(id = rute.id, kembali = { nav.popBackStack() })
        }
        composable<RuteForm> {
            FormLaporanScreen(selesai = { nav.popBackStack() })
        }
    }
}
package com.itera.pam.p9.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.hasCameraPermission

// Solusi Hands-on 2: Permission Check (Platform-Aware)

@Composable
fun Handson2ScreenSolusi() {
    val granted = hasCameraPermission()

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 2: Permission Check")
        Text(
            if (granted) "Status izin kamera: DIIZINKAN"
            else "Status izin kamera: DITOLAK ? aktifkan izin kamera di pengaturan"
        )
        Button(onClick = { }) {
            Text("Simulasikan Minta Izin")
        }
    }
}

package com.itera.pam.p9.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.getPlatformName
import com.itera.pam.p9.vibrate

// Solusi Hands-on 1: Getar Perangkat (expect/actual)

@Composable
fun Handson1ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 1: Getar Perangkat")
        Text("Platform: ${getPlatformName()}")
        Text("Android & iOS bergetar sungguhan, Desktop hanya mencetak log.")
        Button(onClick = { vibrate() }) {
            Text("Getar!")
        }
    }
}

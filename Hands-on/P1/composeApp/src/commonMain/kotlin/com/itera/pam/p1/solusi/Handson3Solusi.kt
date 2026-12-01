package com.itera.pam.p1.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p1.getPlatformName

// Solusi Hands-on 3: Layout Dasar ? Profile Card

@Composable
fun Handson3ScreenSolusi() {
    Card(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Rajendra Rifandhy Anandarianto")
            Text("124140099")
            Row {
                Text("Platform: ")
                Text(getPlatformName())
            }
        }
    }
}

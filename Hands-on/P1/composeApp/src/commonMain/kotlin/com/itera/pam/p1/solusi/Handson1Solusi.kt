package com.itera.pam.p1.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p1.getPlatformName

// Solusi Hands-on 1: Expect/Actual ? Info Platform

fun getGreetingMessageSolusi(): String = "Halo dari ${getPlatformName()}!"

@Composable
fun Handson1ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 1: Expect/Actual")
        Text(getGreetingMessageSolusi())
    }
}

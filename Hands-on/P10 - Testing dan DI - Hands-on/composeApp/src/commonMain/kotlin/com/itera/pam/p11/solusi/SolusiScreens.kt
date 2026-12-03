package com.itera.pam.p11.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Solusi P10: layar instruksional ? jawaban sesungguhnya ada di commonTest
// (CounterSolusiTest, SessionLoggerSolusiTest, KoinModuleSolusiTest).

@Composable
fun Handson1ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 1: Unit Test Dasar ? Counter")
        Text("Lihat: commonTest/.../p11/solusi/CounterSolusiTest.kt")
    }
}

@Composable
fun Handson2ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 2: Test Double ? Fake ClockProvider")
        Text("Lihat: commonTest/.../p11/solusi/SessionLoggerSolusiTest.kt")
    }
}

@Composable
fun Handson3ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 3: Koin DI Module")
        Text("Lihat: commonTest/.../p11/solusi/KoinModuleSolusiTest.kt")
    }
}

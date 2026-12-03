package com.itera.pam.p6.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

// Solusi Hands-on 1: Ktor Client Dasar & GET Request

@Serializable
data class RemoteUserSolusi(val id: Int, val name: String, val email: String)

private val clientSolusi = HttpClient {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
}

suspend fun fetchUsersSolusi(): List<RemoteUserSolusi> =
    clientSolusi.get("https://jsonplaceholder.typicode.com/users").body()

@Composable
fun Handson1ScreenSolusi() {
    var users by remember { mutableStateOf<List<RemoteUserSolusi>>(emptyList()) }

    LaunchedEffect(Unit) {
        users = fetchUsersSolusi()
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 1: Ktor Client")
        Text("Jumlah user: ${users.size}")
    }
}

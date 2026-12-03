package com.itera.pam.p6.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

// Solusi Hands-on 3: Tampilan Loading / Success / Error

@Composable
fun Handson3ScreenSolusi() {
    val holder = remember { UserListStateHolderSolusi() }
    val state by holder.state.collectAsState()
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) { holder.load() }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 3: Daftar User")
        when (val s = state) {
            is UiStateSolusi.Loading -> CircularProgressIndicator()
            is UiStateSolusi.Success -> LazyColumn {
                items(s.users) { user ->
                    Text("${user.name} - ${user.email}")
                }
            }
            is UiStateSolusi.Error -> {
                Text(s.message)
                Button(onClick = { scope.launch { holder.load() } }) {
                    Text("Coba Lagi")
                }
            }
        }
    }
}

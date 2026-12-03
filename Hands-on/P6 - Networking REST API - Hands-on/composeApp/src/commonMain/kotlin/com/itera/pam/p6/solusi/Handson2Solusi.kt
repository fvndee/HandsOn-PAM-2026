package com.itera.pam.p6.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

// Solusi Hands-on 2: Repository Pattern & Loading State

sealed class UiStateSolusi {
    data object Loading : UiStateSolusi()
    data class Success(val users: List<RemoteUserSolusi>) : UiStateSolusi()
    data class Error(val message: String) : UiStateSolusi()
}

class UserRepositorySolusi {
    suspend fun getUsers(): List<RemoteUserSolusi> = fetchUsersSolusi()
}

class UserListStateHolderSolusi(
    private val repository: UserRepositorySolusi = UserRepositorySolusi()
) {
    private val _state = MutableStateFlow<UiStateSolusi>(UiStateSolusi.Loading)
    val state: StateFlow<UiStateSolusi> = _state.asStateFlow()

    suspend fun load() {
        _state.value = UiStateSolusi.Loading
        try {
            _state.value = UiStateSolusi.Success(repository.getUsers())
        } catch (e: Exception) {
            _state.value = UiStateSolusi.Error(e.message ?: "Terjadi kesalahan")
        }
    }
}

@Composable
fun Handson2ScreenSolusi() {
    val holder = remember { UserListStateHolderSolusi() }
    val state by holder.state.collectAsState()

    LaunchedEffect(Unit) { holder.load() }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 2: Repository & Loading State")
        when (val s = state) {
            is UiStateSolusi.Loading -> Text("Memuat...")
            is UiStateSolusi.Success -> Text("Berhasil: ${s.users.size} user")
            is UiStateSolusi.Error -> Text("Gagal: ${s.message}")
        }
    }
}

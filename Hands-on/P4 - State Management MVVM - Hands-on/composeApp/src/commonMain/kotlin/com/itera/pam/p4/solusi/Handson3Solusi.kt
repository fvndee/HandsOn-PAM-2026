package com.itera.pam.p4.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// Solusi Latihan 3: Todo App dengan ViewModel (MVVM)

data class TodoSolusi(val id: Int, val text: String, val done: Boolean)

data class TodoUiStateSolusi(
    val todos: List<TodoSolusi> = emptyList(),
    val input: String = ""
)

class TodoViewModelSolusi : ViewModel() {
    private val _uiState = MutableStateFlow(TodoUiStateSolusi())
    val uiState: StateFlow<TodoUiStateSolusi> = _uiState.asStateFlow()

    fun onInputChange(text: String) {
        _uiState.update { it.copy(input = text) }
    }

    fun addTodo() {
        _uiState.update { state ->
            if (state.input.isBlank()) return@update state
            state.copy(
                todos = state.todos + TodoSolusi(state.todos.size, state.input, false),
                input = ""
            )
        }
    }

    fun toggleTodo(id: Int) {
        _uiState.update { state ->
            state.copy(
                todos = state.todos.map {
                    if (it.id == id) it.copy(done = !it.done) else it
                }
            )
        }
    }
}

@Composable
fun Handson3ScreenSolusi(viewModel: TodoViewModelSolusi = viewModel { TodoViewModelSolusi() }) {
    val uiState by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 3: Todo App dengan ViewModel")

        OutlinedTextField(
            value = uiState.input,
            onValueChange = viewModel::onInputChange,
            label = { Text("Todo baru") }
        )
        Button(onClick = viewModel::addTodo) {
            Text("Tambah")
        }

        LazyColumn {
            items(uiState.todos) { todo ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = todo.done,
                        onCheckedChange = { viewModel.toggleTodo(todo.id) }
                    )
                    Text(todo.text)
                }
            }
        }
    }
}

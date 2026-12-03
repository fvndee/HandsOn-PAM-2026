package com.itera.pam.p7.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p7.db.AppDatabase

// Solusi Hands-on 3: Offline-First ? Tampilkan & Hapus Catatan

@Composable
fun Handson3ScreenSolusi(database: AppDatabase) {
    val repository = remember { CatatanRepositorySolusi(database) }
    val catatanList by repository.getAll().collectAsState(initial = emptyList())

    var judul by remember { mutableStateOf("") }
    var isi by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 3: Offline-First Catatan")

        OutlinedTextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul") }
        )
        OutlinedTextField(
            value = isi,
            onValueChange = { isi = it },
            label = { Text("Isi") }
        )
        Button(
            onClick = {
                if (judul.isNotBlank()) {
                    repository.tambah(judul, isi)
                    judul = ""
                    isi = ""
                }
            }
        ) {
            Text("Tambah")
        }

        LazyColumn {
            items(catatanList) { catatan ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(catatan.judul)
                        Text(catatan.isi)
                    }
                    Button(onClick = { repository.hapus(catatan.id) }) {
                        Text("Hapus")
                    }
                }
            }
        }
    }
}

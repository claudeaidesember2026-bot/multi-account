package com.dedi.multiaccount
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class AkunTugas(val akun: String, val tugas: String, var selesai: Boolean = false)

class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  setContent { MaterialTheme { LayarUtama() } }
 }
}

@Composable
fun LayarUtama() {
 var akun by remember { mutableStateOf("") }
 var tugas by remember { mutableStateOf("") }
 val daftar = remember { mutableStateListOf(
  AkunTugas("Fanspage AI Kasih Tahu", "Posting fakta hari ini"),
  AkunTugas("TikTok", "Upload video maskot"),
  AkunTugas("GitHub", "Cek build aplikasi")
 ) }
 Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
  Text("Multi Account Tugas", style = MaterialTheme.typography.headlineMedium)
  Text("Kelola banyak akun dan tugasnya di satu tempat.")
  OutlinedTextField(akun, { akun = it }, label = { Text("Nama akun") }, modifier = Modifier.fillMaxWidth())
  OutlinedTextField(tugas, { tugas = it }, label = { Text("Tugas") }, modifier = Modifier.fillMaxWidth())
  Button(onClick = {
   if (akun.isNotBlank() && tugas.isNotBlank()) { daftar.add(AkunTugas(akun, tugas)); akun = ""; tugas = "" }
  }, modifier = Modifier.fillMaxWidth()) { Text("Tambah Tugas") }
  LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
   items(daftar) { item ->
    var selesai by remember(item) { mutableStateOf(item.selesai) }
    Card(Modifier.fillMaxWidth()) {
     Row(Modifier.padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
      Column(Modifier.weight(1f)) {
       Text(item.akun, style = MaterialTheme.typography.titleMedium)
       Text(item.tugas)
       Text(if (selesai) "Selesai" else "Belum selesai")
      }
      Checkbox(selesai, { selesai = it; item.selesai = it })
     }
    }
   }
  }
 }
}

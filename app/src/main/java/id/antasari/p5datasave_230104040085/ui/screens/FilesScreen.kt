package id.antasari.p5datasave_230104040085.ui.screens

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import java.io.*

@Composable
fun FilesScreen(navController: NavController? = null) {
    val context = LocalContext.current
    var title by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var savedText by remember { mutableStateOf("") }
    var isNewFile by remember { mutableStateOf(false) }

    val fileName = if (title.isNotEmpty()) "$title.txt" else "default.txt"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "File Handling Demo",
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
        )

        Text("Saved files: 2 • Selected", style = MaterialTheme.typography.bodySmall)

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next
            )
        )

        OutlinedTextField(
            value = note,
            onValueChange = { note = it },
            label = { Text("Your Note") },
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Done
            )
        )

        Text(
            text = "Character count: ${note.length}",
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        // ✅ Ganti Checkbox jadi Switch (seperti di modul)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("New File (Clear editor for a fresh note)")
            Switch(
                checked = isNewFile,
                onCheckedChange = { isNewFile = it }
            )
        }

        // ✅ Tombol SAVE, READ, DELETE
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(onClick = {
                if (isNewFile) {
                    note = ""
                    title = ""
                    savedText = ""
                    isNewFile = false
                } else {
                    saveFile(context, fileName, note)
                }
            }) {
                Text("SAVE")
            }

            Button(onClick = {
                savedText = readFile(context, fileName)
            }) {
                Text("READ")
            }

            Button(onClick = {
                deleteFile(context, fileName)
                savedText = ""
                title = ""
                note = ""
            }) {
                Text("DELETE")
            }
        }

        // ✅ Preview hasil read file
        if (savedText.isNotEmpty()) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                shape = MaterialTheme.shapes.medium
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text("Saved File Preview", fontWeight = FontWeight.Bold)
                    Divider()
                    Text(savedText)
                }
            }
        }
    }
}

// --- Fungsi untuk simpan, baca, dan hapus file ---
fun saveFile(context: Context, fileName: String, text: String) {
    try {
        val outputStream = context.openFileOutput(fileName, Context.MODE_PRIVATE)
        outputStream.write(text.toByteArray())
        outputStream.close()
    } catch (e: IOException) {
        e.printStackTrace()
    }
}

fun readFile(context: Context, fileName: String): String {
    return try {
        val inputStream = context.openFileInput(fileName)
        val reader = BufferedReader(InputStreamReader(inputStream))
        val result = reader.readText()
        reader.close()
        result
    } catch (e: IOException) {
        e.printStackTrace()
        ""
    }
}

fun deleteFile(context: Context, fileName: String) {
    context.deleteFile(fileName)
}

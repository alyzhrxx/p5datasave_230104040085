package id.antasari.p5datasave_230104040085.ui.screens

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun SharedPrefsScreen(navController: NavController? = null) {
    val context = LocalContext.current

    // State untuk input dan hasil data
    var name by remember { mutableStateOf("") }
    var nim by remember { mutableStateOf("") }
    var rememberMe by remember { mutableStateOf(false) }
    var darkMode by remember { mutableStateOf(false) }

    var savedName by remember { mutableStateOf("") }
    var savedNim by remember { mutableStateOf("") }
    var savedRemember by remember { mutableStateOf("") }
    var savedDarkMode by remember { mutableStateOf("") }

    val prefsName = "keva_prefs"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "SharedPreferences Demo",
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
        )

        // Input Name
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") },
            modifier = Modifier.fillMaxWidth()
        )

        // Input NIM
        OutlinedTextField(
            value = nim,
            onValueChange = { nim = it },
            label = { Text("NIM (Student ID)") },
            modifier = Modifier.fillMaxWidth()
        )

        // Switch "Remember Me"
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Remember Me")
            Switch(checked = rememberMe, onCheckedChange = { rememberMe = it })
        }

        // Switch "Dark Mode"
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Dark Mode Preference")
            Switch(checked = darkMode, onCheckedChange = { darkMode = it })
        }

        // Tombol Save / Read / Clear
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = {
                    saveToPrefs(context, prefsName, name, nim, rememberMe, darkMode)
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("SAVE")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    val (n, i, r, d) = readFromPrefs(context, prefsName)
                    savedName = n
                    savedNim = i
                    savedRemember = r
                    savedDarkMode = d
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("READ")
            }

            Spacer(modifier = Modifier.width(8.dp))

            OutlinedButton(
                onClick = {
                    clearPrefs(context, prefsName)
                    savedName = ""
                    savedNim = ""
                    savedRemember = ""
                    savedDarkMode = ""
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("CLEAR")
            }
        }

        // Preview hasil data tersimpan
        if (savedName.isNotEmpty() || savedNim.isNotEmpty()) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text("Saved Data Preview", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Divider()
                    Text("Name: $savedName")
                    Text("NIM: $savedNim")
                    Text("Remember: $savedRemember")
                    Text("Dark Mode: $savedDarkMode")
                }
            }
        }
    }
}

// 🧠 Fungsi simpan data ke SharedPreferences
fun saveToPrefs(
    context: Context,
    fileName: String,
    name: String,
    nim: String,
    rememberMe: Boolean,
    darkMode: Boolean
) {
    val prefs = context.getSharedPreferences(fileName, Context.MODE_PRIVATE)
    with(prefs.edit()) {
        putString("name", name)
        putString("nim", nim)
        putBoolean("remember", rememberMe)
        putBoolean("darkMode", darkMode)
        apply()
    }
}

// 📖 Fungsi baca data dari SharedPreferences
fun readFromPrefs(context: Context, fileName: String): List<String> {
    val prefs = context.getSharedPreferences(fileName, Context.MODE_PRIVATE)
    val name = prefs.getString("name", "") ?: ""
    val nim = prefs.getString("nim", "") ?: ""
    val remember = if (prefs.getBoolean("remember", false)) "Yes" else "No"
    val darkMode = if (prefs.getBoolean("darkMode", false)) "On" else "Off"
    return listOf(name, nim, remember, darkMode)
}

// ❌ Fungsi hapus semua data
fun clearPrefs(context: Context, fileName: String) {
    val prefs = context.getSharedPreferences(fileName, Context.MODE_PRIVATE)
    prefs.edit().clear().apply()
}

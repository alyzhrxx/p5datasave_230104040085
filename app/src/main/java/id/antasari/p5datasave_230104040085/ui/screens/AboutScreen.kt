package id.antasari.p5datasave_230104040085.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import id.antasari.p5datasave_230104040085.ui.components.KevaChip

@Composable
fun AboutScreen(navController: NavController? = null) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "About Keva",
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
        )

        // Info App
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(16.dp)) {
                Text("Keva App", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text("Keep-Value Data Saver Lab")
                Spacer(modifier = Modifier.height(8.dp))
                Text("Package Version", fontSize = 12.sp)
                KevaChip(text = "id.antasari.p5datasave_230104040084 v1.0(1)") // ✅ NIM diganti
            }
        }

        // Quick Tips
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(16.dp)) {
                Text("Quick Tips", fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    KevaChip(text = "SharedPreferences • key-value")
                    KevaChip(text = "File Handling • teks panjang")
                }
                KevaChip(text = "Internal Storage (aman)")
                KevaChip(text = "Tanpa runtime permission")
            }
        }

        // Note Card
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(16.dp)) {
                Text(
                    "Praktikum menekankan pemisahan layer UI – Repository agar mudah diuji & dipelihara.",
                    fontSize = 13.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = { /* nanti bisa ditambah share intent */ },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text("Share App")
        }
    }
}

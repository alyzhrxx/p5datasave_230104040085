package id.antasari.p5datasave_230104040085.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import id.antasari.p5datasave_230104040085.navigation.Screen

@Composable
fun HomeScreen(
    navController: NavController? = null,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Keep-Value Data Saver Lab",
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Educational Practicum Project",
            color = MaterialTheme.colorScheme.secondary,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Shared Preferences Card
        GradientCard(
            title = "SharedPreferences Demo",
            subtitle = "Save small data like name & NIM using key–value pairs",
            icon = Icons.Default.Settings,
            labels = listOf("Key-Value", "Persistent"),
            colors = listOf(Color(0xFF10B981), Color(0xFF059669))
        ) {
            navController?.navigate(Screen.SharedPrefs.route)
        }

        // File Handling Card
        GradientCard(
            title = "File Handling Demo",
            subtitle = "Write & read notes in internal storage",
            icon = Icons.Default.Folder,
            labels = listOf("Text Files", "Storage"),
            colors = listOf(Color(0xFF3B82F6), Color(0xFF1D4ED8))
        ) {
            navController?.navigate(Screen.Files.route)
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Info Tip
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFDCEAFE))
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "💡 Tip: SharedPreferences cocok untuk data kecil (string/boolean). File lebih fleksibel untuk teks panjang.",
                    fontSize = 13.sp,
                    color = Color(0xFF1E3A8A)
                )
            }
        }
    }
}

@Composable
fun GradientCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    labels: List<String>, // 🟢 dua chip label
    colors: List<Color>,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .height(140.dp),
        shape = RoundedCornerShape(20.dp),
        onClick = onClick
    ) {
        Box(
            modifier = Modifier
                .background(Brush.linearGradient(colors))
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.align(Alignment.CenterStart)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = Color.White,
                    modifier = Modifier.size(32.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = title,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Text(
                    text = subtitle,
                    color = Color.White.copy(alpha = 0.9f),
                    fontSize = 12.sp
                )
                Spacer(modifier = Modifier.height(8.dp))

                // 🟣 Tampilkan dua chip sejajar
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    labels.forEach { label ->
                        Box(
                            modifier = Modifier
                                .background(Color.White.copy(alpha = 0.3f), RoundedCornerShape(50))
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(text = label, color = Color.White, fontSize = 12.sp)
                        }
                    }
                }
            }
        }
    }
}

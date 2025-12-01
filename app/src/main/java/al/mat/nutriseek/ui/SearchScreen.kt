package al.mat.nutriseek.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SearchScreen(
    onNavigateToNutrition: (String) -> Unit
) {
    var input by remember { mutableStateOf("") }

    // Definisi Warna (Disamakan dengan screen Nutrisi)
    val HeaderBlue = Color(0xFF29B6F6)
    val SearchBarGray = Color(0xFFD6D6D6) // Abu-abu agak gelap untuk kolom search
    val ButtonBlue = Color(0xFF4FC3F7)
    val DividerColor = Color.DarkGray

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White) // Background layar putih
    ) {
        // --- 1. Header (Background Biru dengan Panah) ---
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .background(HeaderBlue)
                .padding(start = 16.dp, top = 32.dp), // Padding untuk status bar
            contentAlignment = Alignment.CenterStart
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Kembali",
                tint = Color.White,
                modifier = Modifier.size(32.dp)
            )
        }

        // --- 2. Konten Utama ---
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            // Custom Search Field
            TextField(
                value = input,
                onValueChange = { input = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp) // Sedikit lebih tinggi sesuai gambar
                    .clip(RoundedCornerShape(8.dp)), // Sudut membulat
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = SearchBarGray,
                    unfocusedContainerColor = SearchBarGray,
                    focusedIndicatorColor = Color.Transparent, // Hilangkan garis bawah saat aktif
                    unfocusedIndicatorColor = Color.Transparent, // Hilangkan garis bawah saat tidak aktif
                    disabledIndicatorColor = Color.Transparent,
                    cursorColor = Color.Black
                ),
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search Icon",
                        tint = Color.Gray,
                        modifier = Modifier.size(28.dp)
                    )
                },
                placeholder = {
                    Text(
                        text = "Cari resep masakan",
                        color = Color.Gray,
                        fontSize = 16.sp
                    )
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Garis Pemisah (Divider)
            HorizontalDivider(
                thickness = 1.dp,
                color = DividerColor
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Tombol Lihat Nutrisi
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = ButtonBlue),
                onClick = {
                    if (input.isNotEmpty()) {
                        onNavigateToNutrition(input)
                    }
                }
            ) {
                Text(
                    text = "Lihat Nutrisi Makanan!",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

package al.mat.nutriseek.ui

import al.mat.nutriseek.ui.model.NutrientData
import al.mat.nutriseek.viewmodel.NutritionViewModel
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NutritionScreen(
    foodName: String = "Nasi Padang",
    onBack: () -> Unit = {},
    viewModel: NutritionViewModel = viewModel()
) {
    // Panggil ViewModel untuk memuat data saat foodName berubah
    LaunchedEffect(foodName) {
        viewModel.loadNutrition(foodName)
    }

    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    // Ambil data dari ViewModel
    val dataNutrisi = viewModel.nutrientList
    val totalKkal = viewModel.totalKkal
    val isLoading = viewModel.isLoading
    val message = viewModel.message

    // Tampilkan Snackbar jika ada pesan dari ViewModel
    LaunchedEffect(message) {
        message?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearMessage()
        }
    }

    val headerBlue = Color(0xFF29B6F6)
    val bgGray = Color(0xFFF0F0F0)
    val highlightBlue = Color(0xFF29B6F6)
    val borderColor = Color.Gray.copy(alpha = 0.5f)

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Nutrisi", color = Color.White, fontWeight = FontWeight.SemiBold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = headerBlue)
            )
        },
        containerColor = bgGray
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp)
        ) {
            Text(
                text = "$foodName:",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.padding(top = 16.dp, bottom = 16.dp)
            )

            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp)) {

                    Text("Nutrisi", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Rincian Nutrisi", fontSize = 14.sp, color = Color.DarkGray)
                    Spacer(modifier = Modifier.height(8.dp))

                    if (isLoading && dataNutrisi.isEmpty()) {
                        Box(modifier = Modifier.fillMaxWidth().height(200.dp), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(color = highlightBlue)
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = 240.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(dataNutrisi) { item ->
                                NutrientRowView(
                                    item = item,
                                    borderColor = borderColor,
                                    onClick = {
                                        scope.launch {
                                            snackbarHostState.showSnackbar(
                                                message = "${item.label}: ${item.detailInfo}",
                                                actionLabel = "Tutup",
                                                duration = SnackbarDuration.Short
                                            )
                                        }
                                    }
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                    Text("Total Nutrisi Per Sajian", fontSize = 14.sp, color = Color.DarkGray)
                    Spacer(modifier = Modifier.height(8.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(40.dp)
                            .border(1.dp, borderColor, RoundedCornerShape(8.dp))
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color.White),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(0.6f)
                                .fillMaxHeight()
                                .background(highlightBlue)
                                .align(Alignment.CenterStart),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("${totalKkal.toInt()} Kcal", color = Color.White, fontSize = 14.sp, fontStyle = FontStyle.Italic, fontWeight = FontWeight.Medium)
                        }
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    Button(
                        onClick = { 
                            if (!isLoading) {
                                viewModel.addToJournal()
                            }
                        },
                        enabled = !isLoading && viewModel.currentFood != null,
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = highlightBlue),
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, Color.Black.copy(alpha = 0.1f))
                    ) {
                        if (isLoading) {
                            CircularProgressIndicator(
                                color = Color.White,
                                modifier = Modifier.size(24.dp),
                                strokeWidth = 2.dp
                            )
                        } else {
                            Text("Tambahkan ke Tracking", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun NutrientRowView(item: NutrientData, borderColor: Color, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(40.dp)
            .border(1.dp, borderColor, RoundedCornerShape(8.dp))
            .clip(RoundedCornerShape(8.dp))
            .background(item.color.copy(alpha = 0.8f))
            .clickable(onClick = onClick)
            .padding(horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(modifier = Modifier.size(32.dp).background(Color.White).border(1.dp, borderColor, RoundedCornerShape(4.dp)).padding(2.dp))
        Spacer(modifier = Modifier.width(12.dp))
        Text(text = item.label, fontSize = 14.sp, color = Color.Black)
        Spacer(modifier = Modifier.weight(1f))
        Text(text = "|", color = Color.Black.copy(alpha = 0.6f), fontWeight = FontWeight.Light)
        Spacer(modifier = Modifier.width(20.dp))
        Text(text = item.value, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.Black, softWrap = false)
        Spacer(modifier = Modifier.width(30.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewNutrientRowView() {
    val sampleItem = NutrientData(
        label = "Karbohidrat",
        value = "17 g",
        detailInfo = "Karbohidrat memberikan energi",
        color = Color(0xFFFFF176) // kuning muda
    )

    NutrientRowView(
        item = sampleItem,
        borderColor = Color.Gray.copy(alpha = 0.5f),
        onClick = {}
    )
}

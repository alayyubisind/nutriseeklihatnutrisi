package al.mat.nutriseek.ui

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel

// 1. Data Model (Kita taruh di sini aja biar jadi satu sama ViewModel)
data class NutrientData(
    val label: String,
    val value: String,
    val color: Color,
    val detailInfo: String
)

// 2. Class ViewModel
class NutritionViewModel : ViewModel() {
    val nutrientList = listOf(
        NutrientData("Karbohidrat", "180 g", Color(0xFFFF8A30), "Nutrisi utama untuk energi."),
        NutrientData("Protein", "45 g", Color(0xFF2ECC71), "Penting untuk pembentukan otot."),
        NutrientData("Lemak", "38 g", Color(0xFFAB47BC), "Sumber energi cadangan dan vitamin."),
        NutrientData("Gula", "17 g", Color(0xFF00BCD4), "Meningkatkan energi."),
        NutrientData("Serat", "10 g", Color(0xFF8BC34A), "Baik untuk pencernaan.")
    )
}
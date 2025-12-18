package al.mat.nutriseek.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import al.mat.nutriseek.data.FoodRepository
import al.mat.nutriseek.ui.model.NutrientData
import kotlinx.coroutines.launch

class NutritionViewModel : ViewModel() {

    private val repo = FoodRepository()

    var nutrientList = mutableStateListOf<NutrientData>()
        private set

    var totalKkal by mutableStateOf(0)
        private set

    fun loadNutrition(foodName: String) {
        viewModelScope.launch {
            val data = repo.getNutrition(foodName)

            if (data != null) {
                nutrientList.clear()

                nutrientList.add(
                    NutrientData("Karbohidrat", "${data.karbohidrat} g", Color(0xFFFF8A30), "Sumber energi utama.")
                )
                nutrientList.add(
                    NutrientData("Protein", "${data.protein} g", Color(0xFF2ECC71), "Pembentuk otot.")
                )
                nutrientList.add(
                    NutrientData("Lemak", "${data.lemak} g", Color(0xFFAB47BC), "Energi cadangan.")
                )
                nutrientList.add(
                    NutrientData("Gula", "${data.gula} g", Color(0xFF00BCD4), "Energi cepat.")
                )
                nutrientList.add(
                    NutrientData("Serat", "${data.serat} g", Color(0xFF8BC34A), "Baik untuk pencernaan.")
                )

                totalKkal = data.totalKkal
            }
        }
    }
}



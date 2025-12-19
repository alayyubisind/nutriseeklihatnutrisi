package al.mat.nutriseek.viewmodel

import al.mat.nutriseek.data.model.FoodItemResponse
import al.mat.nutriseek.data.repository.SupabaseFoodRepository
import al.mat.nutriseek.ui.model.NutrientData
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

class NutritionViewModel : ViewModel() {

    // Menggunakan Repository baru yang berbasis Retrofit
    private val repository = SupabaseFoodRepository()

    // State untuk list nutrisi yang ditampilkan di UI
    var nutrientList = mutableStateListOf<NutrientData>()
        private set

    // State untuk total kalori
    var totalKkal by mutableStateOf(0)
        private set

    // State untuk menyimpan data makanan yang sedang ditampilkan (untuk tracking)
    var currentFood by mutableStateOf<FoodItemResponse?>(null)
        private set

    // State UI untuk Loading dan Feedback
    var isLoading by mutableStateOf(false)
        private set
    
    var message by mutableStateOf<String?>(null)
        private set

    fun loadNutrition(foodName: String) {
        viewModelScope.launch {
            try {
                isLoading = true
                message = null
                
                // Menggunakan fungsi searchFood dari repository (Retrofit)
                val data = repository.searchFood(foodName)
                
                if (data != null) {
                    currentFood = data
                    updateNutrientList(data)
                } else {
                    message = "Makanan tidak ditemukan. Coba kata kunci lain."
                    // Kosongkan tampilan jika tidak ketemu
                    nutrientList.clear()
                    totalKkal = 0
                    currentFood = null
                }
            } catch (e: Exception) {
                message = "Error: ${e.localizedMessage}"
            } finally {
                isLoading = false
            }
        }
    }

    // Fungsi helper untuk memetakan data API ke model UI
    private fun updateNutrientList(data: FoodItemResponse) {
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

        totalKkal = data.totalKkal.roundToInt()
    }

    // Fungsi untuk menambahkan makanan saat ini ke Jurnal Harian (Tracking)
    fun addToJournal() {
        val food = currentFood
        if (food == null) return

        viewModelScope.launch {
            try {
                isLoading = true
                repository.addFoodToJournal(food)
                message = "Berhasil ditambahkan ke Tracking!"
            } catch (e: Exception) {
                message = "Gagal menyimpan: ${e.localizedMessage}"
            } finally {
                isLoading = false
            }
        }
    }
    
    // Fungsi untuk mereset pesan setelah ditampilkan (misal oleh Snackbar)
    fun clearMessage() {
        message = null
    }
}

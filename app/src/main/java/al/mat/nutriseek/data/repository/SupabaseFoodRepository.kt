package al.mat.nutriseek.data.repository

import al.mat.nutriseek.data.model.DailyIntakeRequest
import al.mat.nutriseek.data.model.FoodItemResponse
import al.mat.nutriseek.network.RetrofitClient
import al.mat.nutriseek.network.TrackingApiService
import java.time.LocalDate

class SupabaseFoodRepository {

    private val apiService: TrackingApiService by lazy {
        RetrofitClient.retrofit.create(TrackingApiService::class.java)
    }
    
    // Fungsi untuk mencari makanan menggunakan Retrofit
    suspend fun searchFood(query: String): FoodItemResponse? {
        return try {
            // Membentuk query pencarian 'ilike' untuk case-insensitive
            val searchPattern = "ilike.%$query%"
            
            // Memanggil API
            val responseList = apiService.findFoodItem(searchPattern)
            
            // Mengembalikan item pertama jika ditemukan
            responseList.firstOrNull()
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    // Fungsi untuk menambahkan makanan ke jurnal harian
    suspend fun addFoodToJournal(food: FoodItemResponse) {
        try {
            // Menggunakan tanggal hari ini (YYYY-MM-DD)
            val today = LocalDate.now().toString()
            
            // Pastikan food.id ada. Jika null (karena belum disimpan), 
            // idealnya harus simpan dulu ke master data, tapi asumsi API read-only dulu.
            val foodId = food.id ?: return 

            val request = DailyIntakeRequest(
                foodId = foodId,
                date = today,
                amount = 1 // Default 1 porsi
            )

            val response = apiService.insertDailyIntake(request)
            if (!response.isSuccessful) {
                throw Exception("Gagal menyimpan tracking: ${response.code()}")
            }
        } catch (e: Exception) {
            e.printStackTrace()
            throw e
        }
    }

    // Fungsi menghapus jurnal
    suspend fun deleteFoodFromJournal(id: Int) {
        val idParam = "eq.$id"
        val response = apiService.deleteDailyIntake(idParam)
        
        if (!response.isSuccessful) {
            throw Exception("Gagal menghapus data: ${response.code()}")
        }
    }
}

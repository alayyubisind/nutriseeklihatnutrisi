package al.mat.nutriseek.network

import al.mat.nutriseek.data.model.DailyIntakeRequest
import al.mat.nutriseek.data.model.FoodItemResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface TrackingApiService {
    
    // Mencari data makanan berdasarkan nama (Pattern Matching/ilike)
    // Supabase menggunakan format filter: column=operator.value
    // Contoh: name=ilike.%bakso%
    @GET("rest/v1/nutrition_table")
    suspend fun findFoodItem(
        @Query("nama_makan") query: String, // query parameter: nama_makan=ilike.%keyword%
        @Query("select") select: String = "*"
    ): List<FoodItemResponse>

    // Menambahkan data asupan harian (Tracking)
    // Pastikan tabel di Supabase bernama 'daily_intakes' atau sesuaikan
    @POST("rest/v1/daily_intakes")
    suspend fun insertDailyIntake(
        @Body intake: DailyIntakeRequest
    ): Response<Unit>

    // Menghapus data asupan harian berdasarkan ID
    // Endpoint: /rest/v1/daily_intakes?id=eq.{id}
    @DELETE("rest/v1/daily_intakes")
    suspend fun deleteDailyIntake(
        @Query("id") idQuery: String // Format: eq.123
    ): Response<Unit>
}

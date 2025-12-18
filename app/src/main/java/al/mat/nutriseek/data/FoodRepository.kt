package al.mat.nutriseek.data

import al.mat.nutriseek.data.model.FoodNutrition
import al.mat.nutriseek.network.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest

class FoodRepository {

    private val supabase = SupabaseClient.client
    suspend fun getNutrition(foodName: String): FoodNutrition? {
        return try {
            supabase.postgrest["nutrition_table"]
                .select {
                    filter {
                        ilike("nama_makan", "%$foodName%")
                    }
                }
                .decodeList<FoodNutrition>()
                .firstOrNull()
        } catch (e: Exception) {
            println("Error fetching nutrition data: ${e.message}")
            null
        }
    }
}



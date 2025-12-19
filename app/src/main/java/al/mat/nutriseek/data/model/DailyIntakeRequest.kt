package al.mat.nutriseek.data.model

import com.google.gson.annotations.SerializedName

data class DailyIntakeRequest(
    @SerializedName("food_id")
    val foodId: Long,
    
    @SerializedName("date")
    val date: String, // Format: YYYY-MM-DD
    
    @SerializedName("amount")
    val amount: Int = 1 // Default 1 porsi
)

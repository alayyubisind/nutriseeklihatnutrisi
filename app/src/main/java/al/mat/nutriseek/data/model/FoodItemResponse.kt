package al.mat.nutriseek.data.model

import com.google.gson.annotations.SerializedName

// Model untuk respon dari API (GSON)
data class FoodItemResponse(
    @SerializedName("id")
    val id: Long? = null,

    @SerializedName("nama_makan")
    val namaMakan: String,

    @SerializedName("karbohidrat")
    val karbohidrat: Double,

    @SerializedName("protein")
    val protein: Double,

    @SerializedName("lemak")
    val lemak: Double,

    @SerializedName("gula")
    val gula: Double,

    @SerializedName("serat")
    val serat: Double,

    @SerializedName("total_kkal")
    val totalKkal: Double
)

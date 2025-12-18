package al.mat.nutriseek.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FoodNutrition(

    @SerialName("id")
    val id: Long,

    @SerialName("nama_makan")
    val namaMakan: String,

    @SerialName("karbohidrat")
    val karbohidrat: Int,

    @SerialName("protein")
    val protein: Int,

    @SerialName("lemak")
    val lemak: Int,

    @SerialName("gula")
    val gula: Int,

    @SerialName("serat")
    val serat: Int,

    @SerialName("total_kkal")
    val totalKkal: Int
)

package fi.project.petcare.domain.model

data class NutritionInfo(
    val id: String,
    val foodName: String,
    val brand: String,
    val caloriesPer100g: Double,
    val protein: Double,
    val fat: Double,
    val fiber: Double,
    val barcode: String? = null
)

data class FeedingPlan(
    val petId: String,
    val dailyCalorieTarget: Double,
    val mealsPerDay: Int,
    val currentFoodId: String? = null
)

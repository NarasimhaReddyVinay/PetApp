package fi.project.petcare.domain.model

data class PetPlace(
    val id: String,
    val name: String,
    val type: PlaceType,
    val latitude: Double,
    val longitude: Double,
    val address: String,
    val rating: Float,
    val isPetFriendly: Boolean = true
)

enum class PlaceType {
    PARK, CAFE, HOTEL, VET, STORE
}

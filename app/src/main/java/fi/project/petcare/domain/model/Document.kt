package fi.project.petcare.domain.model

import java.util.Date

data class Document(
    val id: String,
    val petId: String,
    val title: String,
    val type: DocumentType,
    val fileUrl: String,
    val uploadDate: Date,
    val expiryDate: Date? = null
)

enum class DocumentType {
    INSURANCE, TRAVEL_PERMIT, MICROCHIP_CERT, OWNERSHIP_PAPERS, OTHER
}

package fi.project.petcare.domain.model

import java.util.Date

data class JournalEntry(
    val id: String,
    val petId: String,
    val type: JournalType,
    val timestamp: Date,
    val notes: String? = null,
    val mood: String? = null
)

enum class JournalType {
    FEEDING, WALK, TOILET, PLAYTIME, SLEEP
}

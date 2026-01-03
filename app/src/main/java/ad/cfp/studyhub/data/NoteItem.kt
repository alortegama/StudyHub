package ad.cfp.studyhub.data

data class NoteItem(
    val id: Long,
    val titol: String,
    val resum: String,
    val etiqueta: String,
    val favorit: Boolean
)
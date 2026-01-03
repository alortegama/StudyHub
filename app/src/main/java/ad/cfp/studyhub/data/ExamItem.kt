package ad.cfp.studyhub.data

data class ExamItem(
    val id: Long,
    val assignatura: String,
    val data: String,
    val lloc: String,
    val preparat: Boolean,
    val favorit: Boolean
)
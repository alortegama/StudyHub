package ad.cfp.studyhub.data

data class TaskItem(
    val id: Long,
    val titol: String,
    val descripcio: String,
    val dataLimit: String,
    val prioritat: String,
    val fet: Boolean,
    val favorit: Boolean
)

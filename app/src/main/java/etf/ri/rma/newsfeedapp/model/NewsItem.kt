package etf.ri.rma.newsfeedapp.model
import java.util.UUID

data class NewsItem(
    val uuid: String = UUID.randomUUID().toString(),
    val title: String,
    val snippet: String,
    val imageUrl: String?,
    val category: String,
    var isFeatured: Boolean,
    val source: String,
    val publishedDate: String,
    var imageTags: List<String>? = emptyList()
)


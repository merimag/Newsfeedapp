package etf.ri.rma.newsfeedapp.model

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "News", indices = [Index(value = ["uuid"], unique = true)])
data class News(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val uuid: String,
    val title: String,
    val snippet: String,
    val imageUrl: String?,
    val isFeatured: Boolean,
    val source: String,
    val category: String,
    val publishedDate: String
)
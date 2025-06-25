package etf.ri.rma.newsfeedapp.model
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey

@Entity(
    tableName = "NewsTags",
    primaryKeys = ["newsId", "tagsId"],
    foreignKeys = [
        ForeignKey(
            entity = News::class,
            parentColumns = ["id"],
            childColumns = ["newsId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Tags::class,
            parentColumns = ["id"],
            childColumns = ["tagsId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class NewsTags(
    val newsId: Int,
    @ColumnInfo(index = true)
    val tagsId: Long
)

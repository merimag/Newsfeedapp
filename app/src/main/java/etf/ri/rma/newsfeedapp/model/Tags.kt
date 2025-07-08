package etf.ri.rma.newsfeedapp.model

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "Tags", indices = [Index(value = ["value"], unique = true)])
data class TagsEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
     val value: String
)

data class Tags(
    val value: String,
    val confidence: Double
)
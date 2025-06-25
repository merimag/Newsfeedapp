

package etf.ri.rma.newsfeedapp.model

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "Tags",
    indices = [Index(value = ["value"], unique = true)]
)
data class Tags(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val value: String
)
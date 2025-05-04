package etf.ri.rma.newsfeedapp.screen

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList


object FilterState {
    var selectedCategory: String by mutableStateOf("Sve")
    var dateRange: String? by mutableStateOf(null)
    var unwantedWords: SnapshotStateList<String> = SnapshotStateList()



    fun applyFilters(category: String, dateRange: String?, words: List<String>, apply: Boolean) {
        this.selectedCategory = category
        this.dateRange = dateRange
        unwantedWords.clear()
        unwantedWords.addAll(words)
    }

    fun resetFilters() {
        selectedCategory = "Sve"
        dateRange = null
        unwantedWords.clear()
    }
}
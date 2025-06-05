package etf.ri.rma.newsfeedapp.screen

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf


object FilterState {
    val selectedCategory = mutableStateOf("Sve")
    val showFeaturedOnly = mutableStateOf(false)
    val searchQuery = mutableStateOf("")
    val dateRange = mutableStateOf<String?>(null)
    val unwantedWords = mutableStateListOf<String>()


    fun resetFilters() {
        selectedCategory.value = "Sve"
        showFeaturedOnly.value = false
        searchQuery.value = ""
        dateRange.value = null
        unwantedWords.clear()
    }
}
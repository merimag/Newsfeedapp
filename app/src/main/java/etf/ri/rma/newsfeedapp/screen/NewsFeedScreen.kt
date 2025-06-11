package etf.ri.rma.newsfeedapp.screen

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import etf.ri.rma.newsfeedapp.data.network.NewsDAO
import etf.ri.rma.newsfeedapp.model.NewsItem
import etf.ri.rma.newsfeedapp.ui.theme.Crna
import etf.ri.rma.newsfeedapp.ui.theme.Narandzasta
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.filled.Search
import etf.ri.rma.newsfeedapp.data.Constants


@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FilterChips(
    selectedCategory: String,
    onCategorySelected: (String) -> Unit,
    onMoreFiltersClick: (() -> Unit)? = null
) {
    val odabranoDugme = if (isSystemInDarkTheme()) Narandzasta else Crna
    val odabranaLabela = Color.White
    val dugme = if (isSystemInDarkTheme()) Crna else Narandzasta
    val neodabranaLabela = Color.White
    val categories = Constants.UI_CATEGORIES

    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 100.dp),
        modifier = Modifier.padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(categories) { category ->
            val selected = selectedCategory == category
            FilterChip(
                selected = selected,
                onClick = {
                    if (!selected) {
                        onCategorySelected(category)
                    }
                },
                label = { Text(category) },
                modifier = Modifier.testTag(
                    when (category) {
                        "Politika" -> "filter_chip_pol"
                        "Sport" -> "filter_chip_spo"
                        "Nauka" -> "filter_chip_nauka"
                        "Ekonomija" -> "filter_chip_ekonomija"
                        "Tehnologija" -> "filter_chip_tehnologija"
                        "Zdravlje" -> "filter_chip_zdravlje"
                        "Zabava" -> "filter_chip_zabava"
                        "Sve" -> "filter_chip_all"
                        else -> "filter_chip_none"
                    }
                ),
                shape = RoundedCornerShape(20.dp),
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = odabranoDugme,
                    selectedLabelColor = odabranaLabela,
                    containerColor = dugme,
                    labelColor = neodabranaLabela,
                )
            )
        }
        if (onMoreFiltersClick != null) {
            item {
                FilterChip(
                    selected = false,
                    onClick = onMoreFiltersClick,
                    label = { Text("Više filtera ...") },
                    modifier = Modifier.testTag("filter_chip_more"),
                    shape = RoundedCornerShape(20.dp),
                    colors = FilterChipDefaults.filterChipColors(
                        containerColor = dugme,
                        labelColor = neodabranaLabela
                    )
                )
            }
        }
    }
}



@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsFeedScreen(navController: NavController) {

    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val newsItems = remember { mutableStateListOf<NewsItem>() }

    val coroutineScope = rememberCoroutineScope()
    val newsDao = remember { NewsDAO() }
    var searchQuery by remember { mutableStateOf("") }

    val onSearchClicked = {
        if (searchQuery.isNotBlank()) {
            coroutineScope.launch {
                isLoading = true
                errorMessage = null
                try {
                    val results = newsDao.searchNews(searchQuery)
                    newsItems.clear()
                    newsItems.addAll(results)
                } catch (e: Exception) {
                    errorMessage = "Greška: ${e.message}"
                } finally {
                    isLoading = false
                }
            }
        }
    }

    val fetchAndApplyFilters: suspend () -> Unit = {
        isLoading = true
        errorMessage = null
        try {
            val initialNewsList = if (FilterState.selectedCategory.value == "Sve") {
                newsDao.getAllStories()
            } else {
                newsDao.getTopStoriesByCategory(FilterState.selectedCategory.value)
            }

            val queryFilteredNews = if (FilterState.searchQuery.value.isNotBlank()) {
                initialNewsList.filter {
                    it.title.contains(FilterState.searchQuery.value, ignoreCase = true) ||
                            it.snippet.contains(FilterState.searchQuery.value, ignoreCase = true)
                }
            } else {
                initialNewsList
            }

            val dateRangeFilteredNews = FilterState.dateRange.value?.let { range ->
                try {
                    val formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy")
                    val datumi = range.split(";")
                    if (datumi.size == 2) {
                        val startDate = LocalDate.parse(datumi[0], formatter)
                        val endDate = LocalDate.parse(datumi[1], formatter)
                        queryFilteredNews.filter {
                            try {
                                val newsDate = LocalDate.parse(it.publishedDate, formatter)
                                !newsDate.isBefore(startDate) && !newsDate.isAfter(endDate)
                            } catch (e: DateTimeParseException) {
                                false
                            }
                        }
                    } else {
                        queryFilteredNews
                    }
                } catch (e: Exception) {
                    Log.e("NewsFeedScreen", "Error parsing date range: ${e.message}")
                    queryFilteredNews
                }
            } ?: queryFilteredNews

            val finalFilteredNews = if (FilterState.unwantedWords.isNotEmpty()) {
                dateRangeFilteredNews.filter { newsItem ->
                    FilterState.unwantedWords.none { unwantedWord ->
                        newsItem.title.contains(unwantedWord, ignoreCase = true) ||
                                newsItem.snippet.contains(unwantedWord, ignoreCase = true)
                    }
                }
            } else {
                dateRangeFilteredNews
            }

            val sortedNews = finalFilteredNews.sortedByDescending {
                try {
                    LocalDate.parse(it.publishedDate, DateTimeFormatter.ofPattern("dd-MM-yyyy"))
                } catch (e: DateTimeParseException) {
                    LocalDate.MIN
                }
            }

            newsItems.clear()
            newsItems.addAll(sortedNews)

        } catch (e: Exception) {
            errorMessage = "Greška pri učitavanju vijesti: ${e.localizedMessage}"
            Log.e("NewsFeedScreen", "Error fetching and filtering news: ${e.message}", e)
        } finally {
            isLoading = false
        }
    }
    LaunchedEffect(
        FilterState.selectedCategory.value,
        FilterState.searchQuery.value,
        FilterState.dateRange.value,
        FilterState.unwantedWords.toList()
    ) {
        delay(300)
        fetchAndApplyFilters()
    }

    val onRefresh: () -> Unit = {
        coroutineScope.launch {
            FilterState.resetFilters()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("News Feed") },
                actions = {
                    IconButton(onClick = onRefresh, modifier = Modifier.testTag("refresh_button")) {
                        Icon(Icons.Default.Refresh, contentDescription = "Osvježi")
                    }
                    IconButton(onClick = { navController.navigate("/filter") }, modifier = Modifier.testTag("filter_button")) {
                        Icon(Icons.Default.Tune, contentDescription = "Filteri")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (isLoading) {
                LinearProgressIndicator(modifier = Modifier.fillMaxWidth().height(4.dp))
            }
            errorMessage?.let { message ->
                Text(
                    text = message,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.fillMaxWidth().padding(8.dp),
                    textAlign = TextAlign.Center
                )
            }

            FilterChips(
                selectedCategory = FilterState.selectedCategory.value,
                onCategorySelected = { category ->
                    FilterState.selectedCategory.value = category
                }
            ) {
                navController.navigate("/filter")
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    label = { Text("Pretraži (npr. 'sport I politika')") },
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
                IconButton(onClick = onSearchClicked) {
                    Icon(Icons.Default.Search, contentDescription = "Pretraži")
                }
            }

            if (newsItems.isEmpty() && !isLoading && errorMessage == null) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(
                        text = "Nema rezultata za odabrane filtere.",
                        style = MaterialTheme.typography.headlineSmall,
                        color = Color.Gray,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            } else {
                NewsList(
                    vijesti = newsItems,
                    odabranaKategorija = FilterState.selectedCategory.value,
                    onNewsClick = { newsId ->
                        navController.navigate("/details/$newsId") {
                            popUpTo("/home") { inclusive = false }
                        }
                    }
                )
            }
        }
    }
}
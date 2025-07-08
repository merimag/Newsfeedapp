package etf.ri.rma.newsfeedapp.screen

import android.Manifest
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import etf.ri.rma.newsfeedapp.data.NewsDatabase
import etf.ri.rma.newsfeedapp.data.network.NewsDAO
import etf.ri.rma.newsfeedapp.model.NewsItem
import etf.ri.rma.newsfeedapp.util.ConnectivityUtil
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException



@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FilterChips(
    selectedCategory: String,
    onCategorySelected: (String) -> Unit,
    onMoreFiltersClick: () -> Unit
) {
    val categories = listOf("Sve", "Politika", "Sport", "Ekonomija", "Tehnologija", "Nauka", "Zdravlje", "Zabava")

    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 100.dp),
        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp).heightIn(max=150.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(categories) { category ->
            FilterChip(
                selected = selectedCategory == category,
                onClick = { if (selectedCategory != category) onCategorySelected(category) },
                label = { Text(category) },
                modifier = Modifier.testTag("filter_chip_${category.lowercase()}"),
                shape = RoundedCornerShape(20.dp)
            )
        }
        item {
            FilterChip(
                selected = false,
                onClick = onMoreFiltersClick,
                label = { Text("Više...") },
                modifier = Modifier.testTag("filter_chip_more"),
                shape = RoundedCornerShape(20.dp)
            )
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsFeedScreen(navController: NavController) {
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    val featuredNewsItems = remember { mutableStateListOf<NewsItem>() }
    val regularNewsItems = remember { mutableStateListOf<NewsItem>() }

    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val savedNewsDAO = remember { NewsDatabase.getDatabase(context).savedNewsDAO() }
    val newsDao = remember { NewsDAO(savedNewsDAO) }

    @RequiresPermission(Manifest.permission.ACCESS_NETWORK_STATE)
    suspend fun fetchAndApplyFilters() {
        isLoading = true
        errorMessage = null
        try {
            val isOnline = ConnectivityUtil.isOnline(context)
            var initialNewsList: List<NewsItem>

            if (isOnline) {
                initialNewsList = if (FilterState.selectedCategory.value == "Sve") {
                    newsDao.searchNews("")
                } else {
                    newsDao.getTopStoriesByCategory(FilterState.selectedCategory.value)
                }
            } else {
                errorMessage = "Nema internet konekcije. Prikazuju se sačuvane vijesti."
                initialNewsList = if (FilterState.selectedCategory.value == "Sve") {
                    savedNewsDAO.allNews()
                } else {
                    savedNewsDAO.getNewsWithCategory(FilterState.selectedCategory.value)
                }
            }
            val queryFilteredNews = if (FilterState.searchQuery.value.isNotBlank()) {
                initialNewsList.filter {
                    it.title.contains(FilterState.searchQuery.value, ignoreCase = true) ||
                            it.snippet.contains(FilterState.searchQuery.value, ignoreCase = true)
                }
            } else { initialNewsList }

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
                            } catch (e: DateTimeParseException) { false }
                        }
                    } else { queryFilteredNews }
                } catch (e: Exception) { queryFilteredNews }
            } ?: queryFilteredNews

            val finalFilteredNews = if (FilterState.unwantedWords.isNotEmpty()) {
                dateRangeFilteredNews.filter { newsItem ->
                    FilterState.unwantedWords.none { unwantedWord ->
                        newsItem.title.contains(unwantedWord, ignoreCase = true) ||
                                newsItem.snippet.contains(unwantedWord, ignoreCase = true)
                    }
                }
            } else { dateRangeFilteredNews }

            val sortedNews = finalFilteredNews.sortedByDescending {
                try { LocalDate.parse(it.publishedDate, DateTimeFormatter.ofPattern("dd-MM-yyyy")) }
                catch (e: DateTimeParseException) { LocalDate.MIN }
            }

            featuredNewsItems.clear()
            regularNewsItems.clear()

            if (FilterState.showFeaturedOnly.value) {
                regularNewsItems.addAll(sortedNews.filter { it.isFeatured })
            } else {
                featuredNewsItems.addAll(sortedNews.filter { it.isFeatured }.take(2))
                regularNewsItems.addAll(sortedNews.filter { !it.isFeatured })
            }

        } catch (e: Exception) {
            errorMessage = "Greška pri učitavanju: ${e.message}"
            Log.e("NewsFeedScreen", "Error", e)
        } finally {
            isLoading = false
        }
    }

    LaunchedEffect(
        FilterState.selectedCategory.value,
        FilterState.showFeaturedOnly.value,
        FilterState.searchQuery.value,
        FilterState.dateRange.value,
        FilterState.unwantedWords.toList()
    ) {
        delay(300)
        fetchAndApplyFilters()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("News Feed") },
                actions = {
                    IconButton(onClick = { coroutineScope.launch { fetchAndApplyFilters() } }, modifier = Modifier.testTag("refresh_button")) {
                        Icon(Icons.Default.Refresh, contentDescription = "Osvježi")
                    }
                    IconButton(onClick = { navController.navigate("filter") }, modifier = Modifier.testTag("filter_button")) {
                        Icon(Icons.Default.Tune, contentDescription = "Filteri")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            if (isLoading) {
                LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            }

            errorMessage?.let { message ->
                Text(
                    text = message,
                    color = if (message.startsWith("Greška")) MaterialTheme.colorScheme.error else Color.Gray,
                    modifier = Modifier.fillMaxWidth().padding(8.dp),
                    textAlign = TextAlign.Center
                )
            }

            FilterChips(
                selectedCategory = FilterState.selectedCategory.value,
                onCategorySelected = { FilterState.selectedCategory.value = it },
                onMoreFiltersClick = { navController.navigate("filter") }
            )

            OutlinedTextField(
                value = FilterState.searchQuery.value,
                onValueChange = { FilterState.searchQuery.value = it },
                label = { Text("Pretraži vijesti...") },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 4.dp),
                singleLine = true
            )

            if (!isLoading && regularNewsItems.isEmpty() && featuredNewsItems.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(
                        text = "Nema rezultata za odabrane filtere.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.Gray,
                        modifier = Modifier.padding(16.dp),
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    if (featuredNewsItems.isNotEmpty()) {
                        item {
                            Text(
                                text = "Istaknute vijesti",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(16.dp, 8.dp, 16.dp, 0.dp)
                            )
                        }
                        items(featuredNewsItems, key = { it.uuid }) { news ->
                            OutlinedCard(Modifier.padding(horizontal=16.dp, vertical = 4.dp).clickable { navController.navigate("details/${news.uuid}") }) {
                                Text(news.title, modifier = Modifier.padding(16.dp))
                            }
                        }
                        item { Divider(modifier = Modifier.padding(16.dp)) }
                    }

                    items(regularNewsItems, key = { it.uuid }) { news ->
                        OutlinedCard(Modifier.padding(horizontal=16.dp, vertical = 4.dp).clickable { navController.navigate("details/${news.uuid}") }) {
                            Text(news.title, modifier = Modifier.padding(16.dp))
                        }
                    }
                }
            }
        }
    }
}
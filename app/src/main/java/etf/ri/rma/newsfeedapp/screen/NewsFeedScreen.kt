package etf.ri.rma.newsfeedapp.screen // Prilagodite package name ako je drugačiji

import android.Manifest
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
<<<<<<< Updated upstream
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
=======
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
>>>>>>> Stashed changes
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import etf.ri.rma.newsfeedapp.data.Constants
import etf.ri.rma.newsfeedapp.data.NewsDatabase
import etf.ri.rma.newsfeedapp.data.network.NewsDAO
import etf.ri.rma.newsfeedapp.model.NewsItem
import etf.ri.rma.newsfeedapp.ui.theme.Crna
import etf.ri.rma.newsfeedapp.ui.theme.Narandzasta
import etf.ri.rma.newsfeedapp.util.ConnectivityUtil
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
<<<<<<< Updated upstream
import androidx.compose.foundation.lazy.LazyColumn

=======
>>>>>>> Stashed changes

// Vaša FilterChips funkcija je ovdje (bez promjena u odnosu na prethodnu verziju)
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
    val categories = listOf("Sve", "Politika", "Sport", "Ekonomija", "Tehnologija", "Nauka", "Zdravlje", "Zabava")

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
<<<<<<< Updated upstream


// --- NewsFeedScreen Composable ---
=======
>>>>>>> Stashed changes
@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsFeedScreen(navController: NavController) {

    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
<<<<<<< Updated upstream

    val featuredNewsItems = remember { mutableStateListOf<NewsItem>() }
    val regularNewsItems = remember { mutableStateListOf<NewsItem>() }

    val coroutineScope = rememberCoroutineScope()
    val newsDao = remember { NewsDAO() }
=======
    val newsItems = remember { mutableStateListOf<NewsItem>() }
    val coroutineScope = rememberCoroutineScope()
    var searchQuery by remember { mutableStateOf("") }

    val context = LocalContext.current
    val savedNewsDAO = remember { NewsDatabase.getInstance(context).savedNewsDAO() }
    val newsDao = remember { NewsDAO(savedNewsDAO) }

    val onSearchClicked = {
        if (searchQuery.isNotBlank()) {
            coroutineScope.launch {
                isLoading = true
                errorMessage = null
                try {
                    val isOnline = ConnectivityUtil.isOnline(context)
                    val results = if (isOnline) {
                        newsDao.searchNews(searchQuery)
                    } else {
                        val allSavedNews = savedNewsDAO.allNews()
                        allSavedNews.filter {
                            it.title.contains(searchQuery, ignoreCase = true)
                        }
                    }
                    newsItems.clear()
                    newsItems.addAll(results)
                } catch (e: Exception) {
                    errorMessage = "Greška prilikom pretrage: ${e.message}"
                } finally {
                    isLoading = false
                }
            }
        }
    }
>>>>>>> Stashed changes

    @RequiresPermission(Manifest.permission.ACCESS_NETWORK_STATE)
    suspend fun fetchAndApplyFilters() {
        isLoading = true
        errorMessage = null
        try {
<<<<<<< Updated upstream
            val allNews = newsDao.getAllStories()

            val sortedNews = allNews.sortedByDescending {
                try {
                    LocalDate.parse(it.publishedDate, DateTimeFormatter.ofPattern("dd-MM-yyyy"))
                } catch (e: DateTimeParseException) {
                    LocalDate.MIN
                }
            }

            val categoryFilteredNews = if (FilterState.selectedCategory.value == "Sve") {
                sortedNews
            } else {
                sortedNews.filter { it.category.equals(FilterState.selectedCategory.value, ignoreCase = true) }
=======
            val isOnline = ConnectivityUtil.isOnline(context)
            val initialNewsList: List<NewsItem>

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
>>>>>>> Stashed changes
            }

            val queryFilteredNews = if (FilterState.searchQuery.value.isNotBlank()) {
                categoryFilteredNews.filter {
                    it.title.contains(FilterState.searchQuery.value, ignoreCase = true) ||
                            it.snippet.contains(FilterState.searchQuery.value, ignoreCase = true)
                }
            } else {
                categoryFilteredNews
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

<<<<<<< Updated upstream
            val allFeatured = finalFilteredNews.filter { it.isFeatured }
            val allRegular = finalFilteredNews.filter { !it.isFeatured }
=======

            val sortedNews = finalFilteredNews.sortedByDescending {
                try {
                    LocalDate.parse(it.publishedDate, DateTimeFormatter.ofPattern("dd-MM-yyyy"))
                } catch (e: DateTimeParseException) {
                    LocalDate.MIN
                }
            }
>>>>>>> Stashed changes

            featuredNewsItems.clear()
            regularNewsItems.clear()

            if (FilterState.showFeaturedOnly.value) {
                regularNewsItems.addAll(allFeatured)
            } else {
                featuredNewsItems.addAll(allFeatured.take(2))
                regularNewsItems.addAll(allRegular)
            }

        } catch (e: Exception) {
            errorMessage = "Greška pri učitavanju vijesti: ${e.localizedMessage}"
            Log.e("NewsFeedScreen", "Error fetching/filtering", e)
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

    val onRefresh: () -> Unit = {
        coroutineScope.launch {
            FilterState.resetFilters()
            fetchAndApplyFilters()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("News Feed") },
                actions = {
                    IconButton(
                        onClick = onRefresh,
                        modifier = Modifier.testTag("refresh_button")
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = "Osvježi")
                    }
<<<<<<< Updated upstream
                    IconButton(
                        onClick = { navController.navigate("/filter") },
                        modifier = Modifier.testTag("filter_button")
                    ) {
=======
                    IconButton(onClick = { navController.navigate("filter") }, modifier = Modifier.testTag("filter_button")) {
>>>>>>> Stashed changes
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
                LinearProgressIndicator(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                )
            }
            errorMessage?.let { message ->
                Text(
                    text = message,
<<<<<<< Updated upstream
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
=======
                    color = if(message.startsWith("Greška")) MaterialTheme.colorScheme.error else Color.Gray,
                    modifier = Modifier.fillMaxWidth().padding(8.dp),
>>>>>>> Stashed changes
                    textAlign = TextAlign.Center
                )
            }

            FilterChips(
                selectedCategory = FilterState.selectedCategory.value,
                onCategorySelected = { category ->
                    FilterState.selectedCategory.value = category
                },
                onMoreFiltersClick = {
                    navController.navigate("filter")
                }
<<<<<<< Updated upstream
            ) {
                navController.navigate("/filter")
            }

            if (featuredNewsItems.isNotEmpty() && !FilterState.showFeaturedOnly.value) {
                Text(
                    text = "Istaknute vijesti",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
=======
            )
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
>>>>>>> Stashed changes
                )
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 250.dp)
                        .padding(horizontal = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(featuredNewsItems, key = { it.uuid }) { news ->
                        FeaturedNewsCard(vijest = news) {
                            navController.navigate("/details/${news.uuid}") {
                                popUpTo("/home") { inclusive = false }
                            }
                        }
                    }
                }
                Divider(modifier = Modifier.padding(vertical = 8.dp))
            }

            if (regularNewsItems.isEmpty() && !isLoading && errorMessage == null && !featuredNewsItems.isNotEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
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
                    vijesti = regularNewsItems,
                    odabranaKategorija = FilterState.selectedCategory.value,
                    onNewsClick = { newsId ->
                        navController.navigate("details/$newsId")
                    }
                )
            }
        }
    }
}
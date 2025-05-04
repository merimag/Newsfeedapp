package etf.ri.rma.newsfeedapp.screen
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
<<<<<<< Updated upstream
<<<<<<< Updated upstream
import etf.ri.rma.newsfeedapp.model.NewsItem
=======
=======
>>>>>>> Stashed changes
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import etf.ri.rma.newsfeedapp.data.NewsData
<<<<<<< Updated upstream
>>>>>>> Stashed changes
=======
>>>>>>> Stashed changes
import etf.ri.rma.newsfeedapp.ui.theme.Crna
import etf.ri.rma.newsfeedapp.ui.theme.Narandzasta
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException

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

<<<<<<< Updated upstream
<<<<<<< Updated upstream
    val categories= listOf("Sve","Politika","Sport","Nauka/tehnologija","Lifestyle",)
=======
    val categories = listOf("Sve", "Politika", "Sport", "Nauka/tehnologija", "Lifestyle")
>>>>>>> Stashed changes
=======
    val categories = listOf("Sve", "Politika", "Sport", "Nauka/tehnologija", "Lifestyle")
>>>>>>> Stashed changes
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
                        "Nauka/tehnologija" -> "filter_chip_sci"
                        "Sve" -> "filter_chip_all"
                        "Lifestyle" -> "filter_chip_lifestyle"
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
@Composable
<<<<<<< Updated upstream
<<<<<<< Updated upstream
fun NewsFeedScreen() {
    var izabranaKategorija by remember { mutableStateOf("Sve") }
    var sortiranje by remember {mutableStateOf<String?>(null)}

    val sve = NewsData.getAllNews()
    val filtrirano = if (izabranaKategorija == "Sve") sve
    else sve.filter { it.category == izabranaKategorija }

    fun sortirajDatum(datum: String): Triple<Int, Int, Int>? {
        return try {
            val dijelovi = datum.split(".")
            val dan = dijelovi[0].toInt()
            val mjesec = dijelovi[1].toInt()
            val godina = dijelovi[2].toInt()
            Triple(godina, mjesec, dan)
        } catch (e: Exception) {
            null
        }
    }
    val odabrano = when(sortiranje){
        "asc"-> filtrirano.sortedBy{it.publishedDate}
        "desc"->filtrirano.sortedByDescending{it.publishedDate }
        else -> filtrirano
    }
=======
=======
>>>>>>> Stashed changes
fun NewsFeedScreen(navController: NavController) {
    val sveVijesti = remember { NewsData.getAllNews() }
    val prikazaneVijesti = remember(
        FilterState.selectedCategory,
        FilterState.dateRange,
        FilterState.unwantedWords
    ) {
        val formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy")

        val filtered = sveVijesti.filter { vijest ->
            val byCategory = FilterState.selectedCategory == "Sve" || vijest.category == FilterState.selectedCategory

            val byDateRange = FilterState.dateRange?.let { range ->
                try {
                    val dates = range.split(";")
                    if (dates.size == 2) {
                        val start = LocalDate.parse(dates[0], formatter)
                        val end = LocalDate.parse(dates[1], formatter)
                        val vijestDate = try {
                            LocalDate.parse(vijest.publishedDate, formatter)
                        } catch (e: DateTimeParseException) {
                            null
                        }
                        vijestDate != null && !vijestDate.isBefore(start) && !vijestDate.isAfter(end)
                    } else false
                } catch (e: Exception) {
                    false
                }
            } ?: true

            val byUnwantedWords = FilterState.unwantedWords.none { word ->
                vijest.title.contains(word, ignoreCase = true) || vijest.snippet.contains(word, ignoreCase = true)
            }
            byCategory && byDateRange && byUnwantedWords
        }
        filtered
    }

<<<<<<< Updated upstream
>>>>>>> Stashed changes
=======
>>>>>>> Stashed changes

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
<<<<<<< Updated upstream
<<<<<<< Updated upstream
        FilterChips(izabranaKategorija) { izabranaKategorija = it }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = sortiranje == "asc",
                onClick = {
                    sortiranje = if (sortiranje == "asc") null else "asc"
                },
                label = { Text("Datum ⇩") },
                modifier = Modifier.testTag("sort_chip_date_asc")
            )
            FilterChip(
                selected = sortiranje == "desc",
                onClick = {
                    sortiranje = if (sortiranje == "desc") null else "desc"
                },
                label = { Text("Datum ⇩") },
                modifier = Modifier.testTag("sort_chip_date_desc")
            )
        }
        NewsList(odabrano, izabranaKategorija)
    }
}



=======
        FilterChips(FilterState.selectedCategory, { category ->
            FilterState.selectedCategory = category
        }) {
            navController.navigate("/filters")
        }

        NewsList(
            vijesti = prikazaneVijesti,
            odabranaKategorija = FilterState.selectedCategory,
            onNewsClick = { newsId ->
                navController.navigate("/details/$newsId") {
                    popUpTo("/home"){ inclusive =false}
                }
            }
        )
    }
}

>>>>>>> Stashed changes
=======
        FilterChips(FilterState.selectedCategory, { category ->
            FilterState.selectedCategory = category
        }) {
            navController.navigate("/filters")
        }

        NewsList(
            vijesti = prikazaneVijesti,
            odabranaKategorija = FilterState.selectedCategory,
            onNewsClick = { newsId ->
                navController.navigate("/details/$newsId") {
                    popUpTo("/home"){ inclusive =false}
                }
            }
        )
    }
}

>>>>>>> Stashed changes

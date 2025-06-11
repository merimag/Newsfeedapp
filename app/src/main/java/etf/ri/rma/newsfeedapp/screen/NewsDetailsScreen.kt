import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import etf.ri.rma.newsfeedapp.data.network.NewsDAO
import etf.ri.rma.newsfeedapp.data.network.ImagaDAO
import etf.ri.rma.newsfeedapp.data.network.exception.InvalidImageURLException
import etf.ri.rma.newsfeedapp.data.network.exception.InvalidUUIDException
import etf.ri.rma.newsfeedapp.model.NewsItem
import etf.ri.rma.newsfeedapp.screen.StandardNewsCard
import etf.ri.rma.newsfeedapp.ui.theme.BeharBijela
import etf.ri.rma.newsfeedapp.ui.theme.Narandzasta
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun NewsDetailsScreen(
    newsId: String,
    navController: NavController,
    newsDAO: NewsDAO,
    imagaDAO: ImagaDAO
) {
    val newsItem = remember(newsId) { newsDAO.getAllStories().find { it.uuid == newsId } }

    var imageTags by remember { mutableStateOf<List<String>>(emptyList()) }
    var tagsLoading by remember { mutableStateOf(false) }
    var tagsError by remember { mutableStateOf<String?>(null) }

    var similarNews by remember { mutableStateOf<List<NewsItem>>(emptyList()) }
    var similarNewsLoading by remember { mutableStateOf(false) }
    var similarNewsError by remember { mutableStateOf<String?>(null) }

    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(newsItem?.imageUrl) {
        newsItem?.imageUrl?.let { url ->
            tagsLoading = true
            tagsError = null
            coroutineScope.launch {
                try {
                    val tags = imagaDAO.getTags(url)
                    imageTags = tags
                    Log.d("NewsDetailsScreen", "Image tags fetched: $tags")
                } catch (e: InvalidImageURLException) {
                    tagsError = "Greška URL-a slike: ${e.localizedMessage}"
                    Log.e("NewsDetailsScreen", "Invalid image URL: ${e.message}", e)
                } catch (e: Exception) {
                    tagsError = "Greška pri dohvaćanju tagova: ${e.localizedMessage}"
                    Log.e("NewsDetailsScreen", "Error fetching image tags: ${e.message}", e)
                } finally {
                    tagsLoading = false
                }
            }
        }
    }

    LaunchedEffect(newsId) {
        similarNewsLoading = true
        similarNewsError = null
        coroutineScope.launch {
            try {
                val similar = newsDAO.getSimilarStories(newsId)
                similarNews = similar
                Log.d("NewsDetailsScreen", "Similar news fetched: ${similar.size}")
            } catch (e: InvalidUUIDException) {
                similarNewsError = "Greška UUID-a: ${e.localizedMessage}"
                Log.e("NewsDetailsScreen", "Invalid UUID for similar stories: ${e.message}", e)
            } catch (e: Exception) {
                similarNewsError = "Greška pri dohvaćanju sličnih vijesti: ${e.localizedMessage}"
                Log.e("NewsDetailsScreen", "Error fetching similar news: ${e.message}", e)
            } finally {
                similarNewsLoading = false
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(newsItem?.title ?: "Detalji vijesti") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Nazad")
                    }
                }
            )
        }
    ) { paddingValues ->
        newsItem?.let { news ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    if (!news.imageUrl.isNullOrBlank()) {
                        AsyncImage(
                            model = news.imageUrl,
                            contentDescription = "Slika vijesti: ${news.title}",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp),
                            contentScale = ContentScale.Crop
                        )
                    }
                }

                item {
                    Text(
                        text = news.title,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("details_title")
                    )
                }

                item {
                    Column {
                        Text(
                            text = "Kategorija: ${news.category}",
                            style = MaterialTheme.typography.labelMedium,
                            modifier = Modifier.testTag("details_category")
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Izvor: ${news.source}",
                            style = MaterialTheme.typography.labelMedium,
                            modifier = Modifier.testTag("details_source")
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Datum objave: ${news.publishedDate}",
                            style = MaterialTheme.typography.labelMedium,
                            modifier = Modifier.testTag("details_date")
                        )
                    }
                }

                item {
                    Text(
                        text = news.snippet,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.testTag("details_snippet")
                    )
                }

                item {
                    Column {
                        Text(
                            text = "Tagovi slike:",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        when {
                            tagsLoading -> CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
                            tagsError != null -> Text("Greška: $tagsError", color = MaterialTheme.colorScheme.error)
                            imageTags.isNotEmpty() -> {
                                FlowRow(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    imageTags.forEach { tag ->
                                        AssistChip(onClick = {}, label = { Text(tag) })
                                    }
                                }
                            }
                            else -> Text("Nema dostupnih tagova za ovu sliku.")
                        }
                    }
                }

                item {
                    Column {
                        Text(
                            text = "Slične vijesti:",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        when {
                            similarNewsLoading -> CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
                            similarNewsError != null -> Text("Greška: $similarNewsError", color = MaterialTheme.colorScheme.error)
                            similarNews.isNotEmpty() -> {
                                similarNews.forEach { similarItem ->
                                    StandardNewsCard(vijest = similarItem) {
                                        navController.navigate("/details/${similarItem.uuid}") {
                                            popUpTo("/home") { inclusive = false }
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(8.dp))
                                }
                            }
                            else -> Text("Nema sličnih vijesti.")
                        }
                    }
                }

                item {
                    Button(
                        onClick = { navController.popBackStack() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 16.dp)
                            .testTag("details_close_button"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Narandzasta,
                            contentColor = BeharBijela
                        )
                    ) {
                        Text("Zatvori detalje")
                    }
                }
            }
        } ?: run {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Vijest nije pronađena.", style = MaterialTheme.typography.headlineSmall)
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = { navController.popBackStack() }) {
                    Text("Nazad na News Feed")
                }
            }
        }
    }
}



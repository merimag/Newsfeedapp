package etf.ri.rma.newsfeedapp.screen

import android.Manifest
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import etf.ri.rma.newsfeedapp.data.NewsDatabase
import etf.ri.rma.newsfeedapp.data.network.ImagaDAO
import etf.ri.rma.newsfeedapp.data.network.NewsDAO
import etf.ri.rma.newsfeedapp.model.NewsItem
import etf.ri.rma.newsfeedapp.ui.theme.BeharBijela
import etf.ri.rma.newsfeedapp.ui.theme.Narandzasta
import etf.ri.rma.newsfeedapp.util.ConnectivityUtil
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun NewsDetailsScreen(
    newsId: String,
    navController: NavController,
) {
    val context = LocalContext.current
    val savedNewsDAO = remember { NewsDatabase.getInstance(context).savedNewsDAO() }
    val newsDAO = remember { NewsDAO(savedNewsDAO) }
    val imagaDAO = remember { ImagaDAO(savedNewsDAO) }

    var newsItem by remember { mutableStateOf<NewsItem?>(null) }
    var imageTags by remember { mutableStateOf<List<String>>(emptyList()) }
    var similarNews by remember { mutableStateOf<List<NewsItem>>(emptyList()) }

    var isLoading by remember { mutableStateOf(true) }
    var dataError by remember { mutableStateOf<String?>(null) }

    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(key1 = newsId) {
        isLoading = true
        dataError = null
        val isOnline = ConnectivityUtil.isOnline(context)

        coroutineScope.launch {
            try {
                val itemFromDb = savedNewsDAO.allNews().find { it.uuid == newsId }
                if (itemFromDb == null) {
                    dataError = "Vijest nije pronađena u lokalnoj bazi."
                    isLoading = false
                    return@launch
                }
                newsItem = itemFromDb


                val tagsFromDb = savedNewsDAO.getTags(savedNewsDAO.getNewsByUuid(newsId)!!.id)
                if (tagsFromDb.isNotEmpty()) {
                    imageTags = tagsFromDb
                } else if (isOnline && !itemFromDb.imageUrl.isNullOrBlank()) {
                    imageTags = imagaDAO.getTags(itemFromDb.imageUrl, savedNewsDAO.getNewsByUuid(newsId)!!.id)
                }

                if (isOnline) {
                    similarNews = newsDAO.getSimilarStories(newsId)
                } else {
                    if (imageTags.isNotEmpty()) {
                        similarNews = savedNewsDAO.getSimilarNews(imageTags.take(2))
                    }
                }
            } catch (e: Exception) {
                dataError = "Greška pri dohvaćanju podataka: ${e.message}"
                Log.e("NewsDetailsScreen", "Error", e)
            } finally {
                isLoading = false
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
        when {
            isLoading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            dataError != null -> {
                Box(modifier = Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.Center) {
                    Text(dataError!!, color = MaterialTheme.colorScheme.error, textAlign = TextAlign.Center)
                }
            }
            newsItem != null -> {
                val news = newsItem!!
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
                                style = MaterialTheme.typography.labelMedium
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Izvor: ${news.source}",
                                style = MaterialTheme.typography.labelMedium
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Datum objave: ${news.publishedDate}",
                                style = MaterialTheme.typography.labelMedium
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
                            if (imageTags.isNotEmpty()) {
                                FlowRow(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    imageTags.forEach { tag ->
                                        AssistChip(onClick = {}, label = { Text(tag) })
                                    }
                                }
                            } else {
                                Text("Nema dostupnih tagova za ovu sliku.")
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
                            if (similarNews.isNotEmpty()) {
                                similarNews.forEach { similarItem ->
                                    StandardNewsCard(vijest = similarItem) {
                                        navController.navigate("/details/${similarItem.uuid}")
                                    }
                                    Spacer(modifier = Modifier.height(8.dp))
                                }
                            } else {
                                Text("Nema sličnih vijesti.")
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
            }
            else -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Vijest sa ID-em '$newsId' nije pronađena.")
                }
            }
        }
    }
}
<<<<<<< Updated upstream
=======

>>>>>>> Stashed changes

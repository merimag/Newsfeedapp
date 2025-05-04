package etf.ri.rma.newsfeedapp.screen

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import etf.ri.rma.newsfeedapp.data.NewsData
import etf.ri.rma.newsfeedapp.model.NewsItem
import etf.ri.rma.newsfeedapp.ui.theme.BeharBijela
import etf.ri.rma.newsfeedapp.ui.theme.Narandzasta
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.time.temporal.ChronoUnit
import kotlin.math.abs

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun NewsDetailsScreen(
    newsId: String,
    navController: NavController
) {
    val newsItem = remember(newsId) {
        NewsData.getAllNews().find { it.id == newsId }
    }

    if (newsItem == null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Vijest nije pronađena.", style = MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    navController.navigate("/home")
                }
            ) {
                Text("Nazad na vijesti")
            }
        }
        return
    }


    val povezaneNews by produceState<List<NewsItem>>(
        initialValue = emptyList(),
        newsItem.id
    ) {
        val formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy")

        val trenutneDate = try {
            LocalDate.parse(newsItem.publishedDate, formatter)
        } catch (e: DateTimeParseException) {
            null
        }

        if (trenutneDate == null) {
            value = emptyList()
        } else {
            val kategorijaNews = NewsData.getAllNews()
                .filter { it.category == newsItem.category }

            val sortiraneSaTrenutnom = kategorijaNews
                .sortedWith(
                    compareBy<NewsItem> {
                        try {
                            val povezaneDate = LocalDate.parse(it.publishedDate, formatter)

                            abs(ChronoUnit.DAYS.between(trenutneDate, povezaneDate))
                        } catch (e: DateTimeParseException) {

                            Long.MAX_VALUE
                        }
                    }.thenBy { it.title }
                )


            val rezultat = sortiraneSaTrenutnom
                .dropWhile { it.id == newsItem.id }
                .take(2)

            value = rezultat
        }
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {

        Text(
            text = newsItem.title,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("details_title")
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Kategorija: ${newsItem.category}",
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.testTag("details_category")
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Izvor: ${newsItem.source}",
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.testTag("details_source")
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Datum objave: ${newsItem.publishedDate}",
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.testTag("details_date")
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = newsItem.snippet,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.testTag("details_snippet")
        )


        if (povezaneNews.isNotEmpty()) {
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "Povezane vijesti iz iste kategorije:",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(8.dp))
            povezaneNews.forEachIndexed { index, relatedItem ->
                Text(
                    text = relatedItem.title,
                    style = MaterialTheme.typography.bodyMedium,
                    textDecoration = TextDecoration.Underline,
                    color = Color.DarkGray,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            navController.navigate("/details/${relatedItem.id}") {
                                popUpTo("/home") { inclusive = false }
                            }
                        }
                        .padding(vertical = 4.dp)
                        .testTag("related_news_title_${index + 1}")
                )
            }
        }
        Spacer(modifier = Modifier.weight(1f))
        Button(
            onClick = {
                navController.navigate("/home")
            },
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

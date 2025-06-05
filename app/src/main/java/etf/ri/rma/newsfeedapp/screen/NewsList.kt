package etf.ri.rma.newsfeedapp.screen


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import etf.ri.rma.newsfeedapp.model.NewsItem
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextAlign


import androidx.compose.foundation.layout.*


@Composable
fun NewsList(
    vijesti: List<NewsItem>,
    odabranaKategorija: String,
    onNewsClick: (newsId: String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.testTag("news_list"),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(vertical = 8.dp) // Dodajte malo paddinga
    ) {
        if (vijesti.isEmpty()) {
            item {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .height(200.dp), // Dajte joj neku visinu
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Nema pronađenih vijesti u trenutnoj selekciji.",
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.testTag("empty_news_message")
                    )
                }
            }
        } else {
            items(
                items = vijesti,
                key = { it.uuid }
            ) { item ->
                if (item.isFeatured) {
                    FeaturedNewsCard(
                        vijest = item,
                        onClick = { onNewsClick(item.uuid) }
                    )
                } else {
                    StandardNewsCard(
                        vijest = item,
                        onClick = { onNewsClick(item.uuid) } 
                    )
                }
            }
        }
    }
}
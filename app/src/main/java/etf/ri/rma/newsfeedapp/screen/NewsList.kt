package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.clickable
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

@Composable
fun NewsList(
    vijesti: List<NewsItem>,
    odabranaKategorija: String,
    onNewsClick: (newsId: String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.testTag("news_list"),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (vijesti.isEmpty()) {
            item {
                val message = if (odabranaKategorija == "Sve") {
                    "Nema pronađenih vijesti"
                } else {
                    "Nema pronađenih vijesti u kategoriji $odabranaKategorija"
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = message,
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.testTag("empty_news_message")
                    )
                }
            }
        } else {
            items(
                items = vijesti,
                key = { it.id }
            ) { item ->
                if (item.isFeatured) {
                    FeaturedNewsCard(
                        vijest = item,
                        modifier = Modifier.clickable { onNewsClick(item.id) }
                    )
                } else {
                    StandardNewsCard(
                        vijest = item,
                        modifier = Modifier.clickable { onNewsClick(item.id) }
                    )
                }
            }
        }
    }
}

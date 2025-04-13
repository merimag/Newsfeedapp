package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import etf.ri.rma.newsfeedapp.model.NewsItem
import androidx.compose.foundation.lazy.items

@Composable
fun NewsList(listaVijesti:List<NewsItem>, odabranaKategorija:String){
    LazyColumn(
        modifier=Modifier.testTag("news_list"),

        verticalArrangement=Arrangement.spacedBy(8.dp)

    ){
        if( listaVijesti.isEmpty()){
            item{
                val message = if(odabranaKategorija=="Sve"){
                    "Nema pronađenih vijesti"
                }
               else "Nema pronađenih vijesti u kategoriji $odabranaKategorija ";
                MessageCard(message)
            }
        }
        else{
            items(listaVijesti,key={it.id}){ item->
                if(item.isFeatured){
                    FeaturedNewsCard(item)
                }
                else{
                    StandardNewsCard(item)
                }
            }
        }

    }
}
package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import etf.ri.rma.newsfeedapp.model.NewsItem
import etf.ri.rma.newsfeedapp.R
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource

@Composable
fun FeaturedNewsCard(vijest:NewsItem, modifier:Modifier=Modifier){
    Column(
        modifier=Modifier
        .fillMaxWidth()
        .padding(8.dp)


    ){
        // U ovom boxu na kraju staviti sliku
        Box(
            modifier= Modifier
                .fillMaxWidth()
                .height(180.dp)
                .background(Color.LightGray),
                contentAlignment=Alignment.Center

        ){
            Image(
                painter = painterResource(id = R.drawable.slikafeatured),
                contentDescription = "Slika koja stoji trenutno (image)",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize())
        }
        Spacer(modifier=Modifier.height(4.dp))
        Text(
            vijest.title,
            fontWeight=FontWeight.Bold,
            style=MaterialTheme.typography.titleLarge,
            maxLines=2,
            overflow=TextOverflow.Ellipsis
        )
        Spacer(modifier=Modifier.height(4.dp))
        Text(
            vijest.snippet,
            style=MaterialTheme.typography.bodyMedium,
            maxLines=3,
            overflow=TextOverflow.Ellipsis
        )
        Spacer(modifier=Modifier.height(4.dp))
        Text(
            vijest.source+" • "+vijest.publishedDate,
            style=MaterialTheme.typography.bodySmall,
            maxLines=1,
            color=Color.Gray
        )

    }
}
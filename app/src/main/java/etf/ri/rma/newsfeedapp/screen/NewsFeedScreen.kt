package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp
import etf.ri.rma.newsfeedapp.data.NewsData
import etf.ri.rma.newsfeedapp.screen.FilterChips
import etf.ri.rma.newsfeedapp.screen.NewsList
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import etf.ri.rma.newsfeedapp.ui.theme.Crna
import etf.ri.rma.newsfeedapp.ui.theme.Crvena
import etf.ri.rma.newsfeedapp.ui.theme.DZelena
import etf.ri.rma.newsfeedapp.ui.theme.Narandzasta

@Composable
fun FilterChips(kategorija:String, izabranaKategorija:(String)->Unit){
    val odabranoDugme= if(isSystemInDarkTheme()) Narandzasta else Crna
    val odabranaLabela=  Color.White
    val dugme = if (isSystemInDarkTheme()) Crna else Narandzasta
    val neodabranaLabela = Color.White

    val categories= listOf("Sve","Politika","Sport","Nauka/tehnologija","Lifestyle")
    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 100.dp),
        modifier = Modifier.padding(8.dp),
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp),
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp),
    ) {
        items(categories){
            category-> val selected= kategorija==category
            FilterChip(
                selected=selected,
                onClick={if(!selected) izabranaKategorija(category)},
                label={Text(category)},
                modifier=Modifier.testTag(
                    when(category){
                        "Politika" -> "filter_chip_pol"
                        "Sport" -> "filter_chip_spo"
                        "Nauka/tehnologija" -> "filter_chip_sci"
                        "Sve"->"filter_chip_all"
                        "Lifestyle"->"filter_chip_lifestyle"
                        else ->"filter_chip_none"
                    }
                ),
                shape = RoundedCornerShape(0.dp),
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = odabranoDugme,
                    selectedLabelColor = odabranaLabela,
                    containerColor = dugme,
                    labelColor = neodabranaLabela,
            )
            )
        }
    }
}
@Composable
fun NewsFeedScreen(){
    var izabranaKategorija by remember{ mutableStateOf("Sve")}
    val sve= NewsData.getAllNews()
    val odabrano= if(izabranaKategorija=="Sve") sve
    else sve.filter{ it.category==izabranaKategorija}
   Column (modifier=Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement=Arrangement.spacedBy(20.dp)){
        FilterChips(izabranaKategorija){ izabranaKategorija=it}
        NewsList(odabrano,izabranaKategorija)
    }
}

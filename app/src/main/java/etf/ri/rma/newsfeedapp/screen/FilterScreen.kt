package etf.ri.rma.newsfeedapp.screen
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import androidx.compose.ui.graphics.Color
import etf.ri.rma.newsfeedapp.ui.theme.BeharBijela
import etf.ri.rma.newsfeedapp.ui.theme.Crna
import etf.ri.rma.newsfeedapp.ui.theme.Narandzasta
import java.time.LocalDate



@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterScreen(
    onBack: () -> Unit,
) {
    val odabranoDugme = if (isSystemInDarkTheme()) Narandzasta else Crna
    val odabranaLabela = Color.White
    val dugme = if (isSystemInDarkTheme()) Crna else Narandzasta
    val neodabranaLabela = Color.White

    var prikaziDateRangePicker by remember { mutableStateOf(false) }

    var dateRangeText by remember(FilterState.dateRange.value) {
        mutableStateOf(
            FilterState.dateRange.value?.let { range ->
                try {
                    val formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy")
                    val datumi = range.split(";")
                    if (datumi.size == 2) {
                        val pocetak = LocalDate.parse(datumi[0], formatter)
                        val kraj = LocalDate.parse(datumi[1], formatter)
                        "${formatter.format(pocetak)};${formatter.format(kraj)}"
                    } else {
                        "Izaberite raspon datuma"
                    }
                } catch (e: Exception) {
                    println("Greška prilikom formatiranja pohranjenog datuma za prikaz u FilterScreen: ${e.message}")
                    "Izaberite raspon datuma"
                }
            } ?: "Izaberite raspon datuma"
        )
    }

    var nezeljeneRijeciInput by remember { mutableStateOf("") }


    val dateRangePickerState = rememberDateRangePickerState(
        initialDisplayMode = DisplayMode.Picker
    )

    if (prikaziDateRangePicker) {
        DateRangePickerDialog(
            state = dateRangePickerState,
            onDismiss = { prikaziDateRangePicker = false },
            onConfirm = {
                val pocetniDatum = dateRangePickerState.selectedStartDateMillis
                val krajnjiDatum = dateRangePickerState.selectedEndDateMillis

                if (pocetniDatum != null && krajnjiDatum != null) {
                    val formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy")
                    val pocetak = Instant.ofEpochMilli(pocetniDatum).atZone(ZoneId.systemDefault()).toLocalDate()
                    val kraj = Instant.ofEpochMilli(krajnjiDatum).atZone(ZoneId.systemDefault()).toLocalDate()

                    val newDateRange = "${formatter.format(pocetak)};${formatter.format(kraj)}"
                    FilterState.dateRange.value = newDateRange
                    dateRangeText = newDateRange
                }
                prikaziDateRangePicker = false
            }
        )
    }

    Column(
        modifier = Modifier
            .padding(top = 35.dp, start = 8.dp, end = 8.dp)
            .navigationBarsPadding()
            .fillMaxSize()
    ) {
        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            item {
                FilterChips(
                    selectedCategory = FilterState.selectedCategory.value,
                    onCategorySelected = { category -> FilterState.selectedCategory.value = category }
                )
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = FilterState.showFeaturedOnly.value,
                        onCheckedChange = { FilterState.showFeaturedOnly.value = it },
                        modifier = Modifier.testTag("filter_show_featured_only_checkbox")
                    )
                    Text("Prikaži samo istaknute vijesti")
                }
                Spacer(modifier = Modifier.height(16.dp))
                TextField(
                    value = FilterState.searchQuery.value,
                    onValueChange = { FilterState.searchQuery.value = it },
                    label = { Text("Pretraži naslov/sadržaj") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("filter_search_field"),
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(16.dp))


                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 20.dp, start = 8.dp, end = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = dateRangeText,
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 8.dp)
                            .testTag("filter_daterange_display")
                    )

                    Button(
                        onClick = { prikaziDateRangePicker = true },
                        modifier = Modifier.testTag("filter_daterange_button"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Narandzasta,
                            contentColor = BeharBijela
                        )

                    ) {
                        Text("Izaberi")
                    }
                }
            }

            item {
                Column(
                    modifier = Modifier.padding(top = 20.dp)
                ) {
                    Text(
                        text = "Nepoželjne riječi:",
                        style = MaterialTheme.typography.labelLarge,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        OutlinedTextField(
                            value = nezeljeneRijeciInput,
                            onValueChange = { nezeljeneRijeciInput = it },
                            label = { Text("Unesite riječ") },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("filter_unwanted_input"),
                            singleLine = true
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Button(
                            onClick = {
                                val word = nezeljeneRijeciInput.trim()
                                if (word.isNotEmpty()) {
                                    val exists = FilterState.unwantedWords.any { it.equals(word, ignoreCase = true) }
                                    if (!exists) {
                                        FilterState.unwantedWords.add(word)
                                    }
                                    nezeljeneRijeciInput = ""
                                }
                            },
                            modifier = Modifier.testTag("filter_unwanted_add_button"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Narandzasta,
                                contentColor = BeharBijela
                            )
                        ) {
                            Text("Dodaj")
                        }
                    }

                    if (FilterState.unwantedWords.isNotEmpty()) {
                        Column(
                            modifier = Modifier
                                .padding(top = 8.dp)
                                .testTag("filter_unwanted_list")
                        ) {
                            FilterState.unwantedWords.forEach { word ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp)
                                ) {
                                    Text(word)
                                    Spacer(modifier = Modifier.weight(1f))
                                    IconButton(
                                        onClick = {
                                            FilterState.unwantedWords.remove(word)
                                        }
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Close,
                                            contentDescription = "Ukloni riječ"
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        Button(
            onClick = onBack,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .testTag("filter_apply_button"),
            colors = ButtonDefaults.buttonColors(
                containerColor = Narandzasta,
                contentColor = BeharBijela
            )
        ) {
            Text("Primijeni filtere")
        }

        Button(
            onClick = { FilterState.resetFilters() },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp, start = 16.dp, end = 16.dp)
                .testTag("filter_reset_button"),
            colors = ButtonDefaults.buttonColors(
                containerColor = Narandzasta,
                contentColor = BeharBijela
            )
        ) {
            Text("Resetuj filtere")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DateRangePickerDialog(
    state: DateRangePickerState,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            Button(onClick = onConfirm,
                colors=ButtonDefaults.buttonColors(
                    containerColor = Narandzasta,
                    contentColor = BeharBijela
                ) ) {
                Text("Potvrdi")
            }
        },
        dismissButton = {
            Button(onClick = onDismiss,
                colors=ButtonDefaults.buttonColors(
                    containerColor = Narandzasta,
                    contentColor = BeharBijela
                )) {
                Text("Odustani")
            }
        },
        text = {
            DateRangePicker(state = state)
        }
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FilterChips(
    selectedCategory: String,
    onCategorySelected: (String) -> Unit
) {

    val odabranoDugme = if (isSystemInDarkTheme()) Narandzasta else Crna
    val odabranaLabela = Color.White
    val dugme = if (isSystemInDarkTheme()) Crna else Narandzasta
    val neodabranaLabela = Color.White


    val categories = listOf("Sve", "Politika", "Sport", "Ekonomija", "Tehnologija", "Nauka", "Zdravlje", "Zabava")
    val tagMap = mapOf(
        "Sve" to "filter_chip_all",
        "Politika" to "filter_chip_pol",
        "Sport" to "filter_chip_spo",
        "Ekonomija" to "filter_chip_ekonomija",
        "Tehnologija" to "filter_chip_tehnologija",
        "Nauka" to "filter_chip_nauka",
        "Zdravlje" to "filter_chip_zdravlje",
        "Zabava" to "filter_chip_zabava"
    )



    FlowRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {

        categories.forEach { category ->
            Spacer(modifier = Modifier.width(8.dp))
            FilterChip(
                selected = selectedCategory == category,
                onClick = {
                    if (selectedCategory != category) {
                        onCategorySelected(category)
                    }
                },
                label = { Text(category) },
                modifier = Modifier.testTag(tagMap[category] ?: ""),
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = odabranoDugme,
                    selectedLabelColor = odabranaLabela,
                    containerColor = dugme,
                    labelColor = neodabranaLabela),
                shape = RoundedCornerShape(20.dp)

            )
        }
    }
}
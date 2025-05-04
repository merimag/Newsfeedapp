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


    var izabranaKategorija by remember { mutableStateOf(FilterState.selectedCategory) }
    var prikaziDateRangePicker by remember { mutableStateOf(false) }

    var dateRangeText by remember {
        mutableStateOf(
            FilterState.dateRange?.let { range ->
                try{
                    val formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy")
                    val datumi = range.split(";")
                    if (datumi.size == 2) {
                        val pocetak = LocalDate.parse(datumi[0], DateTimeFormatter.ofPattern("dd-MM-yyyy"))
                        val kraj = LocalDate.parse(datumi[1], DateTimeFormatter.ofPattern("dd-MM-yyyy"))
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


    var nezeljeneRijeci by remember { mutableStateOf(FilterState.unwantedWords.toMutableStateList()) }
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
                val krajnjiDatum= dateRangePickerState.selectedEndDateMillis

                if (pocetniDatum != null && krajnjiDatum != null) {
                    val formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy")
                    val pocetak = Instant.ofEpochMilli(pocetniDatum).atZone(ZoneId.systemDefault()).toLocalDate()
                    val kraj = Instant.ofEpochMilli(krajnjiDatum).atZone(ZoneId.systemDefault()).toLocalDate()

                    dateRangeText = "${formatter.format(pocetak)};${formatter.format(kraj)}"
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
                    selectedCategory = izabranaKategorija,
                    onCategorySelected = { category -> izabranaKategorija = category }
                )
            }

            item {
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
                        colors=ButtonDefaults.buttonColors(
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
                                    val exists = nezeljeneRijeci.any { it.equals(word, ignoreCase = true) }
                                    if (!exists) {
                                        nezeljeneRijeci.add(word)
                                    }
                                    nezeljeneRijeciInput = ""
                                }
                            },
                            modifier = Modifier.testTag("filter_unwanted_add_button"),
                                    colors=ButtonDefaults.buttonColors(
                                    containerColor = Narandzasta,
                                      contentColor = BeharBijela
                        )
                        ) {
                            Text("Dodaj")
                        }
                    }

                    if (nezeljeneRijeci.isNotEmpty()) {
                        Column(
                            modifier = Modifier
                                .padding(top = 8.dp)
                                .testTag("filter_unwanted_list")
                        ) {
                            nezeljeneRijeci.forEach { word ->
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
                                            nezeljeneRijeci.remove(word)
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
            onClick = {
                val rangeToApply = if (dateRangeText != "Izaberite raspon datuma") dateRangeText else null
                FilterState.applyFilters(izabranaKategorija, rangeToApply, nezeljeneRijeci.toList(), true)
                onBack()
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .testTag("filter_apply_button"),
            colors=ButtonDefaults.buttonColors(
                containerColor = Narandzasta,
                contentColor = BeharBijela
            )
        ) {
            Text("Primijeni filtere")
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


    val categories = listOf("Sve", "Politika", "Sport", "Nauka/tehnologija", "Lifestyle")
    val tagMap = mapOf(
        "Sve" to "filter_chip_all",
        "Politika" to "filter_chip_pol",
        "Sport" to "filter_chip_spo",
        "Nauka/tehnologija" to "filter_chip_sci",
        "Lifestyle" to "filter_chip_lifestyle"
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
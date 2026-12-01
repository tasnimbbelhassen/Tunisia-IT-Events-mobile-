
package com.itevents.mobile.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.itevents.mobile.data.model.EventResponse
import com.itevents.mobile.ui.EventViewModel
import com.itevents.mobile.ui.theme.Ink
import com.itevents.mobile.ui.theme.Line
import com.itevents.mobile.ui.theme.Muted
import com.itevents.mobile.ui.theme.Paper
import com.itevents.mobile.ui.theme.PastelBlue
import com.itevents.mobile.ui.theme.PastelGreen
import com.itevents.mobile.ui.theme.PastelLilac
import com.itevents.mobile.ui.theme.PastelPink
import com.itevents.mobile.ui.theme.PastelYellow
import com.itevents.mobile.ui.theme.White

private val eventTypes = listOf(
    "ALL",
    "WORKSHOP",
    "CONFERENCE",
    "HACKATHON",
    "TRAINING"
)

@Composable
fun EventsScreen(
    onEventClick: (Long) -> Unit,
    onMyRegistrationsClick: () -> Unit,
    onLogout: () -> Unit,
    eventViewModel: EventViewModel = viewModel()
) {
    val uiState by eventViewModel.uiState.collectAsState()

    var searchText by remember { mutableStateOf("") }
    var cityText by remember { mutableStateOf("") }
    var selectedType by remember { mutableStateOf("ALL") }

    LaunchedEffect(Unit) {
        eventViewModel.loadEvents()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Paper)
            .statusBarsPadding()
            .padding(horizontal = 20.dp)
            .padding(top = 18.dp, bottom = 18.dp)
    ) {

        // Header: application name and logout
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "TUNISIA IT EVENTS",
                color = Muted,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )

            TextButton(onClick = onLogout) {
                Text(
                    text = "Logout",
                    color = Ink,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Discover.",
            style = MaterialTheme.typography.displayLarge,
            color = Ink
        )

        Text(
            text = "Find your next tech experience.",
            color = Muted,
            fontSize = 15.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        // My registrations shortcut
        TextButton(
            onClick = onMyRegistrationsClick
        ) {
            Text(
                text = "My Registrations  →",
                color = Ink,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Search by event title
        OutlinedTextField(
            value = searchText,
            onValueChange = { searchText = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Search events by title") },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Ink,
                unfocusedBorderColor = Line,
                focusedContainerColor = White,
                unfocusedContainerColor = White
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                if (searchText.isBlank()) {
                    eventViewModel.loadEvents()
                } else {
                    eventViewModel.searchEvents(searchText.trim())
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Ink,
                contentColor = White
            )
        ) {
            Text("Search")
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Filter by city
        OutlinedTextField(
            value = cityText,
            onValueChange = { cityText = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Filter by city") },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Ink,
                unfocusedBorderColor = Line,
                focusedContainerColor = White,
                unfocusedContainerColor = White
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    if (cityText.isNotBlank()) {
                        eventViewModel.filterByCity(cityText.trim())
                    } else {
                        eventViewModel.loadEvents()
                    }
                },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Ink,
                    contentColor = White
                )
            ) {
                Text("Apply city")
            }

            TextButton(
                onClick = {
                    cityText = ""
                    searchText = ""
                    selectedType = "ALL"
                    eventViewModel.loadEvents()
                }
            ) {
                Text("Reset", color = Ink)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "EXPLORE BY TYPE",
            color = Muted,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.5.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            eventTypes.forEach { type ->
                FilterChip(
                    selected = selectedType == type,
                    onClick = {
                        selectedType = type
                        if (type == "ALL") {
                            eventViewModel.loadEvents()
                        } else {
                            eventViewModel.filterByType(type)
                        }
                    },
                    label = {
                        Text(
                            when (type) {
                                "ALL" -> "All"
                                "WORKSHOP" -> "Workshop"
                                "CONFERENCE" -> "Conference"
                                "HACKATHON" -> "Hackathon"
                                else -> "Training"
                            },
                            fontSize = 10.sp
                        )
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Upcoming events",
                style = MaterialTheme.typography.titleLarge,
                color = Ink
            )

            Text(
                text = "${uiState.events.size} events",
                color = Muted,
                fontSize = 12.sp
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        when {
            uiState.isLoading -> {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(30.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator(color = Ink)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text("Loading events...", color = Muted)
                }
            }

            uiState.error != null -> {
                Text(
                    text = uiState.error ?: "Something went wrong",
                    color = MaterialTheme.colorScheme.error
                )

                TextButton(
                    onClick = { eventViewModel.loadEvents() }
                ) {
                    Text("Try again", color = Ink)
                }
            }

            uiState.events.isEmpty() -> {
                Text(
                    text = "No events found. Try another search or filter.",
                    color = Muted,
                    modifier = Modifier.padding(vertical = 24.dp)
                )
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(
                        items = uiState.events,
                        key = { it.id }
                    ) { event ->
                        EventCard(
                            event = event,
                            onClick = { onEventClick(event.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun EventCard(
    event: EventResponse,
    onClick: () -> Unit
) {
    val cardColor = when (event.id % 5L) {
        0L -> PastelBlue
        1L -> PastelYellow
        2L -> PastelGreen
        3L -> PastelPink
        else -> PastelLilac
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Text(
                text = event.type.replace("_", " "),
                color = Ink,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = event.title,
                color = Ink,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 26.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "${event.city} · ${event.location}",
                color = Ink,
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = event.eventDate.replace("T", " "),
                color = Ink,
                fontSize = 12.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (event.price == 0.0) "FREE"
                    else "${event.price} TND",
                    color = Ink,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "VIEW DETAILS →",
                    color = Ink,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}


package com.itevents.mobile.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.viewmodel.compose.viewModel
import com.itevents.mobile.data.model.EventRequest
import com.itevents.mobile.data.model.EventResponse
import com.itevents.mobile.ui.EventViewModel
import com.itevents.mobile.ui.theme.Ink
import com.itevents.mobile.ui.theme.Muted
import com.itevents.mobile.ui.theme.Paper
import com.itevents.mobile.ui.theme.PastelPink
import com.itevents.mobile.ui.theme.White

@Composable
fun AdminScreen(
    onLogout: () -> Unit,
    onAddEvent: () -> Unit,
    eventViewModel: EventViewModel = viewModel()
) {
    val uiState by eventViewModel.uiState.collectAsState()

    var eventForActions by remember {
        mutableStateOf<EventResponse?>(null)
    }

    var eventToDelete by remember {
        mutableStateOf<EventResponse?>(null)
    }

    var eventToEdit by remember {
        mutableStateOf<EventResponse?>(null)
    }

    val lifecycleOwner = LocalLifecycleOwner.current

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                eventViewModel.loadEvents()
            }
        }

        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    // Close edit dialog after a successful update.
    LaunchedEffect(uiState.message) {
        if (uiState.message == "Event updated successfully") {
            eventToEdit = null
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Paper)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 22.dp, vertical = 20.dp)
    ) {

        // DASHBOARD TITLE + LOGOUT ON THE SAME LINE
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "Admin Dashboard.",
                    color = Ink,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Manage your technology events.",
                    color = Muted,
                    fontSize = 14.sp
                )
            }

            TextButton(
                onClick = onLogout
            ) {
                Text(
                    text = "Logout",
                    color = Ink,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // ADD EVENT BUTTON
        Button(
            onClick = onAddEvent,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Ink,
                contentColor = White
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = "＋ Add new event",
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        // EVENTS HEADER
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "ALL EVENTS",
                color = Muted,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp
            )

            Text(
                text = "${uiState.events.size} events",
                color = Ink,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "Press and hold an event to edit or delete it.",
            color = Muted,
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        // EVENTS LIST
        when {
            uiState.isLoading -> {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(30.dp)
                ) {
                    CircularProgressIndicator(color = Ink)
                }
            }

            uiState.error != null -> {
                Text(
                    text = uiState.error ?: "Unable to load events",
                    color = Ink
                )

                TextButton(
                    onClick = { eventViewModel.loadEvents() }
                ) {
                    Text("Try again", color = Ink)
                }
            }

            uiState.events.isEmpty() -> {
                Text(
                    text = "No events have been created yet.",
                    color = Muted,
                    fontSize = 14.sp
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

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .combinedClickable(
                                    onClick = {
                                        // Normal tap does nothing.
                                    },
                                    onLongClick = {
                                        eventForActions = event
                                    }
                                ),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = PastelPink
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Text(
                                    text = event.type.replace("_", " "),
                                    color = Muted,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = event.title,
                                    color = Ink,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    text = "${event.city} · ${event.location}",
                                    color = Ink,
                                    fontSize = 13.sp
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = "Hold to manage this event",
                                    color = Muted,
                                    fontSize = 11.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    // EDIT OR DELETE ACTION DIALOG
    eventForActions?.let { event ->
        AlertDialog(
            onDismissRequest = {
                eventForActions = null
            },
            title = {
                Text("Manage event")
            },
            text = {
                Text("What would you like to do with \"${event.title}\"?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        eventViewModel.clearMessages()
                        eventToEdit = event
                        eventForActions = null
                    }
                ) {
                    Text("Edit", color = Ink)
                }
            },
            dismissButton = {
                Row {
                    TextButton(
                        onClick = {
                            eventToDelete = event
                            eventForActions = null
                        }
                    ) {
                        Text("Delete", color = Ink)
                    }

                    TextButton(
                        onClick = {
                            eventForActions = null
                        }
                    ) {
                        Text("Cancel", color = Muted)
                    }
                }
            }
        )
    }

    // DELETE CONFIRMATION
    eventToDelete?.let { event ->
        AlertDialog(
            onDismissRequest = {
                eventToDelete = null
            },
            title = {
                Text("Delete event?")
            },
            text = {
                Text("Are you sure you want to delete \"${event.title}\"?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        eventViewModel.deleteEvent(event.id)
                        eventToDelete = null
                    }
                ) {
                    Text("Delete", color = Ink)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        eventToDelete = null
                    }
                ) {
                    Text("Cancel", color = Muted)
                }
            }
        )
    }

    // EDIT EVENT DIALOG
    eventToEdit?.let { event ->

        var editTitle by remember(event.id) {
            mutableStateOf(event.title)
        }

        var editDescription by remember(event.id) {
            mutableStateOf(event.description)
        }

        var editCity by remember(event.id) {
            mutableStateOf(event.city)
        }

        var editLocation by remember(event.id) {
            mutableStateOf(event.location)
        }

        var editDate by remember(event.id) {
            mutableStateOf(event.eventDate)
        }

        var editType by remember(event.id) {
            mutableStateOf(event.type)
        }

        var editPrice by remember(event.id) {
            mutableStateOf(event.price.toString())
        }

        var editImageUrl by remember(event.id) {
            mutableStateOf(event.imageUrl ?: "")
        }

        var editError by remember(event.id) {
            mutableStateOf<String?>(null)
        }

        AlertDialog(
            onDismissRequest = {
                if (!uiState.isLoading) {
                    eventToEdit = null
                }
            },
            title = {
                Text("Edit event")
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = editTitle,
                        onValueChange = { editTitle = it },
                        label = { Text("Event title") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = editDescription,
                        onValueChange = { editDescription = it },
                        label = { Text("Description") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3
                    )

                    OutlinedTextField(
                        value = editCity,
                        onValueChange = { editCity = it },
                        label = { Text("City") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = editLocation,
                        onValueChange = { editLocation = it },
                        label = { Text("Location") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = editDate,
                        onValueChange = { editDate = it },
                        label = { Text("Date (yyyy-MM-ddTHH:mm:ss)") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = editType,
                        onValueChange = { editType = it },
                        label = { Text("Type (WORKSHOP, CONFERENCE...)") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = editPrice,
                        onValueChange = { editPrice = it },
                        label = { Text("Price (TND)") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = editImageUrl,
                        onValueChange = { editImageUrl = it },
                        label = { Text("Image URL (optional)") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    if (editError != null) {
                        Text(
                            text = editError ?: "",
                            color = androidx.compose.material3.MaterialTheme.colorScheme.error
                        )
                    }

                    if (uiState.error != null) {
                        Text(
                            text = uiState.error ?: "",
                            color = androidx.compose.material3.MaterialTheme.colorScheme.error
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(
                    enabled = !uiState.isLoading,
                    onClick = {
                        val parsedPrice = editPrice.toDoubleOrNull()

                        editError = when {
                            editTitle.isBlank() ->
                                "Please enter an event title."

                            editDescription.isBlank() ->
                                "Please enter a description."

                            editCity.isBlank() ->
                                "Please enter a city."

                            editLocation.isBlank() ->
                                "Please enter a location."

                            editDate.isBlank() ->
                                "Please enter the event date."

                            editType.isBlank() ->
                                "Please enter an event type."

                            parsedPrice == null || parsedPrice < 0 ->
                                "Please enter a valid price."

                            else -> null
                        }

                        if (editError == null) {
                            eventViewModel.updateEvent(
                                event.id,
                                EventRequest(
                                    title = editTitle.trim(),
                                    description = editDescription.trim(),
                                    city = editCity.trim(),
                                    location = editLocation.trim(),
                                    eventDate = editDate.trim(),
                                    type = editType.trim().uppercase(),
                                    price = parsedPrice!!,
                                    imageUrl = editImageUrl.trim().ifBlank { null }
                                )
                            )
                        }
                    }
                ) {
                    if (uiState.isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.height(18.dp),
                            color = Ink,
                            strokeWidth = 2.dp
                        )
                    } else {
                        Text("Save changes", color = Ink)
                    }
                }
            },
            dismissButton = {
                TextButton(
                    enabled = !uiState.isLoading,
                    onClick = {
                        eventToEdit = null
                        eventViewModel.clearMessages()
                    }
                ) {
                    Text("Cancel", color = Muted)
                }
            }
        )
    }
}

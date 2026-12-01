
package com.itevents.mobile.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.itevents.mobile.data.model.EventRequest
import com.itevents.mobile.ui.EventViewModel
import com.itevents.mobile.ui.theme.Ink
import com.itevents.mobile.ui.theme.Muted
import com.itevents.mobile.ui.theme.Paper
import com.itevents.mobile.ui.theme.White

private val eventTypeOptions = listOf(
    "WORKSHOP",
    "CONFERENCE",
    "HACKATHON",
    "TRAINING"
)

@Composable
fun AddEventScreen(
    onBack: () -> Unit,
    onEventCreated: () -> Unit,
    eventViewModel: EventViewModel = viewModel()
) {
    val uiState by eventViewModel.uiState.collectAsState()

    BackHandler(enabled = !uiState.isLoading) {
        onBack()
    }

    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var eventDate by remember { mutableStateOf("") }
    var type by remember { mutableStateOf("WORKSHOP") }
    var price by remember { mutableStateOf("0") }
    var imageUrl by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    var validationError by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        eventViewModel.clearMessages()
    }

    LaunchedEffect(uiState.message) {
        if (uiState.message != null) {
            onEventCreated()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Paper)
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 22.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // HEADER
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Text(
                    text = "Create event.",
                    color = Ink,
                    fontSize = 29.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Add a new technology event.",
                    color = Muted,
                    fontSize = 14.sp
                )
            }

            TextButton(
                onClick = onBack,
                enabled = !uiState.isLoading
            ) {
                Text(
                    text = "← Back",
                    color = Ink,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }
        }

        // SPACE BETWEEN HEADER AND FORM
        Spacer(modifier = Modifier.height(12.dp))

        // EVENT TITLE
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Event title") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        // DESCRIPTION
        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        // CITY
        OutlinedTextField(
            value = city,
            onValueChange = { city = it },
            label = { Text("City") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        // LOCATION
        OutlinedTextField(
            value = location,
            onValueChange = { location = it },
            label = { Text("Location / Address") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        // DATE
        OutlinedTextField(
            value = eventDate,
            onValueChange = { eventDate = it },
            label = { Text("Date (yyyy-MM-ddTHH:mm:ss)") },
            placeholder = { Text("2026-12-15T14:30:00") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        // EVENT TYPE
        Column {
            OutlinedTextField(
                value = type,
                onValueChange = {},
                readOnly = true,
                label = { Text("Event type") },
                trailingIcon = {
                    TextButton(
                        onClick = { expanded = !expanded }
                    ) {
                        Text(
                            text = if (expanded) "▲" else "▼",
                            color = Ink
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier.background(Paper)
            ) {
                eventTypeOptions.forEach { option ->
                    DropdownMenuItem(
                        text = {
                            Text(option, color = Ink)
                        },
                        onClick = {
                            type = option
                            expanded = false
                        }
                    )
                }
            }
        }

        // PRICE
        OutlinedTextField(
            value = price,
            onValueChange = { price = it },
            label = { Text("Price (TND)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        // IMAGE URL
        OutlinedTextField(
            value = imageUrl,
            onValueChange = { imageUrl = it },
            label = { Text("Image URL (optional)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        // VALIDATION ERROR
        if (validationError != null) {
            Text(
                text = validationError!!,
                color = MaterialTheme.colorScheme.error
            )
        }

        // API ERROR
        if (uiState.error != null) {
            Text(
                text = uiState.error ?: "Unable to create event.",
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // PUBLISH BUTTON
        Button(
            onClick = {
                val parsedPrice = price.toDoubleOrNull()

                validationError = when {
                    title.isBlank() ->
                        "Please enter an event title."

                    description.isBlank() ->
                        "Please enter a description."

                    city.isBlank() ->
                        "Please enter a city."

                    location.isBlank() ->
                        "Please enter a location."

                    eventDate.isBlank() ->
                        "Please enter the event date."

                    parsedPrice == null || parsedPrice < 0 ->
                        "Please enter a valid non-negative price."

                    else -> null
                }

                if (validationError == null) {
                    eventViewModel.createEvent(
                        EventRequest(
                            title = title.trim(),
                            description = description.trim(),
                            city = city.trim(),
                            location = location.trim(),
                            eventDate = eventDate.trim(),
                            type = type,
                            price = parsedPrice!!,
                            imageUrl = imageUrl.trim().ifBlank { null }
                        )
                    )
                }
            },
            enabled = !uiState.isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Ink,
                contentColor = White
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator(
                    color = White,
                    modifier = Modifier.height(22.dp),
                    strokeWidth = 2.dp
                )
            } else {
                Text(
                    text = "Publish event",
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // CANCEL BUTTON
        TextButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth(),
            enabled = !uiState.isLoading
        ) {
            Text("Cancel", color = Muted)
        }

        Spacer(modifier = Modifier.height(12.dp))
    }
}


package com.itevents.mobile.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.itevents.mobile.ui.EventViewModel
import com.itevents.mobile.ui.RegistrationViewModel
import com.itevents.mobile.ui.theme.Ink
import com.itevents.mobile.ui.theme.Muted
import com.itevents.mobile.ui.theme.Paper
import com.itevents.mobile.ui.theme.PastelBlue
import com.itevents.mobile.ui.theme.White

@Composable
fun EventDetailsScreen(
    eventId: Long,
    onBack: () -> Unit,
    eventViewModel: EventViewModel = viewModel(),
    registrationViewModel: RegistrationViewModel = viewModel()
) {
    val eventState by eventViewModel.uiState.collectAsState()
    val registrationState by registrationViewModel.uiState.collectAsState()

    LaunchedEffect(eventId) {
        eventViewModel.loadEventDetails(eventId)
        registrationViewModel.clearMessages()
    }

    val event = eventState.selectedEvent

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Paper)
            .padding(horizontal = 22.dp)
            .padding(top = 40.dp, bottom = 22.dp)
    ) {
        when {
            eventState.isLoading -> {
                CircularProgressIndicator(color = Ink)
                Text(
                    text = "Loading event details...",
                    color = Muted,
                    modifier = Modifier.padding(top = 12.dp)
                )
            }

            eventState.error != null -> {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Start
                ) {
                    TextButton(onClick = onBack) {
                        Text("← Back to events", color = Ink)
                    }
                }

                Text(
                    text = eventState.error ?: "Unable to load event",
                    color = MaterialTheme.colorScheme.error
                )

                TextButton(
                    onClick = { eventViewModel.loadEventDetails(eventId) }
                ) {
                    Text("Try again", color = Ink)
                }
            }

            event != null -> {
                // Back button and event type on the same row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    TextButton(
                        onClick = onBack,
                        modifier = Modifier.padding(start = 0.dp)
                    ) {
                        Text(
                            text = "← Back to events",
                            color = Ink,
                            fontSize = 13.sp
                        )
                    }

                    Text(
                        text = event.type.replace("_", " "),
                        color = Muted,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp,
                        modifier = Modifier.padding(top = 14.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = event.title,
                    color = Ink,
                    fontSize = 30.sp,
                    lineHeight = 36.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(22.dp))

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            PastelBlue,
                            RoundedCornerShape(16.dp)
                        )
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    DetailItem("CITY", event.city)
                    DetailItem("LOCATION", event.location)
                    DetailItem(
                        "DATE",
                        event.eventDate.replace("T", " ")
                    )
                    DetailItem(
                        "PRICE",
                        if (event.price == 0.0) "FREE"
                        else "${event.price} TND"
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "About this event",
                    color = Ink,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = event.description,
                    color = Muted,
                    fontSize = 15.sp,
                    lineHeight = 24.sp
                )

                Spacer(modifier = Modifier.height(24.dp))

                if (registrationState.message != null) {
                    Text(
                        text = registrationState.message!!,
                        color = Ink,
                        fontWeight = FontWeight.Medium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }

                if (registrationState.error != null) {
                    Text(
                        text = registrationState.error!!,
                        color = MaterialTheme.colorScheme.error
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }

                Button(
                    onClick = {
                        registrationViewModel.registerForEvent(eventId)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    enabled = !registrationState.isLoading,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Ink,
                        contentColor = White
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    if (registrationState.isLoading) {
                        CircularProgressIndicator(
                            color = White,
                            modifier = Modifier.height(22.dp)
                        )
                    } else {
                        Text(
                            "Register for this event",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            else -> {
                Text(
                    text = "Event not found.",
                    color = Muted
                )
            }
        }
    }
}

@Composable
private fun DetailItem(
    label: String,
    value: String
) {
    Column {
        Text(
            text = label,
            color = Muted,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.5.sp
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = value,
            color = Ink,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

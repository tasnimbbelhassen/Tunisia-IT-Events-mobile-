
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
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
import com.itevents.mobile.ui.RegistrationViewModel
import com.itevents.mobile.ui.theme.Ink
import com.itevents.mobile.ui.theme.Muted
import com.itevents.mobile.ui.theme.Paper
import com.itevents.mobile.ui.theme.PastelGreen
import com.itevents.mobile.ui.theme.White

@Composable
fun MyRegistrationsScreen(
    onBack: () -> Unit,
    registrationViewModel: RegistrationViewModel = viewModel()
) {
    val uiState by registrationViewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        registrationViewModel.loadMyRegistrations()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Paper)
            .statusBarsPadding()
            .padding(horizontal = 20.dp)
            .padding(top = 18.dp, bottom = 18.dp)
    ) {
        TextButton(onClick = onBack) {
            Text(
                text = "← Back to events",
                color = Ink,
                fontWeight = FontWeight.Medium
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "My registrations.",
            color = Ink,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Keep track of your tech experiences.",
            color = Muted,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        if (uiState.isLoading) {
            CircularProgressIndicator(color = Ink)

        } else if (uiState.error != null) {
            Text(
                text = uiState.error ?: "Unable to load registrations",
                color = Ink
            )

            TextButton(
                onClick = {
                    registrationViewModel.loadMyRegistrations()
                }
            ) {
                Text("Try again", color = Ink)
            }

        } else if (uiState.registrations.isEmpty()) {
            Text(
                text = "You haven't registered for any events yet.",
                color = Muted,
                modifier = Modifier.padding(vertical = 20.dp)
            )

        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(
                    items = uiState.registrations,
                    key = { it.id }
                ) { registration ->

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = PastelGreen
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp)
                        ) {
                            Text(
                                text = "REGISTERED EVENT",
                                color = Muted,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.5.sp
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = registration.eventTitle,
                                color = Ink,
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = registration.city,
                                color = Ink,
                                fontSize = 14.sp
                            )

                            Text(
                                text = registration.eventDate.replace("T", " "),
                                color = Muted,
                                fontSize = 12.sp
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End
                            ) {
                                Button(
                                    onClick = {
                                        registrationViewModel.cancelRegistration(
                                            registration.eventId
                                        )
                                    },
                                    enabled = !uiState.isLoading,
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Ink,
                                        contentColor = White
                                    )
                                ) {
                                    Text("Cancel registration")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

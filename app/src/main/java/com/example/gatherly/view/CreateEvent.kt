package com.example.gatherly.view

import android.os.Build
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusProperties
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.gatherly.CreateEventTopBar
import com.example.gatherly.Routes
import com.example.gatherly.entities.Event
import com.example.gatherly.entities.Group
import com.example.gatherly.viewmodel.EventViewModel
import com.example.gatherly.viewmodel.GroupViewModel
import java.text.SimpleDateFormat
import java.time.Instant
import java.util.Date
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateEvent(navController: NavController, eventViewModel: EventViewModel, groupId: Int) {
    CreateEventTopBar { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            var eventTitle by remember { mutableStateOf("") }
            var eventDescription by remember { mutableStateOf("") }
            var eventLocation by remember { mutableStateOf("") }
            var eventTime by remember { mutableStateOf("") }
            val activityType = listOf("On-campus", "Social/Fun", "Study", "Exercise")
            var isExpanded by remember { mutableStateOf(false) }
            var selectedActivity by remember { mutableStateOf(activityType[0]) }
            var pollTitle by remember { mutableStateOf("") }
            var isTitleEnabled by remember { mutableStateOf(false) }
            var timeSlotList by remember { mutableStateOf(listOf("")) }
            isTitleEnabled = timeSlotList.size > 1
            var eventDate by remember { mutableStateOf("") }
            val calendar = java.util.Calendar.getInstance()
            calendar.set(2024, 0, 1) // month (0) is January
            val datePickerState = rememberDatePickerState(
                initialSelectedDateMillis = Instant.now().toEpochMilli()
            )
            var showDatePicker by remember {
                mutableStateOf(false)
            }
            var selectedDate by remember {
                mutableStateOf(System.currentTimeMillis()) //automatically selects today's date
            }

            val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.ROOT)
            val formattedDate = formatter.format(Date(selectedDate))

            val context = LocalContext.current

            fun addTimeSlot() {
                timeSlotList = timeSlotList + ""
            }

            fun removeLastTimeSlot() {
                if (timeSlotList.isNotEmpty()) {
                    val updatedList = timeSlotList.toMutableList()
                    updatedList.removeLast()
                    timeSlotList = updatedList.toList()
                }
            }

            fun onCancelClicked() {
                navController.navigate(Routes.ViewGroup.value+"/${groupId}")
            }

            fun onConfirmClicked() {
                val event = Event(
                    0,
                    groupId,
                    eventTitle,
                    eventDescription,
                    eventLocation,
                    formattedDate,
                    selectedActivity,
                    eventTime
                )
                eventViewModel.insertEvent(event)
                Toast.makeText(context, "Event: " + event.title + " created", Toast.LENGTH_SHORT)
                    .show()
                navController.navigate(Routes.GroupListPage.value)
            }

            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                modifier = Modifier
                    .fillMaxSize()

            ) {
                item {
                    OutlinedTextField(
                        value = eventTitle,
                        onValueChange = { eventTitle = it },
                        label = { Text("Event Title") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = TextFieldDefaults.textFieldColors(
                            containerColor = Color.Transparent
                        )
                    )
                    OutlinedTextField(
                        value = eventDescription,
                        onValueChange = { eventDescription = it },
                        label = { Text("Event Description") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = TextFieldDefaults.textFieldColors(
                            containerColor = Color.Transparent
                        )
                    )
                    OutlinedTextField(
                        value = eventLocation,
                        onValueChange = { eventLocation = it },
                        label = { Text("Event Location") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = TextFieldDefaults.textFieldColors(
                            containerColor = Color.Transparent
                        )
                    )

                    if (showDatePicker) {
                        DatePickerDialog(
                            onDismissRequest = {
                                showDatePicker = false
                            },
                            confirmButton = {
                                TextButton(onClick = {
                                    showDatePicker = false
                                    selectedDate = datePickerState.selectedDateMillis!!
                                }) {
                                    Text(text = "OK")
                                }
                            },
                            dismissButton = {
                                TextButton(onClick = {
                                    showDatePicker = false
                                }) {
                                    Text(text = "Cancel")
                                }
                            }
                        ) //end of dialog
                        { //still column scope
                            DatePicker(
                                state = datePickerState
                            )
                        }
                    }

                    OutlinedTextField(
                        modifier = Modifier
                            .padding(bottom = 10.dp)
                            .fillMaxWidth(),
                        value = formattedDate,
                        onValueChange = {},
                        singleLine = true,
                        label = { Text("Event Date") },
                        trailingIcon = {
                            IconButton(onClick = { showDatePicker = true }) {
                                Icon(Icons.Filled.DateRange, contentDescription = "Select Date")
                            }
                        },
                        readOnly = true // To prevent keyboard input
                    )

                    OutlinedTextField(
                        value = eventTime,
                        onValueChange = { eventTime = it },
                        label = { Text("Event Time") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = TextFieldDefaults.textFieldColors(
                            containerColor = Color.Transparent
                        )
                    )

                    ExposedDropdownMenuBox(
                        expanded = isExpanded,
                        onExpandedChange = { isExpanded = it },
                    ) {
                        TextField(
                            modifier = Modifier
                                .menuAnchor()
                                .fillMaxWidth()
                                .focusProperties {
                                    canFocus = false
                                }
                                .padding(bottom = 8.dp),
                            readOnly = true,
                            value = selectedActivity,
                            onValueChange = {},
                            label = { Text("Activity Type") },
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = isExpanded)
                            },
                        )
                        ExposedDropdownMenu(
                            expanded = isExpanded,
                            onDismissRequest = { isExpanded = false }
                        )
                        {
                            activityType.forEach { selectionOption ->
                                DropdownMenuItem(
                                    text = { Text(selectionOption) },
                                    onClick = {
                                        selectedActivity = selectionOption
                                        isExpanded = false
                                    },
                                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding,
                                )
                            }
                        }
                    }
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp)
                                .padding(bottom = 20.dp),
                            //horizontalArrangement = if (timeSlotList.size > 1) Arrangement.SpaceEvenly else Arrangement.Absolute.Center
                        ) {
                            Button(
                                onClick = { onCancelClicked() },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Cancel")
                            }
                            Spacer(modifier = Modifier.width(20.dp))
                            Button(
                                onClick = { onConfirmClicked() },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Confirm")
                            }
                        }

                    //Divider(modifier = Modifier.padding(vertical = 15.dp))


//                    OutlinedTextField(
//                        value = pollTitle,
//                        onValueChange = { pollTitle = it },
//                        label = { Text("Poll Title") },
//                        modifier = Modifier
//                            .fillMaxWidth()
//                            .padding(bottom = 8.dp),
//                        enabled = isTitleEnabled
//                    )
//                }
//                items(timeSlotList.size) { index ->
//                    OutlinedTextField(
//                        value = timeSlotList[index],
//                        onValueChange = {
//                            val updatedList = timeSlotList.toMutableList()
//                            updatedList[index] = it
//                            timeSlotList = updatedList
//                        },
//                        label = { Text("Time Slot ${index + 1}") },
//                        modifier = Modifier.fillMaxWidth(),
//                        colors = TextFieldDefaults.textFieldColors(
//                            containerColor = Color.Transparent
//                        )
//                    )
//                }
//
//                item {
//                    Row(
//                        modifier = Modifier
//                            .fillMaxWidth()
//                            .padding(10.dp),
//                        horizontalArrangement = if (timeSlotList.size > 1) Arrangement.SpaceEvenly else Arrangement.Center
//                    ) {
//                        Button(
//                            onClick = { addTimeSlot() },
//                            modifier = Modifier.padding(top = 5.dp),
//                        ) {
//                            Text("Add Time Slot")
//                        }
//                        Spacer(modifier = Modifier.width(5.dp))
//                        if (timeSlotList.size > 1) {
//                            Button(
//                                onClick = { removeLastTimeSlot() },
//                                modifier = Modifier.padding(top = 8.dp)
//                            ) {
//                                Text("Remove Time Slot")
//                            }
//                        }
//                    }
//                }
//
//
//                item {
//                    Row(
//                        modifier = Modifier
//                            .fillMaxWidth()
//                            .padding(10.dp)
//                            .padding(bottom = 20.dp),
//                        horizontalArrangement = if (timeSlotList.size > 1) Arrangement.SpaceEvenly else Arrangement.Absolute.Center
//                    ) {
//                        Button(
//                            onClick = { onCancelClicked() },
//                            modifier = Modifier.weight(1f)
//                        ) {
//                            Text("Cancel")
//                        }
//                        Spacer(modifier = Modifier.width(20.dp))
//                        Button(
//                            onClick = { onConfirmClicked() },
//                            modifier = Modifier.weight(1f)
//                        ) {
//                            Text("Confirm")
//                        }
//                    }
//                }
                }
            }
        }
    }
}
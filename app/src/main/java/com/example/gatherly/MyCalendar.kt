package com.example.gatherly

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gatherly.R
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.focus.focusProperties
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.OutlinedTextField
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.TextFieldValue
import java.text.SimpleDateFormat
import java.util.*


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewScreen() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Image taking up 100% width and 75% height of the screen
        val imageHeight = (LocalContext.current.resources.displayMetrics.heightPixels * 0.25).toInt()
        Image(
            painter = painterResource(id = R.drawable.when2meet_screenshot),
            contentDescription = "Image",
            modifier = Modifier
                .fillMaxWidth()
            .height(imageHeight.dp),
            //contentScale = ContentScale.FillWidth
        )

        val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        var currentDate by remember { mutableStateOf(dateFormat.format(Date())) }
        val leftArrowIcon: Painter = painterResource(R.drawable.left_arrow)
        val rightArrowIcon: Painter = painterResource(R.drawable.right_arrow)

        // Navigation Row

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { /* Handle left arrow click */ },
                modifier = Modifier.size(32.dp) // Set the size of the icon button
            ) {
                Icon(painter = leftArrowIcon, contentDescription = "Left Arrow")
            }

            Spacer(modifier = Modifier.width(16.dp)) // Add spacing between buttons

            OutlinedTextField(
                value = TextFieldValue(currentDate),
                onValueChange = { currentDate = it.text },
                label = { Text(text = "Date") },
                modifier = Modifier.width(150.dp),
                readOnly = true // Prevent editing of the text field
            )
            Spacer(modifier = Modifier.width(16.dp)) // Add spacing between buttons

            IconButton(
                onClick = { /* Handle right arrow click */ },
                modifier = Modifier.size(32.dp) // Set the size of the icon button
            ) {
                Icon(painter = rightArrowIcon, contentDescription = "Right Arrow")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Filter
        val filterOptions = listOf("Activity", "Date", "Person", "None")
        var isExpanded by remember { mutableStateOf(false) }
        var selectedFilter by remember { mutableStateOf(filterOptions[0]) }

        ExposedDropdownMenuBox(
            expanded = isExpanded,
            onExpandedChange = { isExpanded = it },
        ) {

            TextField(
                value = selectedFilter,
                onValueChange = {},
                readOnly = true,
                label = { androidx.compose.material3.Text("Filter by") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isExpanded) },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
                    .focusProperties {
                        canFocus = false
                    }
                    .padding(bottom = 8.dp)
            )

            ExposedDropdownMenu(
                expanded = isExpanded,
                onDismissRequest = { isExpanded = false }) {

                filterOptions.forEach { selectionOption ->
                    androidx.compose.material3.DropdownMenuItem(
                        text = { androidx.compose.material3.Text(selectionOption) },
                        onClick = {
                            selectedFilter = selectionOption
                            isExpanded = false
                        },
                        contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = { /* Handle Add Event button click */ },
                modifier = Modifier
                    .heightIn(min = 48.dp) // Set the minimum height of the button
            ) {
                Text(text = "Add Event")
            }

            Spacer(modifier = Modifier.width(16.dp)) // Add spacing between buttons

            Button(
                onClick = { /* Handle Polls button click */ },
                modifier = Modifier
                    .heightIn(min = 48.dp) // Set the minimum height of the button
            ) {
                Text(text = "View Polls")
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewNewScreen() {
    NewScreen()
}

//import androidx.compose.foundation.Image
//import androidx.compose.foundation.layout.*
//import androidx.compose.material.Button
//import androidx.compose.material.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import com.example.gatherly.R
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.ExposedDropdownMenuBox
//import androidx.compose.material3.ExposedDropdownMenuDefaults
//import androidx.compose.material3.TextField
//import androidx.compose.runtime.*
//import androidx.compose.ui.focus.focusProperties
//import androidx.compose.material.Icon
//import androidx.compose.material.IconButton
//import androidx.compose.material.OutlinedTextField
//import androidx.compose.ui.graphics.painter.Painter
//import androidx.compose.ui.layout.ContentScale
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.text.input.TextFieldValue
//import java.text.SimpleDateFormat
//import java.util.*
//
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun NewScreen() {
//    Column(
//        modifier = Modifier.fillMaxSize(),
//        verticalArrangement = Arrangement.Top,
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        // Image taking up 100% width and 75% height of the screen
//        val imageHeight = (LocalContext.current.resources.displayMetrics.heightPixels * 0.25).toInt()
//        Image(
//            painter = painterResource(id = R.drawable.when2meet_screenshot),
//            contentDescription = "Image",
//            modifier = Modifier
//                .fillMaxWidth()
//            .height(imageHeight.dp),
//            //contentScale = ContentScale.FillWidth
//        )
//
//        val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
//        var currentDate by remember { mutableStateOf(dateFormat.format(Date())) }
//        val leftArrowIcon: Painter = painterResource(R.drawable.left_arrow)
//        val rightArrowIcon: Painter = painterResource(R.drawable.right_arrow)
//
//        // Navigation Row
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        Row(
//            modifier = Modifier.fillMaxWidth(),
//            horizontalArrangement = Arrangement.Center,
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            IconButton(
//                onClick = { /* Handle left arrow click */ },
//                modifier = Modifier.size(32.dp) // Set the size of the icon button
//            ) {
//                Icon(painter = leftArrowIcon, contentDescription = "Left Arrow")
//            }
//
//            Spacer(modifier = Modifier.width(16.dp)) // Add spacing between buttons
//
//            OutlinedTextField(
//                value = TextFieldValue(currentDate),
//                onValueChange = { currentDate = it.text },
//                label = { Text(text = "Date") },
//                modifier = Modifier.width(150.dp),
//                readOnly = true // Prevent editing of the text field
//            )
//            Spacer(modifier = Modifier.width(16.dp)) // Add spacing between buttons
//
//            IconButton(
//                onClick = { /* Handle right arrow click */ },
//                modifier = Modifier.size(32.dp) // Set the size of the icon button
//            ) {
//                Icon(painter = rightArrowIcon, contentDescription = "Right Arrow")
//            }
//        }
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        // Filter
//        val filterOptions = listOf("Activity", "Date", "Person", "None")
//        var isExpanded by remember { mutableStateOf(false) }
//        var selectedFilter by remember { mutableStateOf(filterOptions[0]) }
//
//        ExposedDropdownMenuBox(
//            expanded = isExpanded,
//            onExpandedChange = { isExpanded = it },
//        ) {
//
//            TextField(
//                value = selectedFilter,
//                onValueChange = {},
//                readOnly = true,
//                label = { androidx.compose.material3.Text("Filter by") },
//                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isExpanded) },
//                modifier = Modifier
//                    .menuAnchor()
//                    .fillMaxWidth()
//                    .focusProperties {
//                        canFocus = false
//                    }
//                    .padding(bottom = 8.dp)
//            )
//
//            ExposedDropdownMenu(
//                expanded = isExpanded,
//                onDismissRequest = { isExpanded = false }) {
//
//                filterOptions.forEach { selectionOption ->
//                    androidx.compose.material3.DropdownMenuItem(
//                        text = { androidx.compose.material3.Text(selectionOption) },
//                        onClick = {
//                            selectedFilter = selectionOption
//                            isExpanded = false
//                        },
//                        contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
//                    )
//                }
//            }
//        }
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        // Buttons
//        Row(
//            modifier = Modifier.fillMaxWidth(),
//            horizontalArrangement = Arrangement.Center,
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Button(
//                onClick = { /* Handle Add Event button click */ },
//                modifier = Modifier
//                    .heightIn(min = 48.dp) // Set the minimum height of the button
//            ) {
//                Text(text = "Add Event")
//            }
//
//            Spacer(modifier = Modifier.width(16.dp)) // Add spacing between buttons
//
//            Button(
//                onClick = { /* Handle Polls button click */ },
//                modifier = Modifier
//                    .heightIn(min = 48.dp) // Set the minimum height of the button
//            ) {
//                Text(text = "View Polls")
//            }
//        }
//    }
//}
//
//
//@Preview(showBackground = true)
//@Composable
//fun PreviewNewScreen() {
//    NewScreen()
//}


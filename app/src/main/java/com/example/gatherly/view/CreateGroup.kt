package com.example.gatherly.view

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.gatherly.entities.Group
import com.example.gatherly.viewmodel.GroupViewModel
import com.example.gatherly.viewmodel.UserViewModel
import com.maxkeppeker.sheets.core.models.base.rememberUseCaseState
import com.maxkeppeler.sheets.color.ColorDialog
import com.maxkeppeler.sheets.color.models.ColorConfig
import com.maxkeppeler.sheets.color.models.ColorSelection
import com.maxkeppeler.sheets.color.models.ColorSelectionMode
import com.maxkeppeler.sheets.color.models.SingleColor


@OptIn(ExperimentalStdlibApi::class)
@Composable
fun CreateGroup(navController: NavController, userViewModel: UserViewModel, groupViewModel: GroupViewModel) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
        ,
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        var name by remember { mutableStateOf("") }
        var emoji by remember { mutableStateOf("") }
        val color = remember {mutableStateOf(Color.Red)}

        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it},
                label = { Text("Group Name") },
                modifier = Modifier
                    .fillMaxWidth()
            )
            Row (
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ){
                ColorPicker(
                    value = color.value,
                    onChangeValue = { color.value = it},
                )
                OutlinedTextField(
                    value = emoji,
                    onValueChange = { emoji = it},
                    label = { Text("Emoji") },
                )
            }
        }
        val group = Group(0, name, emoji, color.value.toArgb().toHexString())
        MemberList(navController, userViewModel, groupViewModel, group)

//        Button(onClick = { /*TODO*/ }) {
//            Text(text = "Create Group")
//        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalStdlibApi::class)
@Composable
fun ColorPicker(
    value: Color,
    onChangeValue: (Color) -> Unit
) {
    val open = remember { mutableStateOf(false) }

    OutlinedTextField(
        enabled = false, // Add this to make click event work
        modifier = Modifier
            .padding(top=8.dp)
            .clickable { open.value = true }
            .background(Color(value.toArgb())),
        value = "#${value.toArgb().toHexString().uppercase()}",
        onValueChange = {},
        colors = OutlinedTextFieldDefaults.colors( // Fixing the colors
            disabledTextColor = MaterialTheme.colorScheme.onSurface,
            disabledBorderColor = MaterialTheme.colorScheme.outline,
            disabledLeadingIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
            disabledTrailingIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
            disabledLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
            disabledPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    )

    if (open.value) {
        ColorDialog(
            state = rememberUseCaseState(visible = true, onCloseRequest = { open.value = false }),

            selection = ColorSelection(
                selectedColor = SingleColor(value.toArgb()),
                onSelectColor = { onChangeValue(Color(it))},
            ),
            config = ColorConfig(
                defaultDisplayMode = ColorSelectionMode.CUSTOM,
                allowCustomColorAlphaValues = false
            ),
        )
    }

}

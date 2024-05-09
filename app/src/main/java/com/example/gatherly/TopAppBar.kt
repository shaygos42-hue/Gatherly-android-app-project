package com.example.gatherly

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.sp
//noinspection UsingMaterialAndMaterial3Libraries
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.gatherly.viewmodel.GroupViewModel


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeTopBar(content: @Composable (PaddingValues) -> Unit) {
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(rememberTopAppBarState())

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = { Text(text = "Home", style = TextStyle(fontSize = 25.sp, fontFamily = FontFamily.Serif)) },
                actions = {
                    IconButton(onClick = { /**/ }) {
                        Icon(
                            imageVector = Icons.Filled.Notifications,
                            contentDescription = "Icon for Notif Button"
                        )
                    }
                },
                scrollBehavior = scrollBehavior
            )
        },
        content = { innerPadding ->
            Box(modifier = Modifier.padding(top = 5.dp)) {  // Additional top padding to content
                content(innerPadding)
            }
        }
    )
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalendarTopBar(content: @Composable (PaddingValues) -> Unit) {
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(rememberTopAppBarState())

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = { Text(text = "Calendar", style = TextStyle(fontSize = 25.sp, fontFamily = FontFamily.Serif)) },

                navigationIcon = {
                    IconButton(onClick = { /**/ }) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Icon for Back Button"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { /**/ }) {
                        Icon(
                            imageVector = Icons.Filled.Notifications,
                            contentDescription = "Icon for Notif Button"
                        )
                    }
                },
                scrollBehavior = scrollBehavior
            )
        },
        content = { innerPadding ->
            Box(modifier = Modifier.padding(top = 5.dp)) {  // Additional top padding to content
                content(innerPadding)
            }
        }
    )
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountTopBar(content: @Composable (PaddingValues) -> Unit) {
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(rememberTopAppBarState())

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = { Text(text = "Account", style = TextStyle(fontSize = 25.sp, fontFamily = FontFamily.Serif)) },

                navigationIcon = {
                    IconButton(onClick = { /**/ }) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Icon for Back Button"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { /**/ }) {
                        Icon(
                            imageVector = Icons.Filled.Notifications,
                            contentDescription = "Icon for Notif Button"
                        )
                    }
                },
                scrollBehavior = scrollBehavior
            )
        },
        content = { innerPadding ->
            Box(modifier = Modifier.padding(top = 5.dp)) {  // Additional top padding to content
                content(innerPadding)
            }
        }
    )
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LiveLocationTopBar(content: @Composable (PaddingValues) -> Unit) {
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(rememberTopAppBarState())

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = { Text(text = "Live Location", style = TextStyle(fontSize = 25.sp, fontFamily = FontFamily.Serif)) },

                navigationIcon = {
                    IconButton(onClick = { /**/ }) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Icon for Back Button"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { /**/ }) {
                        Icon(
                            imageVector = Icons.Filled.Notifications,
                            contentDescription = "Icon for Notif Button"
                        )
                    }
                },
                scrollBehavior = scrollBehavior
            )
        },
        content = { innerPadding ->
            Box(modifier = Modifier.padding(top = 5.dp)) {  // Additional top padding to content
                content(innerPadding)
            }
        }
    )
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateEventTopBar(content: @Composable (PaddingValues) -> Unit) {
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(rememberTopAppBarState())

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = { Text(text = "Create Event", style = TextStyle(fontSize = 25.sp, fontFamily = FontFamily.Serif)) },

                navigationIcon = {
                    IconButton(onClick = { /**/ }) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Icon for Back Button"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { /**/ }) {
                        Icon(
                            imageVector = Icons.Filled.Notifications,
                            contentDescription = "Icon for Notif Button"
                        )
                    }
                },
                scrollBehavior = scrollBehavior
            )
        },
        content = { innerPadding ->
            Box(modifier = Modifier.padding(top = 5.dp)) {  // Additional top padding to content
                content(innerPadding)
            }
        }
    )
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventListTopBar(content: @Composable (PaddingValues) -> Unit) {
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(rememberTopAppBarState())

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = { Text(text = "Available Events", style = TextStyle(fontSize = 25.sp, fontFamily = FontFamily.Serif)) },

                navigationIcon = {
                    IconButton(onClick = { /**/ }) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Icon for Back Button"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { /**/ }) {
                        Icon(
                            imageVector = Icons.Filled.Notifications,
                            contentDescription = "Icon for Notif Button"
                        )
                    }
                },
                scrollBehavior = scrollBehavior
            )
        },
        content = { innerPadding ->
            Box(modifier = Modifier.padding(top = 20.dp)) {  // Additional top padding to content
                content(innerPadding)
            }
        }
    )
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GroupListPageTopBar(content: @Composable (PaddingValues) -> Unit) {
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(rememberTopAppBarState())

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = { Text(text = "Home", style = TextStyle(fontSize = 25.sp, fontFamily = FontFamily.Serif)) },

//                navigationIcon = {
//                    IconButton(onClick = { /**/ }) {
//                        Icon(
//                            imageVector = Icons.Filled.ArrowBack,
//                            contentDescription = "Icon for Back Button"
//                        )
//                    }
//                },
                actions = {
                    IconButton(onClick = { /**/ }) {
                        Icon(
                            imageVector = Icons.Filled.Notifications,
                            contentDescription = "Icon for Notif Button"
                        )
                    }
                },
                scrollBehavior = scrollBehavior
            )
        },
        content = { innerPadding ->
            Box(modifier = Modifier.padding(top = 20.dp)) {  // Additional top padding to content
                content(innerPadding)
            }
        }
    )
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapBoxPageTopBar(navController: NavController, content: @Composable (PaddingValues) -> Unit) {
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(rememberTopAppBarState())

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = { Text(text = "Live Location", style = TextStyle(fontSize = 25.sp, fontFamily = FontFamily.Serif)) },

                navigationIcon = {
                    IconButton(onClick = {navController.navigate(Routes.GroupListPage.value)}) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Icon for Back Button"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { /**/ }) {
                        Icon(
                            imageVector = Icons.Filled.Notifications,
                            contentDescription = "Icon for Notif Button"
                        )
                    }
                },
                scrollBehavior = scrollBehavior
            )
        },
        content = { innerPadding ->
            Box(modifier = Modifier.padding(top = 20.dp)) {  // Additional top padding to content
                content(innerPadding)
            }
        }
    )
}

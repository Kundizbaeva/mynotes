package com.ai.mynotes

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp

@Composable
fun HomePages(notesList: List<NoteModeL>, selectedList: List<NoteModeL>,onClick: (Int) -> Unit) {
    Scaffold() { innerPadding ->
        LazyVerticalGrid(
            verticalArrangement = Arrangement.spacedBy(15.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .padding(innerPadding)
        )
        {
            items(count = notesList.size) {
                Notecard(
                    note = notesList[it],
                    isDone = selectedList.contains(notesList[it]),
                    onClick = {
                        onClick(it)

                    }
                )
            }
        }
    }
}


@Composable
fun Notecard(note: NoteModeL, isDone: Boolean, onClick: () -> Unit) {
    Card(
        elevation = CardDefaults.cardElevation(
            defaultElevation = 5.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = if (isDone==true) Color.Yellow else Color.Gray
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onClick() },
            verticalAlignment = Alignment.CenterVertically
        )
        {

            Checkbox(checked = isDone, onCheckedChange = { onClick() })
            Column() {
                Text(
                    text = note.title,
                    textDecoration = if (isDone)
                        TextDecoration.LineThrough
                    else TextDecoration.Underline
                )

                Text(
                    text = note.date,
                    textDecoration = if (isDone)
                        TextDecoration.LineThrough
                    else TextDecoration.None
                )

                Text(
                    text = note.status,
                    textDecoration = if (isDone)
                        TextDecoration.LineThrough
                    else TextDecoration.None
                )
            }
        }
    }
}
data class NoteModeL(
    val id: Int,
    val title: String,
    val date: String,
    val status: String,
)


var notes=listOf(
    NoteModeL(id = 0, title = "Do homework", date = "20:22", status = "done"),
    NoteModeL(id = 1, title = "Look after your pet", date = "11:43", status = "finish"),
    NoteModeL(id = 2, title = "Wash the dishes", date = "12:45", status = "done"),
    NoteModeL(id = 3, title = "Something", date = "16:25", status = "finish"),
)

@Composable
fun MainPage() {
    var selectedTab by rememberSaveable { mutableStateOf(Tabs.HOME) }
    var notesList = rememberSaveable {
        mutableStateListOf<NoteModeL>()
    }
    rememberSaveable { notesList.addAll(notes) }
    var selectedList = rememberSaveable {
        mutableStateListOf<NoteModeL>()
    }

    Scaffold(
        bottomBar = {
            NavigationBar() {
                navbarList.forEach { navbar ->
                    NavigationBarItem(
                        selected = selectedTab == navbar.tab,
                        onClick = { selectedTab = navbar.tab },
                        icon = {
                            Icon(
                                navbar.icon, contentDescription = null
                            )
                        })
                }

            }
        }) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (selectedTab) {
                Tabs.HOME -> HomePages(
                    selectedList = selectedList,
                    notesList = notesList,
                    onClick = {
                        var isAdded = selectedList.contains(notesList[it])
                        if (isAdded) selectedList.remove(notesList[it])
                        else selectedList.add(notesList[it])
                    }
                )

                Tabs.ADD -> AddNotes(onNoteAdded = { title, date ->
                    notesList.add(
                        NoteModeL(
                            id = notesList.size,
                            title = title,
                            date = date,
                            status = "NotDone"
                        )
                    )
                })

                Tabs.PROFILE -> Text("Profile")
            }
        }
    }
}


val navbarList = listOf<NavbarModel>(
    NavbarModel(Tabs.HOME, Icons.Default.Home),
    NavbarModel(Tabs.ADD, Icons.Default.AddCircle),
    NavbarModel(Tabs.PROFILE, Icons.Default.Person),
)

data class NavbarModel(
    val tab: Tabs,
    val icon: ImageVector,
)

enum class Tabs {
    HOME, ADD, PROFILE
}

@Composable
fun AddNotes(onNoteAdded: (String, String) -> Unit) {

    Column(
        modifier = Modifier
            .padding(start = 10.dp)
            .padding(top = 5.dp)
    ) {
        var title by remember { mutableStateOf("") }
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("New Note title") })
        var date by remember { mutableStateOf("") }
        OutlinedTextField(
            value = date,
            onValueChange = { date = it },
            label = { Text("New Note Date") })
        Button(onClick = {
            onNoteAdded(title, date)
        }) { Text(" Add Note ") }
    }
}
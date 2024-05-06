//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.itemsIndexed
//import androidx.compose.material.Divider
//import androidx.compose.material.SnackbarDefaults.backgroundColor
//import androidx.compose.material.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.text.TextStyle
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import java.text.SimpleDateFormat
//import java.util.*
//
//data class Notification(
//    val title: String,
//    val dateTime: Long,
//    var isRead: Boolean
//)
//
//@Composable
//fun NotificationList(notifications: List<Notification>) {
//    LazyColumn {
//        itemsIndexed(notifications) { index, notification ->
//            NotificationItem(notification = notification)
//            Divider(color = Color.Black) // Add horizontal line between items
//        }
//    }
//}
//
//@Composable
//fun NotificationItem(notification: Notification) {
//    val formattedDateTime = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date(notification.dateTime))
//    val readStatus = if (notification.isRead) "Read" else "Unread"
//
//    val textStyle = if (notification.isRead) TextStyle.Default else TextStyle(fontWeight = FontWeight.Bold)
//
//    Text(
//        text = "${if (notification.isRead) "✔️" else "❗️"} ${notification.title} ",
//        style = TextStyle(fontWeight = FontWeight.Bold, fontSize = 18.sp) // Larger title font,
//    )
//    Text(
//        text = "$formattedDateTime",
//        style = TextStyle(fontSize = 14.sp) // Date & time font size
//    )
//}
//
//@Preview(showBackground = true)
//@Composable
//fun PreviewNotificationList() {
//    val currentTime = System.currentTimeMillis()
//    val dummyNotifications = listOf(
//        Notification("Notification 1", currentTime, false),
//        Notification("Notification 2", currentTime - 1000 * 60 * 5, false),
//        Notification("Notification 3", currentTime - 1000 * 60 * 10,false),
//        Notification("Notification 4", currentTime - 1000 * 60 * 20,false),
//        Notification("Notification 5", currentTime - 1000 * 60 * 30, false),
//        Notification("Notification 6", currentTime - 1000 * 60 * 40, true),
//        Notification("Notification 7", currentTime - 1000 * 60 * 50, true),
//        Notification("Notification 8", currentTime - 1000 * 60 * 60,  true),
//        Notification("Notification 9", currentTime - 1000 * 60 * 70,  true),
//        Notification("Notification 10", currentTime - 1000 * 60 * 80,true)
//    )
//
//    NotificationList(notifications = dummyNotifications)
//}

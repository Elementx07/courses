package com.example.intern

import android.os.Bundle
import android.widget.RatingBar
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color

class Home : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val sampleCourses = listOf(
            Course("Kotlin for Beginners", 29.99, 4.5f),
            Course("Advanced Android", 49.99, 4.8f),
            Course("Data Structures in Java", 19.99, 4.2f),
            Course("Machine Learning Basics", 59.99, 4.7f),
            Course("UI/UX Fundamentals", 24.99, 4.1f)
        )

        setContent {
            MaterialTheme {
                HomeScreen(
                    courses = sampleCourses,
                    onSearch = { Toast.makeText(this, "Search tapped", Toast.LENGTH_SHORT).show() },
                    onBell = { Toast.makeText(this, "Notifications tapped", Toast.LENGTH_SHORT).show() },
                    onViewCourse = { course -> Toast.makeText(this, "View: ${course.title}", Toast.LENGTH_SHORT).show() }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    courses: List<Course>,
    onSearch: () -> Unit,
    onBell: () -> Unit,
    onViewCourse: (Course) -> Unit
) {
    val context = LocalContext.current

    Column(modifier = Modifier.fillMaxSize().padding(12.dp)) {
        TopAppBar(
            title = { Text(text = "Courses", fontSize = 20.sp, fontWeight = FontWeight.Bold) },
            actions = {
                IconButton(onClick = onSearch) {
                    Icon(Icons.Default.Search, contentDescription = "Search")
                }
                IconButton(onClick = onBell) {
                    Icon(Icons.Default.Notifications, contentDescription = "Notifications")
                }
            }
        )

        HorizontalDivider(thickness = 1.dp, color = Color.LightGray)

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(courses) { course ->
                CourseItem(course = course, onView = { onViewCourse(course) })
            }
        }
    }
}

@Composable
fun CourseItem(course: Course, onView: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)) {

            Text(text = course.title, fontWeight = FontWeight.Bold, fontSize = 16.sp)

            Spacer(modifier = Modifier.height(6.dp))

            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Text(text = "$${"%.2f".format(course.price)}", color = Color.Black)

                // Android RatingBar inside Compose
                AndroidView(
                    factory = { ctx ->
                        RatingBar(ctx).apply {
                            numStars = 5
                            stepSize = 0.5f
                            rating = course.rating
                        }
                    },
                    modifier = Modifier.padding(start = 12.dp)
                )

                Spacer(modifier = Modifier.weight(1f))

                Button(onClick = onView) {
                    Text(text = "View")
                }
            }
        }
    }
}

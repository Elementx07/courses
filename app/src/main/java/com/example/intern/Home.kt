package com.example.intern

import android.content.res.ColorStateList
import android.os.Bundle
import android.widget.RatingBar
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch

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
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "home") {
                    composable("home") {
                        HomeScreen(
                            navController = navController,
                            courses = sampleCourses,
                            onSearch = { Toast.makeText(this@Home, "Search tapped", Toast.LENGTH_SHORT).show() },
                            onBell = { Toast.makeText(this@Home, "Notifications tapped", Toast.LENGTH_SHORT).show() },
                            onViewCourse = { course -> Toast.makeText(this@Home, "View: ${course.title}", Toast.LENGTH_SHORT).show() },
                            onLogout = { Toast.makeText(this@Home, "Logout tapped", Toast.LENGTH_SHORT).show() }
                        )
                    }
                    composable("about") {
                        AboutScreen(navController = navController)
                    }
                }
            }
        }
    }
}


@Composable
fun HomeScreen(
    navController: NavController,
    courses: List<Course>,
    onSearch: () -> Unit,
    onBell: () -> Unit,
    onViewCourse: (Course) -> Unit,
    onLogout: () -> Unit
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Spacer(Modifier.height(12.dp))
                NavigationDrawerItem(
                    label = { Text("My Profile") },
                    selected = false,
                    onClick = { Toast.makeText(context, "My Profile", Toast.LENGTH_SHORT).show() }
                )
                NavigationDrawerItem(
                    label = { Text("My courses") },
                    selected = false,
                    onClick = { Toast.makeText(context, "My courses", Toast.LENGTH_SHORT).show() }
                )
                NavigationDrawerItem(
                    label = { Text("About Us") },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate("about")
                    }
                )
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                NavigationDrawerItem(
                    label = { Text("Logout") },
                    selected = false,
                    onClick = onLogout
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .padding(horizontal = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { scope.launch { drawerState.open() } }) {
                        Icon(Icons.Default.Menu, contentDescription = "Menu")
                    }
                    Text(
                        text = "Courses",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 12.dp)
                    )
                    IconButton(onClick = onSearch) {
                        Icon(Icons.Default.Search, contentDescription = "Search")
                    }
                    IconButton(onClick = onBell) {
                        Icon(Icons.Default.Notifications, contentDescription = "Notifications")
                    }
                }
            }
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(vertical = 8.dp)
            ) {
                items(courses) { course ->
                    CourseItem(course = course, onView = { onViewCourse(course) })
                }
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
                Text(text = "  ₹${"%.2f".format(course.price)}", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)

                Spacer(modifier = Modifier.weight(1f))

                val imageRes = when {
                    course.title.contains("Kotlin", ignoreCase = true) -> R.drawable.kotlin
                    course.title.contains("Android", ignoreCase = true) -> R.drawable.android
                    course.title.contains("Java", ignoreCase = true) -> R.drawable.java
                    course.title.contains("Machine Learning", ignoreCase = true) -> R.drawable.ml
                    course.title.contains("UI/UX", ignoreCase = true) -> R.drawable.figma
                    else -> null
                }

                if (imageRes != null) {
                    Image(
                        painter = painterResource(id = imageRes),
                        contentDescription = course.title,
                        modifier = Modifier
                            .size(64.dp)
                            .clickable(onClick = onView)
                    )
                } else {
                    Button(onClick = onView) {
                        Text(text = "View")
                    }
                }
            }

            // Android RatingBar inside Compose
            val starColor = Color(0xFFD99026)
            AndroidView(
                factory = { ctx ->
                    RatingBar(ctx).apply {
                        numStars = 5
                        stepSize = 0.5f
                    }
                },
                update = { ratingBar ->
                    ratingBar.rating = course.rating
                    ratingBar.progressTintList = ColorStateList.valueOf(starColor.toArgb())
                    // Set listener to enable interaction
                    ratingBar.setOnRatingBarChangeListener { _, _, _ -> }
                },
                modifier = Modifier.padding(start = 12.dp)
            )
        }
    }
}

package com.example.intern

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.intern.com.example.intern.com.example.intern.LoginScreen
import com.example.intern.com.example.intern.com.example.intern.User
import com.example.intern.com.example.intern.com.example.intern.UserStorage
import com.example.intern.ui.theme.InternTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            InternTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    val context = LocalContext.current
                    var isLoggedIn by rememberSaveable { mutableStateOf(false) }
                    val navController = rememberNavController()

                    NavHost(navController = navController, startDestination = if (isLoggedIn) "home" else "login") {
                        composable("home") {
                            HomeScreen(
                                navController = navController,
                                courses = listOf(
                                    Course("Kotlin for Beginners", 29.99, 4.5f),
                                    Course("Advanced Android", 49.99, 4.8f),
                                    Course("Data Structures in Java", 19.99, 4.2f),
                                    Course("Machine Learning Basics", 59.99, 4.7f),
                                    Course("UI/UX Fundamentals", 24.99, 4.1f)
                                ),
                                onSearch = { Toast.makeText(context, "Search tapped", Toast.LENGTH_SHORT).show() },
                                onBell = { Toast.makeText(context, "Notifications tapped", Toast.LENGTH_SHORT).show() },
                                onViewCourse = { course -> Toast.makeText(context, "View: ${course.title}", Toast.LENGTH_SHORT).show() },
                                onLogout = {
                                    isLoggedIn = false
                                    navController.navigate("login") {
                                        popUpTo("home") { inclusive = true }
                                    }
                                }
                            )
                        }
                        composable("about") {
                            AboutScreen(navController = navController)
                        }
                        composable("login") {
                            LoginScreen(
                                onLogin = { email, password ->
                                    val stored = UserStorage.getUser(context)
                                    if (stored != null && stored.email == email && stored.password == password) {
                                        isLoggedIn = true
                                        navController.navigate("home") {
                                            popUpTo("login") { inclusive = true }
                                        }
                                    } else {
                                        Toast.makeText(context, "Invalid credentials", Toast.LENGTH_SHORT).show()
                                    }
                                },
                                onGoToRegister = { navController.navigate("register") }
                            )
                        }
                        composable("register") {
                            RegisterScreen(onRegister = { user: User ->
                                UserStorage.saveUser(context, user)
                                navController.navigate("login")
                            })
                        }
                    }
                }
            }
        }
    }
}

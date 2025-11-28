package com.example.intern

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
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
                val context = LocalContext.current
                var isLoggedIn by rememberSaveable { mutableStateOf(false) }
                var showRegister by rememberSaveable { mutableStateOf(false) }

                if (isLoggedIn) {
                    val navController = rememberNavController()
                    NavHost(navController = navController, startDestination = "home") {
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
                                onLogout = { isLoggedIn = false }
                            )
                        }
                        composable("about") {
                            AboutScreen(navController = navController)
                        }
                    }
                } else {
                    if (showRegister) {
                        RegisterScreen(onRegister = { user: User ->
                            UserStorage.saveUser(context, user)
                            showRegister = false // go back to login
                        })
                    } else {
                        LoginScreen(
                            onLogin = { email, password ->
                                val stored = UserStorage.getUser(context)
                                if (stored != null && stored.email == email && stored.password == password) {
                                    isLoggedIn = true
                                } else {
                                    // simple feedback: switch to register if no user or ignore
                                    showRegister = stored == null
                                }
                            },
                            onGoToRegister = { showRegister = true }
                        )
                    }
                }
            }
        }
    }
}


package com.example.intern

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.intern.ui.theme.InternTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            InternTheme {
                var showHome by rememberSaveable { mutableStateOf(false) }

                if (showHome) {
                    // HomeScreen is the Compose screen defined in `Home.kt`
                    HomeScreen(
                        //SHOW TOAST FOR NOT IMPLEMENTED FEATURES
                        courses = listOf(
                            Course("Kotlin for Beginners", 29.99, 4.5f),
                            Course("Advanced Android", 49.99, 4.8f),
                            Course("Data Structures in Java", 19.99, 4.2f),
                            Course("Machine Learning Basics", 59.99, 4.7f),
                            Course("UI/UX Fundamentals", 24.99, 4.1f)
                        ),
                        onSearch = { /* TODO: Implement search functionality */ },
                        onBell = { /* TODO: Implement notifications functionality */ },
                        onViewCourse = { /* TODO: Implement view course functionality */ }

                    )
                } else {
                    RegisterScreen(onRegister = { showHome = true })
                }
            }
        }
    }
}

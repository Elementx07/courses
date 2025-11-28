package com.example.intern.com.example.intern.com.example.intern

import android.content.Context

object UserStorage{
    private const val PREFS = "user_prefs"
    private const val KEY_NAME = "name"
    private const val KEY_EMAIL = "email"
    private const val KEY_PASSWORD = "password"
    private const val KEY_GENDER = "gender"


    fun saveUser(context: Context, user: User){
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        prefs.edit()
            .putString(KEY_NAME, user.name)
            .putString(KEY_EMAIL, user.email)
            .putString(KEY_PASSWORD, user.password)
            .putString(KEY_GENDER, user.gender)
            .apply()
    }

    fun getUser (context: Context): User? {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val name = prefs.getString(KEY_NAME, null) ?: return null
        val email = prefs.getString(KEY_EMAIL, null) ?: return null
        val password = prefs.getString(KEY_PASSWORD, null) ?: return null
        val gender = prefs.getString(KEY_GENDER, null) ?: return null
        return User(
            name = name,
            email = email,
            password = password,
            gender = gender)
    }
}
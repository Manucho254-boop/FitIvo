package com.example.fitivo.viewmodel

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import com.example.fitivo.model.UserStats

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val sharedPrefs = application.getSharedPreferences("fitivo_prefs", Context.MODE_PRIVATE)

    private val _userStats = mutableStateOf(UserStats())
    val userStats: State<UserStats> = _userStats

    // Persisted user data
    private val _userName = mutableStateOf(sharedPrefs.getString("user_name", "GUEST") ?: "GUEST")
    val userName: State<String> = _userName

    private val _userEmail = mutableStateOf(sharedPrefs.getString("user_email", "guest@fitivo.com") ?: "guest@fitivo.com")
    val userEmail: State<String> = _userEmail
    
    private val _hasSeenTutorial = mutableStateOf(sharedPrefs.getBoolean("has_seen_tutorial", false))
    val hasSeenTutorial: State<Boolean> = _hasSeenTutorial

    init {
        // Default static data for preview/ui testing
        _userStats.value = UserStats(
            steps = 8432,
            calories = 1240,
            weeklyProgress = listOf(0.4f, 0.7f, 0.5f, 0.9f, 0.6f, 0.3f, 0.8f)
        )
    }
    
    fun setTutorialSeen() {
        _hasSeenTutorial.value = true
        sharedPrefs.edit().putBoolean("has_seen_tutorial", true).apply()
    }

    fun setUserCredentials(name: String, email: String) {
        val upperName = name.uppercase()
        val lowerEmail = email.lowercase()
        _userName.value = upperName
        _userEmail.value = lowerEmail
        sharedPrefs.edit().apply {
            putString("user_name", upperName)
            putString("user_email", lowerEmail)
            apply()
        }
    }

    fun updateSteps(steps: Int) {
        _userStats.value = _userStats.value.copy(steps = steps)
    }

    fun updateCalories(calories: Int) {
        _userStats.value = _userStats.value.copy(calories = calories)
    }
    
    fun logout() {
        _userName.value = "GUEST"
        _userEmail.value = "guest@fitivo.com"
        sharedPrefs.edit().apply {
            remove("user_name")
            remove("user_email")
            apply()
        }
    }
}

package com.example.fitivo.model

data class UserStats(
    val steps: Int = 0,
    val calories: Int = 0,
    val weeklyProgress: List<Float> = listOf(0f, 0f, 0f, 0f, 0f, 0f, 0f)
)

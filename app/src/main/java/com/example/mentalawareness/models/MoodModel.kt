package com.example.mentalawareness.models


data class MoodModel(
    val id: String = System.currentTimeMillis().toString(),
    val mood: String,
    val copingMethod : String,
    val trigger: String,
    val  intensity: Int,
    val note: String,
    val timestamp: Long = System.currentTimeMillis()
)
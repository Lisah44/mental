package com.example.mentalawareness.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.mentalawareness.models.MoodModel

class AppViewModel : ViewModel() {

    // User type
    var userType by mutableStateOf("")

    // Internal mood list
    private val _moods = mutableStateListOf<MoodModel>()

    // Public read-only access
    val moods: List<MoodModel> get() = _moods

    fun setUserType(type: String) {
        userType = type
    }

    fun addMood(mood: MoodModel) {
        _moods.add(mood)
    }
}
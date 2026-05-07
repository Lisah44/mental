package com.example.mentalawareness.data

import com.example.mentalawareness.models.MoodModel

object MoodRepository {

    private val moodList = mutableListOf<MoodModel>()

    fun saveMood(mood: MoodModel) {
        moodList.add(mood)
    }

    fun getAllMoods(): List<MoodModel> {
        return moodList.sortedByDescending { it.timestamp }
    }

    fun getLatestMood(): MoodModel? {
        return moodList.maxByOrNull { it.timestamp }
    }

    fun deleteMood(id: String) {
        moodList.removeAll { it.id == id }
    }

    fun clearMoods() {
        moodList.clear()
    }
}
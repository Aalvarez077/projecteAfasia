package com.example.afasiaproject.ui

import android.content.Context
import kotlinx.serialization.json.*

object VocabularyManager {
    private var jsonFile: Map<String, JsonElement> = emptyMap()

    // Llama a esta función UNA VEZ en el onCreate de tu MainActivity
    fun init(context: Context) {
        try {
            val jsonString = context.assets.open("dictionary.json").bufferedReader().use { it.readText() }
            jsonFile = Json.decodeFromString(jsonString)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun getCategories(): List<String> = jsonFile.keys.toList()

    fun getWords(category: String): List<String> {
        val element = jsonFile[category] ?: return emptyList()
        return when (element) {
            is JsonArray -> element.map { it.jsonPrimitive.content }
            is JsonObject -> element.keys.toList()
            else -> emptyList()
        }
    }

    fun hasSubcategories(name: String): Boolean = jsonFile[name] is JsonObject
}

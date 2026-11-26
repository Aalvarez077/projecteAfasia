package com.example.afasiaproject.ui

import kotlinx.serialization.json.*
import java.io.File

object VocabularyManager {
    // Usamos JsonElement para que no falle al encontrar el objeto de "Feina"
    private val jsonFile: Map<String, JsonElement> by lazy {
        val file = File("app/src/main/java/com/example/afasiaproject/data/dictionary.json")
        if (file.exists()) {
            Json.decodeFromString(file.readText())
        } else {
            emptyMap()
        }
    }

    // Las categorías son las llaves del JSON
    fun getCategories(): List<String> {
        return jsonFile.keys.toList()
    }

    // Si es una lista devuelve palabras, si es un objeto (como Feina) devuelve sus claves
    fun getWords(category: String): List<String> {
        val element = jsonFile[category] ?: return emptyList()
        return when (element) {
            is JsonArray -> element.map { it.jsonPrimitive.content }
            is JsonObject -> element.keys.toList()
            else -> emptyList()
        }
    }
}

package com.example.afasiaproject.ui

import android.content.Context
import kotlinx.serialization.json.*
import java.io.BufferedReader
import java.io.InputStream
import java.io.InputStreamReader

object VocabularyManager {
    private var jsonFile: Map<String, JsonElement> = emptyMap()

    fun init(context: Context) {
        try {
            val inputStream: InputStream = context.assets.open("dictionary.json")
            val reader = BufferedReader(InputStreamReader(inputStream))
            val jsonString = reader.readText()
            reader.close()
            inputStream.close()
            jsonFile = Json.decodeFromString(jsonString)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun getCategories(): List<String> {
        return jsonFile.keys.toList()
    }

     private fun findElement(name: String): JsonElement? {
        val rootElement = jsonFile.get(name)
        if (rootElement != null) {
            return rootElement
        }
        for (entry in jsonFile) {
            val value = entry.value
            if (value is JsonObject) {
                val sub = value.get(name)
                if (sub != null) {
                    return sub
                }
            }
        }
        return null
    }

    fun getWords(name: String): List<String> {
        val element = findElement(name)
        if (element is JsonArray) {
            val result = mutableListOf<String>()
            for (item in element) {
                result.add(item.jsonPrimitive.content)
            }
            return result
        }
        return emptyList()
    }

    fun hasSubcategories(name: String): Boolean {
        val element = findElement(name)
        // Si el elemento existe en el JSON (es objeto o lista), devolvemos true para navegar
        if (element != null) {
            return true
        }
        return false
    }

    fun getSubcategories(name: String): List<String> {
        val element = findElement(name)
        if (element is JsonObject) {
            return element.keys.toList()
        }
        return emptyList()
    }
}

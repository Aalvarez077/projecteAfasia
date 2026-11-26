package com.example.afasiaproject.ui

import android.content.Context
import kotlinx.serialization.json.*
import java.io.BufferedReader
import java.io.InputStream
import java.io.InputStreamReader

object VocabularyManager {
    private var jsonFile: Map<String, JsonElement> = emptyMap()

    // Llama a esta función UNA VEZ en el onCreate de tu MainActivity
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

    fun getWords(category: String): List<String> {
        val element = jsonFile.get(category)
        if (element is JsonArray) {
            return element.map { it.jsonPrimitive.content}
        }
        return emptyList()
    }
    fun getWords(category: String, subcategory: String?): List<String>{
        val element = jsonFile.get(category)
        if (element is JsonObject) {
            val subElement = element.get(subcategory)
            if (subElement is JsonArray) {
                return subElement.map { it.jsonPrimitive.content }
            }
        }
        return emptyList()
    }

    fun hasSubcategories(name: String): Boolean {
        val element = jsonFile.get(name)
        if (element is JsonObject) {
            return true
        }
        return false
    }
    fun getSubcategories (category : String ): List<String>{
        val element = jsonFile.get(category)
        if (element is JsonObject) {
            return element.keys.toList()
        }
        return emptyList()

    }
}
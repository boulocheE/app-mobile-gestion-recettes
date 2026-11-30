package com.example.myr

import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL

suspend fun testerServeur() = withContext(Dispatchers.IO) {
    try {
        val connexion = URL("http://10.0.2.2:8080/items").openConnection() as HttpURLConnection
        connexion.requestMethod = "GET"
        connexion.connectTimeout = 5000
        connexion.readTimeout = 5000

        val code = connexion.responseCode
        val corps = connexion.inputStream.bufferedReader().use { it.readText() }

        Log.d("TEST_API", "Code HTTP : $code")
        Log.d("TEST_API", "Réponse : $corps")
        connexion.disconnect()
    } catch (e: Exception) {
        Log.e("TEST_API", "Erreur : ${e.message}", e)
    }
}
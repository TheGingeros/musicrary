package cz.cvut.fit.wladaosk.core.data.api

import android.util.Log
import cz.cvut.fit.wladaosk.core.domain.HttpException
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.HttpRequestBuilder
import io.ktor.client.request.request
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.HttpMethod
import io.ktor.http.contentType
import io.ktor.http.isSuccess
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

// A class that sets up and provides HTTP requests using Ktor client
class ApiClient {

    // Initialize the HTTP client with necessary configurations
    private val httpClient = HttpClient {
        // Set default parameters for all requests
        defaultRequest {
            contentType(ContentType.Application.Json) // Send requests as JSON
            url("https://api.deezer.com/")            // Base URL for all requests
        }

        // Enable JSON (de)serialization using kotlinx.serialization
        install(ContentNegotiation) {
            json(
                Json {
                    ignoreUnknownKeys = true // Ignore unknown fields in the response
                }
            )
        }

        // Enable full logging of requests and responses for debugging
        install(Logging) {
            level = LogLevel.ALL
            logger = object : Logger {
                override fun log(message: String) {
                    Log.d("ktor", message) // Print logs to Android Logcat
                }
            }
        }
    }

    // Generic method to make an HTTP request and deserialize the response into type T
    internal suspend inline fun <reified T : Any> request(
        endpoint: String, // e.g., "search" or "playlist/3155776842"
        method: HttpMethod, // HTTP method to use (GET, POST, etc.)
        requestBuilder: HttpRequestBuilder.() -> Unit = {}, // Additional request customization
    ): T {
        // Send the request
        val response = httpClient.request(endpoint) {
            this.method = method          // Set the HTTP method
            requestBuilder()              // Apply any additional configuration
        }

        // Check if the response was successful (2xx status code)
        return if (response.status.isSuccess()) {
            response.body()              // Deserialize and return the response body
        } else {
            // If not successful, throw a custom HttpException with status and error body
            throw HttpException(response.status.value, response.bodyAsText())
        }
    }
}

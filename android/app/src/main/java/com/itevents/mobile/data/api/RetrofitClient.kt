
package com.itevents.mobile.data.api

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Configures Retrofit and provides access to all backend APIs.
 */
object RetrofitClient {

    // Special Android emulator address for accessing the computer's localhost.
    private const val BASE_URL = "http://127.0.0.1:8081/"

    // Stores the JWT token while the application process is running.
    @Volatile
    private var authToken: String? = null

    /**
     * Save the JWT token after a successful login or registration.
     */
    fun setAuthToken(token: String?) {
        authToken = token
    }

    /**
     * Clear the JWT token when the user logs out.
     */
    fun clearAuthToken() {
        authToken = null
    }

    // Automatically adds the JWT token to authenticated requests.
    private val authInterceptor = okhttp3.Interceptor { chain ->

        val originalRequest = chain.request()

        val requestBuilder = originalRequest.newBuilder()

        authToken?.let { token ->
            requestBuilder.header(
                "Authorization",
                "Bearer $token"
            )
        }

        chain.proceed(requestBuilder.build())
    }

    // Logs request URLs and response status without exposing passwords or tokens.
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BASIC
    }

    // Configure the HTTP client.
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(authInterceptor)
        .addInterceptor(loggingInterceptor)
        .build()

    // Create the Retrofit instance.
    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    // Create the API instances.
    val authApi: AuthApi = retrofit.create(AuthApi::class.java)

    val eventApi: EventApi = retrofit.create(EventApi::class.java)

    val registrationApi: RegistrationApi =
        retrofit.create(RegistrationApi::class.java)
}

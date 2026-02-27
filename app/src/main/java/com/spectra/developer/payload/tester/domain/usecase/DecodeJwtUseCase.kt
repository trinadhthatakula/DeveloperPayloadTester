package com.spectra.developer.payload.tester.domain.usecase

import android.util.Base64
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory

data class JwtDecoded(
    val header: String,
    val payload: String
)

class DecodeJwtUseCase(private val formatJsonUseCase: FormatJsonUseCase) {
    
    operator fun invoke(token: String): Result<JwtDecoded> {
        return try {
            val parts = token.split(".")
            if (parts.size < 2) {
                return Result.failure(Exception("Invalid JWT: Must have at least Header and Payload"))
            }

            val header = decodeBase64(parts[0])
            val payload = decodeBase64(parts[1])

            val formattedHeader = formatJsonUseCase(header).getOrDefault(header)
            val formattedPayload = formatJsonUseCase(payload).getOrDefault(payload)

            Result.success(JwtDecoded(formattedHeader, formattedPayload))
        } catch (e: Exception) {
            Result.failure(Exception("JWT Decode failed: ${e.message}"))
        }
    }

    private fun decodeBase64(input: String): String {
        val decodedBytes = Base64.decode(input, Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING)
        return String(decodedBytes, Charsets.UTF_8)
    }
}

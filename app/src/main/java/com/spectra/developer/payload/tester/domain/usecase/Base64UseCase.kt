package com.spectra.developer.payload.tester.domain.usecase

import android.util.Base64
import java.nio.charset.Charset

class Base64UseCase {
    fun encode(input: String): String {
        return Base64.encodeToString(input.toByteArray(Charset.forName("UTF-8")), Base64.NO_WRAP)
    }

    fun decode(input: String): Result<String> {
        return try {
            val decodedBytes = Base64.decode(input, Base64.DEFAULT)
            Result.success(String(decodedBytes, Charset.forName("UTF-8")))
        } catch (e: Exception) {
            Result.failure(Exception("Invalid Base64 string: ${e.message}"))
        }
    }
}

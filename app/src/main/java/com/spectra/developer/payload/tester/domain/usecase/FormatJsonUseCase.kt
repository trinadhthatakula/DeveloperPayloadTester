package com.spectra.developer.payload.tester.domain.usecase

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory

class FormatJsonUseCase {
    private val moshi = Moshi.Builder()
        .addLast(KotlinJsonAdapterFactory())
        .build()

    operator fun invoke(input: String): Result<String> {
        return try {
            if (input.isBlank()) return Result.failure(Exception("Input is empty"))
            
            val adapter = moshi.adapter(Any::class.java).indent("    ")
            val jsonObject = adapter.fromJson(input)
            val formattedJson = adapter.toJson(jsonObject)
            Result.success(formattedJson)
        } catch (e: Exception) {
            Result.failure(Exception("Invalid JSON: ${e.message}"))
        }
    }
}

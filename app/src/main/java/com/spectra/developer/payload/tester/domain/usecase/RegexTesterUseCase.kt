package com.spectra.developer.payload.tester.domain.usecase

data class RegexMatch(
    val value: String,
    val range: IntRange,
    val groups: List<String>
)

data class RegexResult(
    val matches: List<RegexMatch>,
    val error: String? = null
)

class RegexTesterUseCase {
    operator fun invoke(pattern: String, input: String): RegexResult {
        if (pattern.isEmpty()) return RegexResult(emptyList())
        return try {
            val regex = Regex(pattern)
            val matches = regex.findAll(input).map { matchResult ->
                RegexMatch(
                    value = matchResult.value,
                    range = matchResult.range,
                    groups = matchResult.groupValues
                )
            }.toList()
            RegexResult(matches)
        } catch (e: Exception) {
            RegexResult(emptyList(), e.message)
        }
    }
}

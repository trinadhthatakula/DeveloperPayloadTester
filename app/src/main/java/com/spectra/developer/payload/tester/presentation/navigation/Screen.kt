package com.spectra.developer.payload.tester.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Security
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object JsonFormatter : Screen("json_formatter", "JSON", Icons.Rounded.Description)
    object JwtDecoder : Screen("jwt_decoder", "JWT", Icons.Rounded.Security)
    object Base64Converter : Screen("base64_converter", "Base64", Icons.Rounded.Code)
    object RegexTester : Screen("regex_tester", "Regex", Icons.Rounded.Search)
}

val bottomNavItems = listOf(
    Screen.JsonFormatter,
    Screen.JwtDecoder,
    Screen.Base64Converter,
    Screen.RegexTester
)

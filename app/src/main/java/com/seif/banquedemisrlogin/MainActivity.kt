package com.seif.banquedemisrlogin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import com.seif.banquedemisrlogin.ui.theme.BanqueMisrLoginTheme
import java.util.Locale

class MainActivity : ComponentActivity() {
    private val languageViewModel: LanguageViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BanqueMisrLoginTheme {
                val currentLanguage = languageViewModel.currentLang.value

                var recompositionKey by remember { mutableStateOf(0) }

                val layoutDirection = if (currentLanguage == "ar") LayoutDirection.Rtl else LayoutDirection.Ltr

                UpdateLocale(currentLanguage) {
                    recompositionKey++
                }

                AnimatedContent(
                    targetState = recompositionKey,
                    transitionSpec = {
                        fadeIn() togetherWith fadeOut()
                    },
                    label = "LanguageAnimation"
                ) {  _ ->
                    CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
                        Scaffold(
                            containerColor = MaterialTheme.colorScheme.background
                        ) { innerPadding ->
                            LoginScreen(
                                modifier = Modifier.padding(innerPadding),
                                viewModel = languageViewModel
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun UpdateLocale(language: String, onLocaleChanged: () -> Unit) {
    val context = LocalContext.current
    LaunchedEffect(language) {
        val locale = Locale(language)
        Locale.setDefault(locale)
        val resources = context.resources
        val configuration = resources.configuration
        configuration.setLocale(locale)
        configuration.setLayoutDirection(locale)
        @Suppress("DEPRECATION")
        resources.updateConfiguration(configuration, resources.displayMetrics)
        onLocaleChanged()
    }
}

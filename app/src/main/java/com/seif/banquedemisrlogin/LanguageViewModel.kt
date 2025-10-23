package com.seif.banquedemisrlogin

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import java.util.Locale

class LanguageViewModel : ViewModel() {

    private val _currentLang = mutableStateOf(Locale.getDefault().language)
    val currentLang: State<String> = _currentLang

    private val _username = mutableStateOf("")
    val username: State<String> = _username

    private val _password = mutableStateOf("")
    val password: State<String> = _password

    fun onLanguageChange() {
        _currentLang.value = if (_currentLang.value == "ar") "en" else "ar"
    }

    fun onUsernameChange(newUsername: String) {
        _username.value = newUsername
    }

    fun onPasswordChange(newPassword: String) {
        _password.value = newPassword
    }
}

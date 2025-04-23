package com.example.manga.presentation.auth


import android.content.SharedPreferences
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.manga.domain.model.User
import com.example.manga.domain.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(
    private val authRepository: AuthRepository,
    private val prefs: SharedPreferences
) : ViewModel() {

    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState

    fun login(email: String, password: String) {
        viewModelScope.launch {
            val user = authRepository.getUserByEmail(email)
            if (user == null) {
                val newUser = User(email, password)
                authRepository.insertUser(newUser)
                prefs.edit().putString("user_email", email).apply()
                _authState.value = AuthState.Success
            } else if (user.password == password) {
                prefs.edit().putString("user_email", email).apply()
                _authState.value = AuthState.Success
            } else {
                _authState.value = AuthState.Error("Incorrect Password")
            }
        }
    }

    fun isUserLoggedIn(): Boolean {
        return prefs.getString("user_email", null) != null
    }
}


sealed class AuthState {
    object Idle : AuthState()
    object Success : AuthState()
    data class Error(val message: String) : AuthState()
}

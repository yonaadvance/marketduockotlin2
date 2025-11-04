package com.example.marketduoc.viewmodel

import android.util.Log
import android.util.Patterns // Para validar formato email
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    // Estados para email, contraseña y mensaje de error
    private val _email = MutableStateFlow("")
    val email = _email.asStateFlow()

    private val _password = MutableStateFlow("")
    val password = _password.asStateFlow()

    private val _errorMensaje = MutableStateFlow<String?>(null)
    val errorMensaje = _errorMensaje.asStateFlow()

    // Funciones para actualizar estado desde la UI
    fun onEmailChange(email: String) {
        _email.value = email
        if (_errorMensaje.value != null) _errorMensaje.value = null // Limpia error al escribir
    }

    fun onPasswordChange(password: String) {
        _password.value = password
        if (_errorMensaje.value != null) _errorMensaje.value = null // Limpia error al escribir
    }

    // Lógica principal de inicio de sesión
    fun onLoginClick(onLoginExitoso: () -> Unit) {
        viewModelScope.launch {
            val emailActual = _email.value
            val passwordActual = _password.value

            _errorMensaje.value = null // Limpia errores previos

            // --- VALIDACIONES ---
            if (emailActual.isBlank() || !Patterns.EMAIL_ADDRESS.matcher(emailActual).matches()) {
                _errorMensaje.value = "Error: Formato de email inválido o vacío."
                Log.w("LoginViewModel", _errorMensaje.value!!)
                return@launch
            }
            // No validamos dominio @duocuc.cl aquí, solo en registro.
            if (passwordActual.isBlank()) { // Solo verificamos que no esté vacía
                _errorMensaje.value = "Error: La contraseña no puede estar vacía."
                Log.w("LoginViewModel", _errorMensaje.value!!)
                return@launch
            }
            // --- FIN VALIDACIONES ---

            try {
                // --- ¡Magia de Firebase para INICIAR SESIÓN! ---
                auth.signInWithEmailAndPassword(emailActual, passwordActual)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            Log.d("LoginViewModel", "Inicio de sesión exitoso")
                            onLoginExitoso() // Navega a Home
                        } else {
                            // --- Manejo de Errores Específicos de Login ---
                            val errorFirebase = when (task.exception) {
                                is FirebaseAuthInvalidUserException -> "Error: El email no está registrado."
                                is FirebaseAuthInvalidCredentialsException -> "Error: La contraseña es incorrecta."
                                else -> "Error desconocido al iniciar sesión: ${task.exception?.message}"
                            }
                            _errorMensaje.value = errorFirebase
                            Log.w("LoginViewModel", errorFirebase, task.exception)
                            // --- Fin Manejo Errores ---
                        }
                    }
            } catch (e: Exception) {
                _errorMensaje.value = "Excepción inesperada: ${e.message}"
                Log.e("LoginViewModel", _errorMensaje.value!!, e)
            }
        }
    }
}


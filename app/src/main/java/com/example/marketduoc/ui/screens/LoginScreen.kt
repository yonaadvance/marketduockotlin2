package com.example.marketduoc.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState // <-- Importado
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel // <-- Importado
import com.example.marketduoc.ui.theme.MarketDuocTheme
import com.example.marketduoc.viewmodel.LoginViewModel // <-- Importado

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    viewModel: LoginViewModel = viewModel(), // <-- 1. Inyectamos el ViewModel
    onLoginExitoso: () -> Unit,
    onNavigateToRegistro: () -> Unit
) {

    // --- 2. Leemos el estado REAL del ViewModel ---
    val email by viewModel.email.collectAsState()
    val password by viewModel.password.collectAsState()
    val errorMensaje by viewModel.errorMensaje.collectAsState()
    // --- Fin Estados ---

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(text = "Iniciar Sesión", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { viewModel.onEmailChange(it) }, // <-- 3. Llamamos al ViewModel
            label = { Text("Email @duocuc.cl") },
            modifier = Modifier.fillMaxWidth(),
            isError = errorMensaje?.contains("email", ignoreCase = true) == true
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { viewModel.onPasswordChange(it) }, // <-- 3. Llamamos al ViewModel
            label = { Text("Contraseña") },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier.fillMaxWidth(),
            isError = errorMensaje?.contains("contraseña", ignoreCase = true) == true ||
                    errorMensaje?.contains("incorrecta", ignoreCase = true) == true // Marca error si la pass es incorrecta
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (errorMensaje != null) {
            Text(
                text = errorMensaje!!, // Usamos !! porque ya comprobamos que no es null
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

        Button(
            onClick = { viewModel.onLoginClick(onLoginExitoso = onLoginExitoso) }, // <-- 4. Llamamos a la lógica de login
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Ingresar")
        }

        Spacer(modifier = Modifier.height(8.dp))

        TextButton(onClick = onNavigateToRegistro) {
            Text("¿No tienes cuenta? Regístrate")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    // Para la preview, creamos una instancia Falsa si es necesario o dejamos vacío
    // Si necesitas ver errores en la preview, tendrías que pasar un ViewModel de prueba.
    MarketDuocTheme {
        LoginScreen(onLoginExitoso = {}, onNavigateToRegistro = {})
    }
}


package com.example.juegosdemesa

import android.Manifest
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.remember
import com.example.juegosdemesa.ui.GameMasterApp

class MainActivity : ComponentActivity() {

    // 🧩 Sistema de permisos moderno (Android 11–15)
    private val permissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val allGranted = permissions.values.all { it }
        if (!allGranted) {
            // 🔔 Podés mostrar un diálogo o snackbar avisando al usuario
            // que necesita los permisos para conectar dispositivos.
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 📱 Solicitar permisos antes de mostrar la interfaz
        requestRequiredPermissions()

        // 🎨 Contenido principal de la app
        setContent {
            val snackbarHostState = remember { SnackbarHostState() }

            Scaffold(
                snackbarHost = { SnackbarHost(snackbarHostState) }
            ) { innerPadding ->
                // ✅ Pasamos el padding para respetar barras del sistema
                GameMasterApp(modifier = androidx.compose.ui.Modifier.padding(innerPadding))
            }
        }
    }

    // =============================================================
    // 🔐 Solicitud de permisos de red, Wi-Fi y Bluetooth
    // =============================================================
    private fun requestRequiredPermissions() {
        val permissions = mutableListOf<String>()

        // 📡 Ubicación (requerida por conexiones Wi-Fi direct/Bluetooth)
        permissions.add(Manifest.permission.ACCESS_FINE_LOCATION)
        permissions.add(Manifest.permission.ACCESS_COARSE_LOCATION)

        // 🌐 Estado y cambio de Wi-Fi
        permissions.add(Manifest.permission.ACCESS_WIFI_STATE)
        permissions.add(Manifest.permission.CHANGE_WIFI_STATE)

        // 🧲 Bluetooth (Android 12+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            permissions.add(Manifest.permission.BLUETOOTH_SCAN)
            permissions.add(Manifest.permission.BLUETOOTH_CONNECT)
        }

        // 📶 Nearby Wi-Fi (Android 13+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permissions.add(Manifest.permission.NEARBY_WIFI_DEVICES)
        }

        // 🚀 Lanzar solicitud
        permissionLauncher.launch(permissions.toTypedArray())
    }
}

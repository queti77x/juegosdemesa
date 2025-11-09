package com.example.juegosdemesa.features.trivia.sync

import android.content.Context
import android.util.Log
import com.google.android.gms.nearby.Nearby
import com.google.android.gms.nearby.connection.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/**
 * TriviaCommunicator
 * Maneja la comunicación entre el anfitrión y los equipos mediante Nearby Connections.
 * Soporta mensajes de texto simples (QUESTION, ANSWER, RESULT, BUZZ, etc.)
 */
class TriviaCommunicator(private val context: Context) {

    private val connectionsClient = Nearby.getConnectionsClient(context)

    private val SERVICE_ID = "com.example.juegosdemesa.trivia"
    private val STRATEGY = Strategy.P2P_STAR

    private val _connectedEndpoints = MutableStateFlow<List<String>>(emptyList())
    val connectedEndpoints: StateFlow<List<String>> = _connectedEndpoints

    private val _incomingMessages = MutableStateFlow<String?>(null)
    val incomingMessages: StateFlow<String?> = _incomingMessages

    private var isAdvertising = false
    private var isDiscovering = false
    private var role: Role = Role.NONE

    enum class Role { HOST, CLIENT, NONE }

    // ============================================================
    // 🔹 HOST: Inicia sesión
    // ============================================================

    fun startAdvertising(hostName: String) {
        stopAll()
        role = Role.HOST

        val options = AdvertisingOptions.Builder()
            .setStrategy(STRATEGY)
            .build()

        connectionsClient.startAdvertising(
            hostName,
            SERVICE_ID,
            connectionLifecycleCallback,
            options
        ).addOnSuccessListener {
            isAdvertising = true
            Log.d("TriviaComm", "📡 Anfitrión activo. Esperando equipos...")
        }.addOnFailureListener { e ->
            Log.e("TriviaComm", "❌ Error al iniciar advertising", e)
        }
    }

    // ============================================================
    // 🔹 CLIENTE: Busca anfitriones
    // ============================================================

    fun startDiscovery(clientName: String) {
        stopAll()
        role = Role.CLIENT

        val options = DiscoveryOptions.Builder()
            .setStrategy(STRATEGY)
            .build()

        connectionsClient.startDiscovery(
            SERVICE_ID,
            object : EndpointDiscoveryCallback() {
                override fun onEndpointFound(endpointId: String, info: DiscoveredEndpointInfo) {
                    Log.d("TriviaComm", "🔍 Host encontrado: ${info.endpointName}, conectando...")
                    connectionsClient.requestConnection(clientName, endpointId, connectionLifecycleCallback)
                }

                override fun onEndpointLost(endpointId: String) {
                    Log.d("TriviaComm", "ℹ️ Host perdido: $endpointId")
                }
            },
            options
        ).addOnSuccessListener {
            isDiscovering = true
            Log.d("TriviaComm", "🔎 Buscando anfitriones...")
        }.addOnFailureListener { e ->
            Log.e("TriviaComm", "❌ Error al iniciar discovery", e)
        }
    }

    // ============================================================
    // 🔹 ENVÍO DE MENSAJES
    // ============================================================

    /** Envía un mensaje a un endpoint específico. */
    fun sendMessageTo(endpointId: String, message: String) {
        try {
            val payload = Payload.fromBytes(message.toByteArray())
            connectionsClient.sendPayload(endpointId, payload)
            Log.d("TriviaComm", "📤 Enviado a $endpointId → $message")
        } catch (e: Exception) {
            Log.e("TriviaComm", "❌ Error enviando mensaje a $endpointId", e)
        }
    }

    /** Envía un mensaje a todos los endpoints conectados. */
    fun broadcastMessage(message: String) {
        _connectedEndpoints.value.forEach { id -> sendMessageTo(id, message) }
    }

    /** Alias para compatibilidad con código previo. */
    fun sendMessage(message: String) = broadcastMessage(message)

    // ============================================================
    // 🔹 DESCONECTAR / LIMPIAR
    // ============================================================

    fun stopAll() {
        try {
            connectionsClient.stopAllEndpoints()
            connectionsClient.stopAdvertising()
            connectionsClient.stopDiscovery()
        } catch (e: Exception) {
            Log.e("TriviaComm", "⚠️ Error al detener Nearby Connections", e)
        }

        _connectedEndpoints.value = emptyList()
        isAdvertising = false
        isDiscovering = false
        role = Role.NONE
        Log.d("TriviaComm", "🛑 Conexiones detenidas y limpiadas.")
    }

    // ============================================================
    // 🔹 CALLBACKS INTERNOS
    // ============================================================

    private val connectionLifecycleCallback = object : ConnectionLifecycleCallback() {
        override fun onConnectionInitiated(endpointId: String, connectionInfo: ConnectionInfo) {
            Log.d("TriviaComm", "🤝 Conexión iniciada con ${connectionInfo.endpointName}")
            connectionsClient.acceptConnection(endpointId, payloadCallback)
        }

        override fun onConnectionResult(endpointId: String, result: ConnectionResolution) {
            if (result.status.statusCode == ConnectionsStatusCodes.STATUS_OK) {
                _connectedEndpoints.value = _connectedEndpoints.value + endpointId
                Log.d("TriviaComm", "✅ Conectado con $endpointId")
                if (role == Role.HOST) {
                    _incomingMessages.value = "TEAM_CONNECTED:$endpointId"
                }
            } else {
                Log.e("TriviaComm", "❌ Fallo al conectar con $endpointId: ${result.status.statusMessage}")
            }
        }

        override fun onDisconnected(endpointId: String) {
            _connectedEndpoints.value = _connectedEndpoints.value - endpointId
            Log.d("TriviaComm", "🔌 Desconectado de $endpointId")
            if (_connectedEndpoints.value.isEmpty()) {
                _incomingMessages.value = "ALL_DISCONNECTED"
            }
        }
    }

    private val payloadCallback = object : PayloadCallback() {
        override fun onPayloadReceived(endpointId: String, payload: Payload) {
            try {
                payload.asBytes()?.let {
                    val msg = String(it)
                    _incomingMessages.value = msg
                    Log.d("TriviaComm", "📥 [$endpointId] $msg")
                }
            } catch (e: Exception) {
                Log.e("TriviaComm", "❌ Error procesando payload de $endpointId", e)
            }
        }

        override fun onPayloadTransferUpdate(endpointId: String, update: PayloadTransferUpdate) {
            if (update.status == PayloadTransferUpdate.Status.FAILURE) {
                Log.e("TriviaComm", "⚠️ Fallo en la transferencia con $endpointId")
            }
        }
    }
}

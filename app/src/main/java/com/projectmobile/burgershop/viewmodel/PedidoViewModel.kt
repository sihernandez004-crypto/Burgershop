package com.projectmobile.burgershop.viewmodel

import androidx.lifecycle.ViewModel
import com.projectmobile.burgershop.model.Paso
import com.projectmobile.burgershop.model.PedidoUiState
import com.projectmobile.burgershop.model.Relleno
import com.projectmobile.burgershop.model.Topping
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import com.projectmobile.burgershop.model.Tipo

class PedidoViewModel : ViewModel() {
    private val _uiState =
        MutableStateFlow(
            PedidoUiState()
        )
    val uiState: StateFlow<PedidoUiState> =
        _uiState.asStateFlow()

    fun seleccionarTipo(tipo: Tipo) {
        _uiState.update {
            it.copy(
                tipo = tipo
            )
        }
    }

    fun seleccionarRelleno(
        relleno: Relleno
    ) {
        _uiState.update {
            it.copy(
                complementos = relleno
            )
        }
    }

    fun alternarTopping(
        topping: Topping
    ) {
        _uiState.update { estado ->
            val actuales =
                estado.extras

            val nuevos =
                when {
                    topping == Topping.NO_ADICIONALES -> {
                        setOf(
                            Topping.NO_ADICIONALES
                        )
                    }

                    topping in actuales -> {
                        actuales - topping
                    } else -> {
                        (actuales - Topping.NO_ADICIONALES) + topping
                    }
                }
            estado.copy(
                extras = nuevos
            )
        }
    }

    fun cambiarCantidad(
        nuevaCantidad: Int
    ) {
        _uiState.update {
            it.copy(
                cantidad =
                    nuevaCantidad.coerceIn(
                        1,
                        12
                    )
            )
        }
    }

    fun cambiarNombre(
        nombre: String
    ) {
        _uiState.update {
            it.copy(
                nombre = nombre
            )
        }
    }

    fun cambiarTelefono(
        telefono: String
    ) {
        _uiState.update {
            it.copy(
                telefono =
                    telefono
                        .filter(Char::isDigit)
                        .take(10)
            )
        }
    }

    fun cambiarCorreo(
        correo: String
    ) {
        _uiState.update {
            it.copy(
                correo = correo
            )
        }
    }

    fun confirmarPedido() {
        _uiState.update { estado ->

            if (
                estado.esValido(
                    paso = Paso.RESUMEN
                )
            ) {
                estado.copy(
                    enviada = true
                )
            } else {
                estado
            }
        }
    }

    fun reiniciar() {
        _uiState.value =
            PedidoUiState()
    }
}
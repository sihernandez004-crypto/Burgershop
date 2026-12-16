package com.projectmobile.burgershop.model

data class PedidoUiState(
    val tipo: Tipo? = null,
    val complementos: Relleno? = null,
    val extras: Set<Topping> = emptySet(),
    val cantidad: Int=1,
    val nombre: String = "",
    val telefono: String = "",
    val correo: String = "",
    val enviada: Boolean = false
) {
    val nombreValido: Boolean
        get() = nombre.trim().length >= 2

    val telefonoValido: Boolean
        get() =
            telefono.length == 10 &&
                    telefono.all { it.isDigit() }

    val correoValido: Boolean
        get() =
            Regex(
                "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
            ).matches(correo.trim())

    val clienteValido: Boolean
        get() =
            nombreValido &&
                    telefonoValido &&
                    correoValido

    val precioUnitario: Int
        get() =
            (tipo?.precio ?: 0) +
                    (complementos?.extra ?: 0) +
                    extras.sumOf { it.extra }

    val total: Int
        get() =
            precioUnitario * cantidad

    fun esValido(paso: Paso): Boolean {
        return when (paso) {
            Paso.TIPO ->
                tipo != null

            Paso.COMPLEMENTOS ->
                complementos != null

            Paso.EXTRAS ->
                extras.isNotEmpty()

            Paso.CANTIDAD ->
                cantidad in 1..12

            Paso.CLIENTE ->
                clienteValido

            Paso.RESUMEN ->
                tipo != null &&
                        complementos != null &&
                        extras.isNotEmpty() &&
                        cantidad in 1..12 &&
                        clienteValido

            Paso.EXITO ->
                enviada
        }

    }
}
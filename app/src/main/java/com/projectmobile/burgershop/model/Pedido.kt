package com.projectmobile.burgershop.model

enum class Tipo(
    val nombre: String,
    val precio: Int
) {
    CLASSIC (nombre = "Classic Burger", precio = 80),
    PREMIUM (nombre = "Premium Burger", precio = 90),
    CHICKEN (nombre = "Chicken Burger", precio =70)
}

enum class Topping(
    val nombre: String,
    val extra: Int
) {
    NO_ADICIONALES(nombre = "No adicionales", extra = 0),
    MANZANA(nombre = "Pay de manzana", extra = 25),
    SUNDAE(nombre = "Helado sundae", extra = 38),
    REFRESCO(nombre = "Refresco", extra = 25),
    AGUA(nombre = "Agua embotelada", extra = 20)
}


enum class Relleno(
    val nombre: String,
    val extra: Int
) {
    SIN_COMPLEMENTOS(nombre = "Sin complemento", extra = 0),
    PAPAS(nombre = "Papas a la francesa", extra = 25),
    GAJO(nombre = "Papas gajo", extra = 30),
    AROS(nombre = "Aros de cebolla", extra = 25)
}

enum class Paso(
    val ruta: String,
    val titulo: String
) {
    TIPO(ruta = "tipo", titulo = "Elige tu hamburguesa"),
    COMPLEMENTOS(ruta = "complementos", titulo = "Elige tu complemento"),
    EXTRAS(ruta = "extras", titulo = "Elige los extras"),
    CANTIDAD(ruta = "cantidad", titulo = "Indica la cantidad"),
    CLIENTE(ruta = "cliente", titulo = "Tus datos"),
    RESUMEN(ruta = "resumen", titulo = "Resumen de pedido"),
    EXITO(ruta = "exito", titulo = "¡Orden enviada!")
}
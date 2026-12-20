package com.projectmobile.burgershop

import android.Manifest
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.graphics.BitmapFactory
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.projectmobile.burgershop.model.PedidoUiState

object Notificaciones {

    private const val CANAL_ID = "pedidos_burgershop"

    fun crearCanal(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val canal = NotificationChannel(
                CANAL_ID,
                "Notificaciones de Burgershop",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Notificaciones de pedidos de Burgershop"
            }

            val manager = context.getSystemService(
                NotificationManager::class.java
            )
            manager.createNotificationChannel(canal)
        }
    }

    fun permitidas(context: Context): Boolean {
        if (!NotificationManagerCompat.from(context)
                .areNotificationsEnabled()
        ) return false

        return Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
                ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED
    }

    private fun plantilla(
        context: Context,
        titulo: String,
        mensaje: String
    ): NotificationCompat.Builder {
        return NotificationCompat.Builder(context, CANAL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(titulo)
            .setContentText(mensaje)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
    }

    private fun publicar(
        context: Context,
        id: Int,
        notificacion: Notification
    ) {
        if (!permitidas(context)) return

        try {
            NotificationManagerCompat.from(context)
                .notify(id, notificacion)
        } catch (_: SecurityException) {
            // El permiso puede haberse revocado.
        }
    }

    fun enviarBasica(context: Context) {
        val notificacion = plantilla(
            context,
            "¡Pedido registrado!",
            "Gracias por comprar en Burgershop."
        ).build()

        publicar(context, 101, notificacion)
    }

    fun enviarTextoLargo(
        context: Context,
        state: PedidoUiState
    ) {
        val detalles = """
            Hamburguesa: ${state.tipo?.nombre ?: "Sin seleccionar"}
            Complementos: ${state.complementos?.nombre ?: "Ninguno"}
            Extras: ${state.extras.joinToString { it.nombre }}
            Cantidad: ${state.cantidad}
            Total: $${state.total} MXN
            Cliente: ${state.nombre}
        """.trimIndent()

        val notificacion = plantilla(
            context,
            "Resumen de tu pedido",
            "Consulta los detalles de tu compra."
        )
            .setStyle(
                NotificationCompat.BigTextStyle()
                    .bigText(detalles)
            )
            .build()

        publicar(context, 102, notificacion)
    }

    fun enviarConImagen(context: Context) {
        val hamburguesa = BitmapFactory.decodeResource(
            context.resources,
            R.drawable.cupon
        ) ?: return

        val notificacion = plantilla(
            context,
            "¡Gracias por tu pedido!",
            "Burgershop agradece tu preferencia."
        )
            .setLargeIcon(hamburguesa)
            .setStyle(
                NotificationCompat.BigPictureStyle()
                    .bigPicture(hamburguesa)
            )
            .build()

        publicar(context, 103, notificacion)
    }

    fun limpiarNotificaciones(context: Context) {
        val manager = NotificationManagerCompat.from(context)
        manager.cancel(101)
        manager.cancel(102)
        manager.cancel(103)
    }
}

package com.projectmobile.burgershop.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import com.projectmobile.burgershop.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.projectmobile.burgershop.model.Paso
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import com.projectmobile.burgershop.model.PedidoUiState
import com.projectmobile.burgershop.model.Relleno
import com.projectmobile.burgershop.model.Tipo
import com.projectmobile.burgershop.model.Topping
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import com.projectmobile.burgershop.Notificaciones
import androidx.compose.foundation.shape.RoundedCornerShape

@Composable
@Preview(showBackground =true)
private fun PantallaPaso(
    paso: Paso = Paso.CANTIDAD,
    ilustracion: Int = R.drawable.cantidad,
    descripcion: String = "Descripción ejemplo",
    instrucciones: String = "Instrucciones de ejemplo",
    contenido: @Composable ColumnScope.() -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(state = rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 12.dp),

        verticalArrangement = Arrangement.spacedBy(12.dp)
    ){
        Text(
            text = "Paso ${paso.ordinal + 1} de 6",
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.labelLarge,
        )
        LinearProgressIndicator(
            progress = { (paso.ordinal +1) / 6f},
            modifier = Modifier.fillMaxWidth()
        )
        Image(
            painter = painterResource(id = ilustracion),
            contentDescription = descripcion,
            contentScale = ContentScale.Fit,
            modifier = Modifier.fillMaxWidth().height(180.dp)
        )
        Text(
            text = instrucciones,
            style = MaterialTheme.typography.bodyLarge
        )
        contenido()
        Spacer(modifier = Modifier.height(12.dp))

    }
}
@Preview(showBackground = true)
@Composable
private fun OpcionSimple(
    etiqueta: String = "mi opción",
    detalle: String = "mis detalles",
    seleccionada: Boolean = true,
    onClick: () -> Unit = {}
){
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        border = BorderStroke(
            width = if (seleccionada) 2.dp else 1.dp,
            color = if (seleccionada) MaterialTheme.colorScheme.primary
            else MaterialTheme.colorScheme.outlineVariant
        ),
        colors = CardDefaults.cardColors(
            containerColor = if (seleccionada) MaterialTheme.colorScheme.primaryContainer
            else MaterialTheme.colorScheme.surface
        )
    ){
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(selected = seleccionada, onClick = null)
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(etiqueta, fontWeight = FontWeight.SemiBold)
                Text(detalle, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SaborScreen(
    state: PedidoUiState = PedidoUiState (),
    onSeleccionar: (Tipo) -> Unit = {}
){
    PantallaPaso(
        paso = Paso.TIPO,
        ilustracion = R.drawable.hamburger,
        descripcion = "Hamburguesa clásica",
        instrucciones = "Elige una hamburguesa"
    ) {
        Tipo.entries.forEach { sabor ->
            OpcionSimple(
                etiqueta = sabor.nombre,
                detalle = "$${sabor.precio} MXN por pieza",
                seleccionada = state.tipo == sabor,
                onClick = { onSeleccionar(sabor) }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RellenoScreen(
    state: PedidoUiState = PedidoUiState(),
    onSeleccionar: (Relleno) -> Unit = {}
){
    PantallaPaso(
        paso = Paso.COMPLEMENTOS,
        ilustracion = R.drawable.papitas,
        descripcion = "Papas gajo y aros de cebolla",
        instrucciones = "Elige un complemento. También puedes indicar que lo prefieres sin complemento."
    ) {
        Relleno.entries.forEach { relleno ->
            OpcionSimple(
                etiqueta = relleno.nombre,
                detalle = if (relleno.extra == 0) "Sin costo adicional" else "+$${relleno.extra} MXN",
                seleccionada = state.complementos == relleno,
                onClick = { onSeleccionar(relleno) }
            )
        }
    }

}
@Preview(showBackground = true)
@Composable
fun ToppingScreen(
    state: PedidoUiState = PedidoUiState(),
    onAlternar: (Topping) -> Unit = {},
){
    PantallaPaso(
        paso = Paso.EXTRAS,
        ilustracion = R.drawable.extras,
        descripcion = "Refresco, agua y helado",
        instrucciones = "Puedes elegir varios adicionales. <<Sin extras>> es una opción exclusiva."
    ){
        Topping.entries.forEach { topping ->
            val seleccionado = topping in state.extras
            Card(
                onClick = {onAlternar(topping)},
                modifier = Modifier.fillMaxWidth(),
                border = BorderStroke(
                    width = if (seleccionado) 2.dp else 1.dp,
                    color = if (seleccionado) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.outlineVariant
                ),
                colors = CardDefaults.cardColors(
                    containerColor = if (seleccionado) MaterialTheme.colorScheme.primaryContainer
                    else MaterialTheme.colorScheme.surface
                )
            ){
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Checkbox(checked = seleccionado, onCheckedChange = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(topping.nombre, modifier = Modifier.weight (1f))
                    Text(if (topping.extra == 0) "$0" else "+$${topping.extra}")
                }
            }
        }
        if (state.extras.isEmpty()) {
            Text(
                text = "Selecciona al menos una opción para continuar.",
                color = MaterialTheme.colorScheme.error)
        }
    }
}
@Preview (showBackground = true)
@Composable
fun CantidadScreen(
    state: PedidoUiState = PedidoUiState (),
    onCantidadChange: (Int) -> Unit = {}
) {
    PantallaPaso(
        paso = Paso.CANTIDAD,
        ilustracion = R.drawable.cantidad,
        descripcion = "Combo y control para modificar la cantidad",
        instrucciones = "Indica cuántas hamburguesas iguales deseas pedir (entre 1 y 10)."
    ) {
        Row (
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(
                onClick = { onCantidadChange(state.cantidad -1) },
                enabled = state.cantidad <1
            ) {Text("-", style = MaterialTheme.typography.headlineSmall)}

            Text (
                text = state.cantidad.toString(),
                style = MaterialTheme.typography.displayMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.width(96.dp)
            )
            Button(
                onClick = { onCantidadChange(state.cantidad + 1) },
                enabled = state.cantidad < 10
            ) { Text("+", style = MaterialTheme.typography.headlineSmall)}
        }
        Text(
            "Subtotal: $${state.total} MXN",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleMedium
        )
    }
}
@Preview(showBackground = true)
@Composable
fun ClienteScreen(
    state: PedidoUiState = PedidoUiState (),
    onNombreChange: (String) -> Unit = {},
    onTelefonoChange: (String) -> Unit = {},
    onCorreoChange: (String) -> Unit = {}
){
    PantallaPaso(
        paso = Paso.CLIENTE,
        ilustracion = R.drawable.cliente,
        descripcion = "Formulario de nombre, teléfono y correo para comprar hamburguesas",
        instrucciones = "Ingresa tus datos para preparar la orden. El botón Siguiente se activará después"
    ) {
        OutlinedTextField(
            value = state.nombre,
            onValueChange = onNombreChange,
            label = { Text("Nombre del cliente") },
            singleLine = true,
            isError = state.nombre.isNotBlank() && !state.nombreValido,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next
            ),
            modifier = Modifier.fillMaxWidth(),
            supportingText = { Text("Mínimo 2 caracteres") }
        )
        OutlinedTextField(
            value = state.telefono,
            onValueChange = onTelefonoChange,
            label = { Text("Telefono") },
            placeholder = { Text("10 dígitos") },
            singleLine = true,
            isError = state.telefono.isNotBlank() && !state.telefonoValido,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Phone,
                imeAction = ImeAction.Next
            ),
            modifier = Modifier.fillMaxWidth(),
            supportingText = { Text("Solo números; 10 dígitos") }
        )
        OutlinedTextField(
            value = state.correo,
            onValueChange = onCorreoChange,
            label = { Text("Correo electrónico") },
            singleLine = true,
            isError = state.correo.isNotBlank() && !state.correoValido,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Done
            ),
            modifier = Modifier.fillMaxWidth(),
            supportingText = { Text("Ingresa una dirección de correo válida") }
        )
    }
}
@Preview(showBackground = true)
@Composable
private fun LineaResumen (etiqueta:String = "Mi etiqueta", valor: String = "Mi valor") {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(etiqueta, style = MaterialTheme.typography.bodyMedium)
        Text(valor, fontWeight = FontWeight.SemiBold, textAlign = TextAlign.End)
    }
}

@Preview(showBackground = true)
@Composable
fun ResumenScreen(state:PedidoUiState = PedidoUiState()) {
    PantallaPaso(
        paso = Paso.RESUMEN,
        ilustracion = R.drawable.resumen,
        descripcion = "Tarjeta de resumen de una orden de hamburguesas",
        instrucciones = "Revisa tu pedido.Usa Atrás para corregir o Enviar orden para final"
    ) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(all =16.dp),
                verticalArrangement = Arrangement.spacedBy (12.dp)
            ) {
                LineaResumen(etiqueta = "Hamburguesa", valor = state.tipo?.nombre ?: "No elegido")
                LineaResumen(etiqueta = "Complementos", valor = state.complementos?.nombre ?: "No elegido")
                LineaResumen(etiqueta = "Adicionales", valor = state.extras.joinToString { it.nombre})
                LineaResumen(etiqueta = "Cantidad", valor = state.cantidad.toString())
                LineaResumen(etiqueta = "Precio Unitario", valor = "$${state.precioUnitario} MXN")
                HorizontalDivider ()
                LineaResumen(etiqueta = "TOTAL",valor = "$${state.total} MXN")
                LineaResumen(etiqueta = "Cliente", valor = state.nombre.trim())
                LineaResumen(etiqueta = "Teléfono", valor = state.telefono)
                LineaResumen(etiqueta = "Correo", valor = state.correo.trim())

            }
        }
        Text(
            "Actividad didáctica: no se hará ningún pago ni se enviarán datos a una tienda real",
            style = MaterialTheme.typography.bodySmall
        )
    }
}
@Preview(showBackground = true)
@Composable
fun ExitoScreen(state: PedidoUiState = PedidoUiState (), onNuevoPedido: () -> Unit = {}
) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(state = rememberScrollState()).padding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
       /* Image(
            painter = painterResource(id = R.drawable.muffin_exito),
            contentDescription = "Muffin acompañado de un símbolo de confirmación",
            modifier = Modifier.fillMaxWidth().height(245.dp),
            contentScale = ContentScale.Fit
        )*/

        val composition by rememberLottieComposition(
            LottieCompositionSpec.RawRes (R.raw.check)
        )

        val progress by animateLottieCompositionAsState(
            composition = composition,
            iterations = LottieConstants.IterateForever
        )
        LottieAnimation(
            composition = composition,
            progress = {progress},
            modifier= Modifier.fillMaxWidth().height(250.dp)
        )

        Spacer(Modifier.height(16.dp))
        Text(
            "Orden enviada",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(10.dp))
        Text(
            "¡Gracias, ${state.nombre.trim()}! Tu pedido de ${state.cantidad} hamburguesas fue registrado exitosamente",
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(10.dp))
        Text("Total simulado: $${state.total} MXN", fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(24.dp))

        BotonesNotificaciones(
            state = state,
            onNuevoPedido = onNuevoPedido
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )


    }
}

@Composable
fun BotonesNotificaciones(
    state: PedidoUiState,
    onNuevoPedido: () -> Unit
) {

    val context = LocalContext.current

    var accionPendiente by remember {
        mutableStateOf<(() -> Unit)?>(null)
    }

    val permisoLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { concedido ->
        if (concedido) {
            accionPendiente?.invoke()
        }
        accionPendiente = null
    }

    fun ejecutarNotificacion(accion: () -> Unit) {

        val necesitaPermiso =
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                    ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.POST_NOTIFICATIONS
                    ) != PackageManager.PERMISSION_GRANTED

        if (necesitaPermiso) {
            accionPendiente = accion

            permisoLauncher.launch(
                Manifest.permission.POST_NOTIFICATIONS
            )
        } else {
            accion()
        }
    }

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Tu pedido se encuentra en proceso",
                style = MaterialTheme.typography.titleMedium
            )


            Button(
                    onClick = {
                        ejecutarNotificacion {
                            Notificaciones.enviarTextoLargo(context, state)
                        }
                    },
                    modifier = Modifier
                        .width(210.dp)
                        .height(48.dp)
                ) {
                    Text("Recibir ticket")
                }

            Button(
                onClick = {
                    ejecutarNotificacion {
                        Notificaciones.enviarConImagen(context)
                    }
                },
                modifier = Modifier
                    .width(210.dp)
                    .height(48.dp)
            ) {
                Text("Recibe una sorpresa")
            }

            Button(
                onClick = onNuevoPedido,
                modifier = Modifier
                    .width(210.dp)
                    .height(48.dp)
            ) {
                Text("Nuevo pedido")
            }

            OutlinedButton(
                onClick = {
                    Notificaciones.limpiarNotificaciones(context)
                },
                modifier = Modifier
                    .width(210.dp)
                    .height(48.dp)
            ) {
                Text("Clear")
            }
        }
    }



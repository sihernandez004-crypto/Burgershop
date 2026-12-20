package com.projectmobile.burgershop.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.projectmobile.burgershop.R

// Modelo de cada pantalla
private data class PaginaOnboarding(
    val imagen: Int,
    val titulo: String,
    val descripcion: String
)

// Contenido de las tres pantallas
private val paginasOnboarding = listOf(
    PaginaOnboarding(
        imagen = R.drawable.intro1burger,
        titulo = "¡Bienvenido a Burgershop!",
        descripcion = "Conoce nuestras hamburguesas y personaliza tu pedido."
    ),
    PaginaOnboarding(
        imagen = R.drawable.intro2burger,
        titulo = "Arma tu pedido",
        descripcion = "Elige complementos, extras y la cantidad que deseas."
    ),
    PaginaOnboarding(
        imagen = R.drawable.intro3burger,
        titulo = "Una sucursal cerca de ti",
        descripcion = "Recibe tu pedido y disfruta."
    )
)

@Composable
fun OnboardingScreen(
    onTerminar: () -> Unit
) {

    val pagerState = rememberPagerState(
        pageCount = { paginasOnboarding.size }
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "BURGERSHOP",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Desliza para conocer nuestra aplicación",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center
        )

        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) { indice ->

            val pagina = paginasOnboarding[indice]

            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Image(
                    painter = painterResource(id = pagina.imagen),
                    contentDescription = pagina.titulo,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp),
                    contentScale = ContentScale.Fit
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = pagina.titulo,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = pagina.descripcion,
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center
                )
            }
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            repeat(paginasOnboarding.size) { indice ->

                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .background(
                            color = if (indice == pagerState.currentPage)
                                MaterialTheme.colorScheme.primary
                            else
                                MaterialTheme.colorScheme.outlineVariant,
                            shape = CircleShape
                        )
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (pagerState.currentPage == paginasOnboarding.lastIndex) {

            Button(
                onClick = onTerminar,
                modifier = Modifier
                    .width(210.dp)
                    .height(48.dp)
            ) {
                Text("Comenzar pedido")
            }

        } else {

            Text(
                text = "Página ${pagerState.currentPage + 1} de ${paginasOnboarding.size}",
                style = MaterialTheme.typography.bodyMedium
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

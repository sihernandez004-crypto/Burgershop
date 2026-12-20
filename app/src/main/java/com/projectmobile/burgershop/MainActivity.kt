package com.projectmobile.burgershop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.projectmobile.burgershop.ui.BurgerShopApp
import com.projectmobile.burgershop.ui.screens.OnboardingScreen
import com.projectmobile.burgershop.ui.theme.BurgershopTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        // Conservamos el canal de notificaciones
        Notificaciones.crearCanal(this)

        // Preferencias para recordar si se completó el onboarding
        val preferencias = getSharedPreferences(
            "burgershop_preferencias",
            MODE_PRIVATE
        )

        setContent {

            var onboardingCompletado by rememberSaveable {
                mutableStateOf(
                    preferencias.getBoolean(
                        "onboarding_completado",
                        false
                    )
                )
            }

            BurgershopTheme {

                if (!onboardingCompletado) {

                    OnboardingScreen(
                        onTerminar = {

                            preferencias.edit()
                                .putBoolean(
                                    "onboarding_completado",
                                    true
                                )
                                .apply()

                            onboardingCompletado = true
                        }
                    )

                } else {

                    BurgerShopApp()
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BurgershopTheme {
        Greeting("Android")
    }
}
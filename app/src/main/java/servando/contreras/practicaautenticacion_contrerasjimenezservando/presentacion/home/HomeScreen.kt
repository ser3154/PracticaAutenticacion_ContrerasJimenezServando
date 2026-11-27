package servando.contreras.practicaautenticacion_contrerasjimenezservando.presentacion.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.unit.sp
import servando.contreras.practicaautenticacion_contrerasjimenezservando.ui.theme.Black


@Composable
fun HomeScreen(email: String, onLogout: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Black),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("¡Sesión iniciada!", color = White, fontSize = 28.sp)
        Text(email, color = White, fontSize = 18.sp)
        Button(onClick = onLogout) {
            Text("Cerrar sesión")
        }
    }
}
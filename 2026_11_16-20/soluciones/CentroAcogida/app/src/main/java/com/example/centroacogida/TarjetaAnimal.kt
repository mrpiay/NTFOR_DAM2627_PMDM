package com.example.centroacogida

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.runtime.getValue
import androidx.compose.ui.draw.alpha
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.platform.LocalContext
import com.example.centroacogida.ui.theme.CentroAcogidaTheme

// TarjetaAnimal.kt
@Composable
fun TarjetaAnimal(
    animal: Animal,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = MaterialTheme.shapes.medium
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // LocalContext.current: el Context de Android (la actividad) en la que se dibuja esta pantalla.
            // Una función @Composable no lo recibe como parámetro; se lo pide a Compose así.
            // cargarFoto lo necesita para saber dónde está la carpeta privada de la app (context.filesDir).
            val context = LocalContext.current
            // La foto hecha con la cámara, si el animal tiene; si no, su imagen de siempre.
            // remember(animal.id): el archivo se lee una vez por tarjeta, no en cada redibujado
            val foto = remember(animal.id) { cargarFoto(context, animal.id) }
            val imagen = if (foto != null) BitmapPainter(foto.asImageBitmap())
                         else painterResource(animal.imagen)
            Image(
                painter = imagen,
                contentDescription = animal.nombre,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(72.dp)
                    .clip(MaterialTheme.shapes.small)
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(animal.nombre, style = MaterialTheme.typography.titleMedium)
                val anios = if (animal.edad == 1) "año" else "años"
                Text(
                    "${animal.especie} · ${animal.edad} $anios",
                    style = MaterialTheme.typography.bodyMedium
                )
                if (animal.urgente) {
                    // Animación sin fin: la transparencia va de 1 a 0,3 y vuelve, cada 800 ms
                    val latido = rememberInfiniteTransition(label = "urgente")
                    val transparencia by latido.animateFloat(
                        initialValue = 1f,
                        targetValue = 0.3f,
                        animationSpec = infiniteRepeatable(tween(800), RepeatMode.Reverse),
                        label = "transparencia"
                    )
                    Text(
                        "Adopción urgente",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier.alpha(transparencia)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TarjetaAnimalPreview() {
    CentroAcogidaTheme {   // el tema de tu proyecto (está en ui/theme/Theme.kt)
        TarjetaAnimal(animal = DatosAnimales.animales[0], onClick = {})
    }
}

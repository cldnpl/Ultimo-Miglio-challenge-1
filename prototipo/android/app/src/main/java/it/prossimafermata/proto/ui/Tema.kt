package it.prossimafermata.proto.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/** The mascot's palette (prototipo/README.md) and the few colours around it. Text colours keep 7:1 on white. */
object Colori {
    val Teal = Color(0xFF0E7C66)
    val TealChiaro = Color(0xFF14A085)
    val TealTenue = Color(0xFFDDF1EA)
    val TealScuro = Color(0xFF07503F)
    val Inchiostro = Color(0xFF1F2937)
    val Ardesia = Color(0xFF374151)
    val Guance = Color(0xFFF7A1A1)
    val Sfondo = Color(0xFFF4F8F6)
    val Bordo = Color(0xFFD3DCE0)
    val Spento = Color(0xFFC3CCD3)
    val TestoTenue = Color(0xFF4B5563)
    val Rosso = Color(0xFFB42318)
    val RossoTenue = Color(0xFFFDECEA)
    val Avviso = Color(0xFFEEF3F1)
}

/** Text at least 17 sp; only the source and the example label are smaller. */
private val Tipografia = Typography().let { t ->
    t.copy(
        headlineMedium = t.headlineMedium.copy(fontSize = 30.sp, lineHeight = 36.sp, fontWeight = FontWeight.Bold),
        headlineSmall = t.headlineSmall.copy(fontSize = 27.sp, lineHeight = 33.sp, fontWeight = FontWeight.Bold),
        titleLarge = t.titleLarge.copy(fontSize = 22.sp, lineHeight = 28.sp, fontWeight = FontWeight.Bold),
        titleMedium = t.titleMedium.copy(fontSize = 19.sp, lineHeight = 25.sp, fontWeight = FontWeight.SemiBold),
        bodyLarge = t.bodyLarge.copy(fontSize = 18.sp, lineHeight = 26.sp),
        bodyMedium = t.bodyMedium.copy(fontSize = 17.sp, lineHeight = 24.sp),
        bodySmall = t.bodySmall.copy(fontSize = 15.sp, lineHeight = 20.sp),
        labelLarge = t.labelLarge.copy(fontSize = 18.sp, lineHeight = 24.sp, fontWeight = FontWeight.SemiBold),
        labelMedium = t.labelMedium.copy(fontSize = 16.sp, lineHeight = 20.sp),
    )
}

@Composable
fun TemaProssimaFermata(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Colori.Teal,
            onPrimary = Color.White,
            primaryContainer = Colori.TealTenue,
            onPrimaryContainer = Colori.TealScuro,
            secondaryContainer = Colori.TealTenue,
            onSecondaryContainer = Colori.TealScuro,
            background = Colori.Sfondo,
            onBackground = Colori.Inchiostro,
            surface = Color.White,
            onSurface = Colori.Inchiostro,
            surfaceVariant = Colori.Avviso,
            onSurfaceVariant = Colori.TestoTenue,
            surfaceContainer = Color.White,
            surfaceContainerLow = Color.White,
            surfaceContainerHigh = Color.White,
            surfaceContainerHighest = Colori.Avviso,
            outline = Colori.Bordo,
            outlineVariant = Colori.Bordo,
            error = Colori.Rosso,
        ),
        typography = Tipografia,
        content = content,
    )
}

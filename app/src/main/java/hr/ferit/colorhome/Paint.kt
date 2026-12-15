package hr.ferit.colorhome

import androidx.compose.ui.graphics.Color

data class Paint(
    val name: String,
    val category: String,
    val color: Color
)

val paints = listOf(
    Paint("Bijela", "Interijer", Color.White),
    Paint("Bež", "Interijer", Color(0xFFD8C6AA)),
    Paint("Zelena", "Interijer", Color(0xFFA5B99B)),
    Paint("Siva", "Eksterijer", Color(0xFFA4A5A8)),
    Paint("Smeđa", "Eksterijer", Color(0xFF98755B))
)
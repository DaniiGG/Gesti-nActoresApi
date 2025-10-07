package dam.moviles.proyecto8_dual.modelo

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Informacion(
    var info: String,
)

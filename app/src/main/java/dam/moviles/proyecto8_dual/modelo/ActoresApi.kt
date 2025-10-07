package dam.moviles.proyecto8_dual.modelo

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface ActoresApi {
    @GET("leer.php")
    suspend fun consultarTodosActores(): List<Actor>

    @GET("leer.php/{id}")
    suspend fun consultarActorPorId(
        @Query("id") idActorConsultado: Int
    ): Actor


    @POST("insertar.php")
    suspend fun insertarActor(
        @Body actor: Actor
    ):Informacion

    @POST("actualizar.php")
    suspend fun actualizarActor(
        @Body actor: Actor
    ):Informacion

    @POST("borrar.php")
    suspend fun borrarActor(
        @Body id: Id
    ):Informacion


}
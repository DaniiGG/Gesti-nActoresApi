package dam.moviles.proyecto8_dual.modelo

import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.create

/*
El  objetivo de esta clase es transportar un objeto de tipo ActoresApi e
incluir todos los métodos de consulta y actualización que utilizen actoresApi
 */

class ActoresRepository {

    val actoresApi: ActoresApi =
        Retrofit.Builder()
            .baseUrl("http://10.0.2.2/APIRest_BBDDActoresV9/crud/")
            .addConverterFactory(MoshiConverterFactory.create())
            .build()
            .create()

    suspend fun consultarTodosActores():List<Actor> =
        actoresApi.consultarTodosActores()

    suspend fun consultarActorPorId(id: Int): Actor =
        actoresApi.consultarActorPorId(id)

    suspend fun consultarActorPorNombre(nombre: String): List<Actor> =
        actoresApi.consultarTodosActores()
            .filter { actor -> actor.nombre.contains(nombre) }

    suspend fun consultarActores(nombre: String): List<Actor> {
        var resultado:List<Actor> = emptyList()
        if(nombre.isEmpty()){
            resultado = consultarTodosActores()
        }else{
            resultado = consultarActorPorNombre(nombre)
        }
        return resultado
    }

    suspend fun insertarActor(nombre: String, edad: Int, vivo: Int, fotoUrl: String, fotoCodif: String): Boolean {
        val actor = Actor(-1, nombre, edad, vivo, fotoUrl, fotoCodif)
        val respuesta=actoresApi.insertarActor(actor)
        return respuesta.info.contains("Creado!")
    }

    suspend fun actualizarActor(id: Int, nombre: String, edad: Int, vivo: Int, fotoUrl: String, fotoCodif: String): Boolean {
        val actor = Actor(id, nombre, edad, vivo, fotoUrl, fotoCodif)
        val respuesta=actoresApi.actualizarActor(actor)
        return respuesta.info.contains("actualizado")
    }

    suspend fun borrarActor(id: Int): Boolean {
        val actorBorrar = Id(id)
        val respuesta=actoresApi.borrarActor(actorBorrar)
        return respuesta.info.contains("borrado")
    }

}
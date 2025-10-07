package dam.moviles.proyecto8_dual.viewmodel

import androidx.lifecycle.ViewModel
import dam.moviles.proyecto8_dual.modelo.Actor
import dam.moviles.proyecto8_dual.modelo.ActoresRepository

class ActoresFragmentViewModel: ViewModel() {

    var listaActores: List<Actor> = emptyList()
    var mostrarpantallaCarga: Boolean = true
    var patronBusqueda: String? = null

    suspend fun rellenarListaActores(
        lambdaExito: () -> Unit,
        lambdaError: (String) -> Unit
    ){
        try{
            if(patronBusqueda==null){
                listaActores = ActoresRepository().consultarTodosActores()
            }else{
                listaActores = ActoresRepository().consultarActores(checkNotNull(patronBusqueda))
            }

            lambdaExito()
        }catch (e: Exception){
            lambdaError(e.message.toString())
        }
    }



}
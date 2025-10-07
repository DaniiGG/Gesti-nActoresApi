package dam.moviles.proyecto8_dual.vista

import androidx.recyclerview.widget.RecyclerView
import dam.moviles.proyecto8_dual.databinding.ActorBinding
import dam.moviles.proyecto8_dual.modelo.Actor
import dam.moviles.proyecto8_dual.modelo.ponerFotoActor

class ActorHolder(val binding: ActorBinding)
    : RecyclerView.ViewHolder(binding.root) {
    lateinit var actor: Actor

    //recibe un actor y pone su foto dentro de actorxml
    fun mostrarActor(a: Actor){
        actor=a
        binding.imgActor.ponerFotoActor(a)

    }
}
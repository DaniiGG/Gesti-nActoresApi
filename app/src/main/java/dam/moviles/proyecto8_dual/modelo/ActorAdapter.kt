package dam.moviles.proyecto8_dual.modelo

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import dam.moviles.proyecto8_dual.databinding.ActorBinding
import dam.moviles.proyecto8_dual.vista.ActorHolder

class ActorAdapter(val listaActores: List<Actor>,
    val lambda: (ActorHolder) -> Unit): RecyclerView.Adapter<ActorHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ActorHolder {

        val inflater = LayoutInflater.from(parent.context)
        val binding = ActorBinding.inflate(inflater, parent, false)
        return ActorHolder(binding)

    }

    override fun getItemCount(): Int {

        return listaActores.size
    }

    override fun onBindViewHolder(holder: ActorHolder, position: Int) {
        holder.mostrarActor(listaActores[position])

        holder.binding.root.setOnClickListener {
            lambda(holder)

        }

    }

}
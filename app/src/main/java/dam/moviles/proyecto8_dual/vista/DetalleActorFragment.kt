package dam.moviles.proyecto8_dual.vista

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import dam.moviles.proyecto8_dual.R
import dam.moviles.proyecto8_dual.databinding.FragmentActoresBinding
import dam.moviles.proyecto8_dual.databinding.FragmentDetalleActorBinding
import dam.moviles.proyecto8_dual.modelo.Actor
import dam.moviles.proyecto8_dual.modelo.ActoresRepository
import dam.moviles.proyecto8_dual.modelo.ponerFotoActor
import dam.moviles.proyecto8_dual.viewmodel.ActoresFragmentViewModel
import kotlinx.coroutines.launch

class DetalleActorFragment : Fragment() {

    lateinit var binding: FragmentDetalleActorBinding
    lateinit var viewModel: ActoresFragmentViewModel
    var idActor: Int = 0
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        inicializarBinding(inflater, container)
        inicializarViewModel()
        inicializarInterfaz()
        inicializarBotones()
        ponerBotonAtrasToolbar()
        return binding.root
    }
    private fun inicializarBinding(inflater: LayoutInflater, container: ViewGroup?){
        binding = FragmentDetalleActorBinding.inflate(inflater, container, false)
    }

    private fun inicializarViewModel(){
        viewModel = ViewModelProvider(this).get(ActoresFragmentViewModel::class.java)
    }
    private fun inicializarInterfaz(){
        val actor= DetalleActorFragmentArgs.fromBundle(requireArguments()).actor
        if (actor==null){
            inicializarModoInsercion()

        }else{
            inicializarModoEdicion(actor)

        }
    }

    fun ponerBotonAtrasToolbar(){
        val mainActivity = activity as MainActivity
        mainActivity.binding.materialToolbar.setNavigationIcon(android.R.drawable.ic_delete)

        mainActivity.binding.materialToolbar.setNavigationOnClickListener{
            navegarActores()
        }
    }

    fun quitarBotonAtrasToolbar(){
        val mainActivity = activity as MainActivity
        mainActivity.binding.materialToolbar.navigationIcon = null



    }
    private fun inicializarModoInsercion(){
        binding.btnActualizarActor.visibility=View.GONE
        binding.btnEliminar.visibility=View.GONE
        binding.imgFoto.setImageResource(R.drawable.desconocido)

    }
    private fun inicializarModoEdicion(a: Actor){
        binding.btnNuevoActor.visibility=View.GONE
        binding.apply {
            txtNombre.setText(a.nombre)
            txtEdad.setText(a.edad.toString())
            chkVivo.isChecked= if (a.vivo==1) true else false
            imgFoto.ponerFotoActor(a)
            txtUrlFoto.setText(a.fotoUrl)
            idActor=a.id
        }
    }

    private fun inicializarBotones(){
        inicializarBotonEliminar()
        inicializarBotonActualizar()
        inicializarBotonNuevo()
        inicializarBotonActualizarFoto()

    }

    private fun inicializarBotonEliminar() {
        binding.btnEliminar.setOnClickListener {
            lifecycleScope.launch {
                try {
                    ActoresRepository().borrarActor(idActor)
                    navegarActores()

                }catch (e: Exception){
                    navegarError(e.message.toString())
                }
            }


        }
    }
    private fun navegarActores(){
        val navController = findNavController()
       navController.popBackStack()
    }
    private fun navegarError(mensaje: String){
        val navController = findNavController()
        val action = DetalleActorFragmentDirections.actionDetalleActorFragmentToErrorFragment(mensaje)
        navController.navigate(action)

    }

    private fun inicializarBotonActualizar() {
        binding.btnActualizarActor.setOnClickListener {
            lifecycleScope.launch {
                try {
                    ActoresRepository().actualizarActor(idActor,
                        binding.txtNombre.text.toString(),
                        binding.txtEdad.text.toString().toInt(),
                        if (binding.chkVivo.isChecked) 1 else 0,
                        binding.txtUrlFoto.text.toString(),
                        "")
                navegarActores()
                }catch (e: Exception){
            navegarError(e.message.toString())
        }
            }
        }

    }

    private fun inicializarBotonActualizarFoto() {
        binding.btnActualizarFoto.setOnClickListener {
            val actorMentira = Actor(
                -1, "", 0, 0, binding.txtUrlFoto.text.toString(), ""
            )
            binding.imgFoto.ponerFotoActor(actorMentira)

        }

    }

    private fun inicializarBotonNuevo() {
        binding.btnNuevoActor.setOnClickListener {
            lifecycleScope.launch {
                try {
                    ActoresRepository().insertarActor(

                        binding.txtNombre.text.toString(),
                        binding.txtEdad.text.toString().toInt(),
                        if (binding.chkVivo.isChecked) 1 else 0,
                        binding.txtUrlFoto.text.toString(),
                        "")
                    navegarActores()
                }catch (e: Exception){
                    navegarError(e.message.toString())
                }
            }
        }

    }

    override fun onDestroyView() {
        super.onDestroyView()
        quitarBotonAtrasToolbar()
    }

}
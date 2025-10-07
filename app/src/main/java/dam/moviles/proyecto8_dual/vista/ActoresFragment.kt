package dam.moviles.proyecto8_dual.vista

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.SearchView
import android.widget.SearchView.OnQueryTextListener
import androidx.core.view.MenuProvider
import androidx.core.widget.doOnTextChanged
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import dam.moviles.proyecto8_dual.R
import dam.moviles.proyecto8_dual.databinding.FragmentActoresBinding
import dam.moviles.proyecto8_dual.modelo.Actor
import dam.moviles.proyecto8_dual.modelo.ActorAdapter
import dam.moviles.proyecto8_dual.viewmodel.ActoresFragmentViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


class ActoresFragment : Fragment() {

    lateinit var binding: FragmentActoresBinding
    lateinit var viewModel: ActoresFragmentViewModel

    val menuProvider:MenuProvider = object:MenuProvider {
        override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
            menuInflater.inflate(R.menu.menu_toolbar, menu)
            //este es el unico momento en el que podemos acceder a la lupa
        // y configurarla
            val lupa = menu.findItem(R.id.txtBuscador).actionView as SearchView
            cofigurarLupa(lupa)
        }

        override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
            when(menuItem.itemId){
                R.id.btnInsertarActor -> navegarNuevoActor()
                R.id.btnActualizarDatos -> {
                    viewModel.patronBusqueda=null
                    refrescar()
                    }
            }
            return true
        }

    }

    fun cofigurarLupa(lupa:SearchView){
        lupa.setOnQueryTextListener(object : OnQueryTextListener{
            override fun onQueryTextSubmit(query: String?): Boolean {
                //Este funciona cuando escribimos y le das al intro
                viewModel.patronBusqueda=query
                refrescar()
                lupa.setQuery("", false)
                lupa.isIconified = true
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                //Esto funciona cuando escribes cada letra
                viewModel.patronBusqueda=newText
                refrescar()
                return true
            }

                })
        }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        inicializarBinding(inflater, container)
        inicializarViewModel()

        inicializarInterfaz()
        return binding.root
    }

    fun inicializarBuscardor2(){
        val listaNombres: List<String> =
            viewModel.listaActores.map {
                actor -> actor.nombre
            }

        val adapter:ArrayAdapter<String> = ArrayAdapter( requireContext(),
            android.R.layout.simple_spinner_item, listaNombres)
        binding.txtBuscador2.setAdapter(adapter)
        binding.txtBuscador2.doOnTextChanged { text, start, before, count ->
            viewModel.patronBusqueda=text.toString()
            refrescar()
        }
    }


    fun mostrarToolbar(b:Boolean){
        val mainActivity = activity as MainActivity
        mainActivity.binding.materialToolbar.visibility =
            if(b) View.VISIBLE else View.GONE

    }

    fun navegarNuevoActor(){
        val navController = findNavController()
        val action = ActoresFragmentDirections.actionActoresFragmentToDetalleActorFragment(null)
        navController.navigate(action)
    }

    private fun inicializarInterfaz(){
        if(viewModel.mostrarpantallaCarga){
            inicializarPantallaCarga()

        }else{
            inicializarInterfazPrincipal()
        }
    }
    fun refrescar(){
        lifecycleScope.launch {
            viewModel.rellenarListaActores(
                lambdaExito = {
                    inicializarRecyclerView() },
                lambdaError = { mensaje -> navegarError(mensaje) }
            )
        }
    }

    fun inicializarInterfazPrincipal(){
        mostrarToolbar(true)
        ponerMenuToolbar()
        binding.capa1.visibility = View.GONE
        binding.capa2.visibility = View.VISIBLE
        if(!viewModel.mostrarpantallaCarga){
            refrescar()
        }else {
            inicializarRecyclerView()
        }
        inicializarBuscardor2()
        viewModel.mostrarpantallaCarga=false


    }

    fun inicializarRecyclerView(){

        binding.lstActores.adapter = ActorAdapter(viewModel.listaActores) { holder ->

            val actor = holder.actor
            val navController = findNavController()
            val action = ActoresFragmentDirections.actionActoresFragmentToDetalleActorFragment(actor)
            navController.navigate(action)

        }


    }

    fun inicializarPantallaCarga(){
        mostrarToolbar(false)
        lifecycleScope.launch {
            delay(2000)
            viewModel.rellenarListaActores(
                lambdaExito = { inicializarInterfazPrincipal()},
                lambdaError = { mensaje -> navegarError(mensaje)}
            )
        }
    }

    private fun inicializarBinding(inflater: LayoutInflater, container: ViewGroup?){
        binding = FragmentActoresBinding.inflate(inflater, container, false)
    }

    private fun inicializarViewModel(){
        viewModel = ViewModelProvider(this).get(ActoresFragmentViewModel::class.java)

    }

    fun navegarError(mensaje: String){
        val navController = findNavController()
        val action = ActoresFragmentDirections.actionActoresFragmentToErrorFragment(mensaje)
        navController.navigate(action)

    }

    fun ponerMenuToolbar(){
        val mainActivity = activity as MainActivity
        mainActivity.addMenuProvider(menuProvider)
    }

    fun quitarMenuToolbar(){
        val mainActivity = activity as MainActivity
        mainActivity.removeMenuProvider(menuProvider)

    }

    //se activa cuando abandonamos la pantalla actores fragment
    override fun onDestroyView() {
        super.onDestroyView()
        quitarMenuToolbar()
    }
}
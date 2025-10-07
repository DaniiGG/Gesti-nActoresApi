package dam.moviles.proyecto8_dual.vista

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import dam.moviles.proyecto8_dual.R
import dam.moviles.proyecto8_dual.databinding.FragmentActoresBinding
import dam.moviles.proyecto8_dual.databinding.FragmentDetalleActorBinding
import dam.moviles.proyecto8_dual.databinding.FragmentErrorBinding

class ErrorFragment : Fragment() {


    lateinit var binding: FragmentErrorBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        inicializarBinding(inflater, container)
        return binding.root
    }
    private fun inicializarBinding(inflater: LayoutInflater, container: ViewGroup?){
        binding = FragmentErrorBinding.inflate(inflater, container, false)
    }

}
package dam.moviles.proyecto8_dual.vista

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import dam.moviles.proyecto8_dual.R
import dam.moviles.proyecto8_dual.databinding.ActivityMainBinding
import dam.moviles.proyecto8_dual.modelo.Actor
import dam.moviles.proyecto8_dual.modelo.ActoresRepository
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

     lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        inicializarBinding()
        inicializarToolbar()
        setContentView(binding.root)

    }


     fun inicializarBinding(){
        binding = ActivityMainBinding.inflate(layoutInflater)
    }


     fun inicializarToolbar(){
        setSupportActionBar(binding.materialToolbar)
    }

}
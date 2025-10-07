package dam.moviles.proyecto8_dual.modelo

import android.widget.ImageView
import coil3.load
import coil3.request.crossfade
import coil3.request.error
import coil3.request.placeholder
import dam.moviles.proyecto8_dual.R

//añado unmetodo llamado ponerFotoActor a la clase imageview
//(EXTENSION FUNCTION)
fun ImageView.ponerFotoActor(a:Actor){
    this.load(a.fotoUrl){
        //configuramos carga de la foto
        this.placeholder(R.drawable.loading)
        this.error(R.drawable.error)
        this.crossfade(true)
        this.crossfade(500)

    }
}
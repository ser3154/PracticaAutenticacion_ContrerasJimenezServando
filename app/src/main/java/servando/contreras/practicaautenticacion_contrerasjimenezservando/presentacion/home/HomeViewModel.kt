package servando.contreras.practicaautenticacion_contrerasjimenezservando.presentacion.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import servando.contreras.practicaautenticacion_contrerasjimenezservando.presentacion.model.Artist

class HomeViewModel : ViewModel() {

    private val db: FirebaseFirestore = FirebaseFirestore.getInstance()

    private val _artist = MutableStateFlow<List<Artist>>(emptyList())
    val artist: StateFlow<List<Artist>> = _artist

    init {
        getArtists()
    }

    private fun getArtists() {
        viewModelScope.launch {
            val result: List<Artist> = withContext(Dispatchers.IO) {
                getAllArtists()
            }
            _artist.value = result
        }
    }

    private suspend fun getAllArtists(): List<Artist> {
        return try {
            db.collection("artists").get().await().documents.mapNotNull { snapshot ->
                snapshot.toObject(Artist::class.java)
            }
        } catch (e: Exception) {
            Log.i("firestore", e.toString())
            emptyList()
        }
    }

    // Opcional: crea un artista de prueba en Firestore (llámala una vez y luego quítala)
    fun createArtist() {
        val random = (1..10000).random()
        val artist = Artist(
            name = "Random $random",
            description = "Descripción random número $random",
            image = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTwyXeKDN29AmZgZPLS7n0Bepe8QmVappBwZCeA3XWEbWNdiDFB"
        )
        db.collection("artists").add(artist)
            .addOnSuccessListener { Log.i("firestore", "SUCCESS") }
            .addOnFailureListener { Log.i("firestore", "FAILURE") }
    }
}

package com.example.uniclub

import android.content.res.Configuration
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    private val actividades = mutableListOf<Actividad>()

    private lateinit var adapter: ActividadAdapter
    private lateinit var recyclerView: RecyclerView
    private lateinit var edtNombre: EditText
    private lateinit var spinnerCategoria: Spinner
    private lateinit var btnAgregar: MaterialButton
    private lateinit var txtContador: TextView

    // ==========================================
    // CREACIÓN DE LA ACTIVIDAD
    // ==========================================

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        WindowCompat.setDecorFitsSystemWindows(window, false)

        if (savedInstanceState != null) {
            restaurarActividades(savedInstanceState)
        } else {
            cargarActividadesIniciales()
        }

        configurarInterfaz(
            textoGuardado = savedInstanceState
                ?.getString("nombre", "") ?: "",

            categoriaGuardada = savedInstanceState
                ?.getInt("categoria", 0) ?: 0,

            posicionGuardada = savedInstanceState
                ?.getInt("posicion", 0) ?: 0,

            offsetGuardado = savedInstanceState
                ?.getInt("offset", 0) ?: 0
        )
    }

    // ==========================================
    // CONFIGURAR INTERFAZ
    // ==========================================

    private fun configurarInterfaz(
        textoGuardado: String = "",
        categoriaGuardada: Int = 0,
        posicionGuardada: Int = 0,
        offsetGuardado: Int = 0
    ) {

        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
        ) { view, insets ->

            val barras = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
                        or WindowInsetsCompat.Type.displayCutout()
                        or WindowInsetsCompat.Type.ime()
            )

            view.setPadding(
                barras.left,
                barras.top,
                barras.right,
                barras.bottom
            )

            insets
        }

        edtNombre = findViewById(R.id.edtNombre)
        spinnerCategoria = findViewById(R.id.spinnerCategoria)
        btnAgregar = findViewById(R.id.btnAgregar)
        txtContador = findViewById(R.id.txtContador)
        recyclerView = findViewById(R.id.recyclerActividades)

        configurarCategorias()
        configurarRecyclerView()

        edtNombre.setText(textoGuardado)

        edtNombre.setSelection(edtNombre.text.length)

        spinnerCategoria.setSelection(categoriaGuardada)

        if (actividades.isNotEmpty()) {

            val posicion = posicionGuardada.coerceIn(
                0,
                actividades.lastIndex
            )

            (recyclerView.layoutManager as LinearLayoutManager)
                .scrollToPositionWithOffset(
                    posicion,
                    offsetGuardado
                )
        }

        btnAgregar.setOnClickListener {
            agregarActividad()
        }

        actualizarContador()
    }

    // ==========================================
    // CONFIGURAR CATEGORÍAS
    // ==========================================

    private fun configurarCategorias() {

        val categorias = resources.getStringArray(
            R.array.categories
        )

        val categoriaAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            categorias
        )

        categoriaAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        spinnerCategoria.adapter = categoriaAdapter
    }

    // ==========================================
    // CONFIGURAR RECYCLERVIEW
    // ==========================================

    private fun configurarRecyclerView() {

        adapter = ActividadAdapter(
            actividades
        ) { posicion ->

            eliminarActividad(posicion)
        }

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        recyclerView.adapter = adapter
    }

    // ==========================================
    // ACTIVIDADES INICIALES
    // ==========================================

    private fun cargarActividadesIniciales() {

        actividades.addAll(
            listOf(
                Actividad("Karate", "Deportes", "🥋"),
                Actividad("Yoga", "Bienestar", "🧘"),
                Actividad("Fotografía", "Arte y cultura", "📷"),
                Actividad("Excursionismo", "Recreación", "🏔️"),
                Actividad("Danza contemporánea", "Arte y cultura", "💃"),
                Actividad("Voleibol", "Deportes", "🏐"),
                Actividad("Teatro", "Arte y cultura", "🎭"),
                Actividad("Club de música", "Arte y cultura", "🎸"),
                Actividad("Ajedrez", "Recreación", "♟️"),
                Actividad("Robótica", "Tecnología", "🤖"),
                Actividad("Pintura", "Arte y cultura", "🎨"),
                Actividad("Voluntariado", "Responsabilidad social", "🤝")
            )
        )
    }

    // ==========================================
    // AGREGAR ACTIVIDAD
    // ==========================================

    private fun agregarActividad() {

        val nombre = edtNombre.text
            .toString()
            .trim()

        if (nombre.isEmpty()) {

            edtNombre.error = getString(
                R.string.empty_name
            )

            edtNombre.requestFocus()

            return
        }

        val categoria = spinnerCategoria
            .selectedItem
            .toString()

        val nuevaActividad = Actividad(
            nombre = nombre,
            categoria = categoria,
            emoji = obtenerEmoji(categoria)
        )

        adapter.agregarActividad(nuevaActividad)

        actualizarContador()

        recyclerView.scrollToPosition(
            actividades.lastIndex
        )

        edtNombre.text.clear()

        Toast.makeText(
            this,
            R.string.activity_added,
            Toast.LENGTH_SHORT
        ).show()
    }

    // ==========================================
    // ELIMINAR ACTIVIDAD
    // ==========================================

    private fun eliminarActividad(posicion: Int) {

        adapter.eliminarActividad(posicion)

        actualizarContador()

        Toast.makeText(
            this,
            R.string.activity_deleted,
            Toast.LENGTH_SHORT
        ).show()
    }

    // ==========================================
    // ICONO SEGÚN CATEGORÍA
    // ==========================================

    private fun obtenerEmoji(categoria: String): String {

        return when (categoria) {

            "Deportes" -> "🏅"
            "Bienestar" -> "🧘"
            "Arte y cultura" -> "🎨"
            "Recreación" -> "🏕️"
            "Tecnología" -> "💻"
            "Responsabilidad social" -> "🤝"

            else -> "📚"
        }
    }

    // ==========================================
    // CONTADOR DE ACTIVIDADES
    // ==========================================

    private fun actualizarContador() {

        txtContador.text = getString(
            R.string.activity_count,
            actividades.size
        )
    }

    // ==========================================
    // OBTENER POSICIÓN DEL RECYCLERVIEW
    // ==========================================

    private fun obtenerPosicionLista(): Pair<Int, Int> {

        val manager = recyclerView.layoutManager
                as LinearLayoutManager

        val posicion = manager
            .findFirstVisibleItemPosition()

        if (posicion == RecyclerView.NO_POSITION) {
            return Pair(0, 0)
        }

        val offset = manager
            .findViewByPosition(posicion)
            ?.top ?: 0

        return Pair(posicion, offset)
    }

    // ==========================================
    // MANEJAR CAMBIOS DE CONFIGURACIÓN
    // ==========================================

    override fun onConfigurationChanged(
        newConfig: Configuration
    ) {

        super.onConfigurationChanged(newConfig)

        val textoActual = edtNombre.text.toString()

        val categoriaActual =
            spinnerCategoria.selectedItemPosition

        val (posicionActual, offsetActual) =
            obtenerPosicionLista()

        configurarInterfaz(
            textoGuardado = textoActual,
            categoriaGuardada = categoriaActual,
            posicionGuardada = posicionActual,
            offsetGuardado = offsetActual
        )
    }

    // ==========================================
    // GUARDAR ESTADO DE LA APLICACIÓN
    // ==========================================

    override fun onSaveInstanceState(outState: Bundle) {

        super.onSaveInstanceState(outState)

        outState.putString(
            "nombre",
            edtNombre.text.toString()
        )

        outState.putInt(
            "categoria",
            spinnerCategoria.selectedItemPosition
        )

        val (posicion, offset) = obtenerPosicionLista()

        outState.putInt("posicion", posicion)
        outState.putInt("offset", offset)

        outState.putStringArrayList(
            "nombres",
            ArrayList(actividades.map { it.nombre })
        )

        outState.putStringArrayList(
            "categorias",
            ArrayList(actividades.map { it.categoria })
        )

        outState.putStringArrayList(
            "emojis",
            ArrayList(actividades.map { it.emoji })
        )
    }

    // ==========================================
    // RESTAURAR ACTIVIDADES GUARDADAS
    // ==========================================

    private fun restaurarActividades(
        savedInstanceState: Bundle
    ) {

        val nombres = savedInstanceState
            .getStringArrayList("nombres")

        val categorias = savedInstanceState
            .getStringArrayList("categorias")

        val emojis = savedInstanceState
            .getStringArrayList("emojis")

        actividades.clear()

        if (
            nombres == null ||
            categorias == null ||
            emojis == null ||
            nombres.size != categorias.size ||
            nombres.size != emojis.size
        ) {

            cargarActividadesIniciales()

            return
        }

        for (i in nombres.indices) {

            actividades.add(
                Actividad(
                    nombres[i],
                    categorias[i],
                    emojis[i]
                )
            )
        }
    }
}

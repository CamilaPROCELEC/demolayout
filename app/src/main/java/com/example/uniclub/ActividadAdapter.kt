package com.example.uniclub

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ActividadAdapter(
    private val actividades: MutableList<Actividad>,
    private val onEliminar: (Int) -> Unit
) : RecyclerView.Adapter<ActividadAdapter.ActividadViewHolder>() {

    class ActividadViewHolder(view: View) :
        RecyclerView.ViewHolder(view) {

        val txtEmoji: TextView =
            view.findViewById(R.id.txtEmoji)

        val txtNombre: TextView =
            view.findViewById(R.id.txtNombre)

        val txtCategoria: TextView =
            view.findViewById(R.id.txtCategoria)

        val btnEliminar: ImageButton =
            view.findViewById(R.id.btnEliminar)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ActividadViewHolder {

        val view = LayoutInflater
            .from(parent.context)
            .inflate(
                R.layout.item_actividad,
                parent,
                false
            )

        return ActividadViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ActividadViewHolder,
        position: Int
    ) {

        val actividad = actividades[position]

        holder.txtEmoji.text = actividad.emoji
        holder.txtNombre.text = actividad.nombre
        holder.txtCategoria.text = actividad.categoria

        holder.btnEliminar.contentDescription =
            "Eliminar ${actividad.nombre}"

        holder.btnEliminar.setOnClickListener {

            val posicion = holder.bindingAdapterPosition

            if (posicion != RecyclerView.NO_POSITION) {
                onEliminar(posicion)
            }
        }
    }

    override fun getItemCount(): Int {
        return actividades.size
    }

    fun agregarActividad(actividad: Actividad) {

        actividades.add(actividad)

        notifyItemInserted(actividades.lastIndex)
    }

    fun eliminarActividad(posicion: Int) {

        if (posicion in actividades.indices) {

            actividades.removeAt(posicion)

            notifyItemRemoved(posicion)
        }
    }
}
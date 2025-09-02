package com.example.listasrecyclerview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AdaptadorCustom(items:ArrayList<Persona>):RecyclerView.Adapter<AdaptadorCustom.ViewHolder>() {

    var items:ArrayList<Persona>?=null
    var viewHolder:ViewHolder?=null

    init{
        this.items=items
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AdaptadorCustom.ViewHolder {
        val vista=LayoutInflater.from(parent?.context).inflate(R.layout.templey,parent,false)
        viewHolder=ViewHolder(vista)
        return viewHolder!!
    }

    override fun getItemCount(): Int {
        return this.items?.count()!!
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item=items?.get(position)
        holder.nombre?.text=item?.nombre
        holder.foto?.setImageResource(item?.foto!!)
    }

    class ViewHolder(vista: View):RecyclerView.ViewHolder(vista) {
        var vista=vista
        var foto:ImageView?=null
        var nombre:TextView?=null
        init{
            foto=vista.ivFoto
            nombre=vista.tvNombre
        }
    }

}
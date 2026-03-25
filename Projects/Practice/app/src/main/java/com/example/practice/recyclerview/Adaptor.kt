package com.example.practice.recyclerview

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.practice.R

class Adaptor(val dataList: ArrayList<Modelclass>, val context: Context) :
    RecyclerView.Adapter<Adaptor.Viewholder>() {
    class Viewholder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.image)
        val name: TextView = view.findViewById(R.id.name)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Viewholder {
        val view: View = LayoutInflater.from(context).inflate(R.layout.item_layout, parent, false)
        return Viewholder(view)
    }

    override fun getItemCount(): Int {
        return dataList.size
    }

    override fun onBindViewHolder(holder: Viewholder, position: Int) {
        val module: Modelclass = dataList[position]
        holder.image.setImageResource(module.image)
        holder.name.text = module.name

    }
}
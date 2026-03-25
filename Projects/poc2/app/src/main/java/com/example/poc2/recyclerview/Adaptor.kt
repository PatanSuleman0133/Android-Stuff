package com.example.poc2.recyclerview

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.poc2.DetailsActivity
import com.example.poc2.R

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
        return dataList.size;
    }

    override fun onBindViewHolder(holder: Viewholder, position: Int) {
        val module: Modelclass = dataList[position]
        holder.image.setImageResource(module.image)
        holder.name.text = module.name
        holder.itemView.setOnClickListener {
            val intent = Intent(context, DetailsActivity::class.java)
            intent.putExtra("image", module.image)
            intent.putExtra("name", module.name)
            intent.putExtra("discription", module.discription)
            context.startActivity(intent)
        }
    }
}
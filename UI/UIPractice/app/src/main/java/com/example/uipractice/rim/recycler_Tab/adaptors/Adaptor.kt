package com.example.uipractice.rim.recycler_Tab.adaptors

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.uipractice.R

class Adaptor(val dataList: ArrayList<Model>, val context: Context): RecyclerView.Adapter<Adaptor.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.productImage)
        val name: TextView = view.findViewById(R.id.productTitle)
        val price: TextView = view.findViewById(R.id.productPrice)


        // for add btn toggle
        val btn: View = view.findViewById(R.id.btn)
        val imageOne: ImageView = view.findViewById(R.id.image1)
        val imageTwo: ImageView = view.findViewById(R.id.image2)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view: View = LayoutInflater.from(context).inflate(R.layout.item_layout, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return dataList.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val model: Model = dataList[position]
        holder.image.setImageResource(model.image)
        holder.name.text = model.name
        holder.price.text=model.price


        // for add btn toggle
        // Set visibility based on toggle state
        if (model.isToggled) {
            holder.imageOne.visibility = View.GONE
            holder.imageTwo.visibility = View.VISIBLE
        } else {
            holder.imageOne.visibility = View.VISIBLE
            holder.imageTwo.visibility = View.GONE
        }

        // Handle toggle on click
        holder.btn.setOnClickListener {
            model.isToggled = !model.isToggled
            notifyItemChanged(position)
        }
    }
}
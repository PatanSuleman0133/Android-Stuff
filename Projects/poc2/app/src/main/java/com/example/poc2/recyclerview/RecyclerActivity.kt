package com.example.poc2.recyclerview

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.poc2.R

class RecyclerActivity : AppCompatActivity() {
    private lateinit var adaptor: Adaptor
    private lateinit var dataList: ArrayList<Modelclass>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_recycler)
        val recyclerView: RecyclerView = findViewById(R.id.rclview)
        dataList = ArrayList()
        dataList.add(Modelclass(R.drawable.whatsapp, "Whats App","WhatsApp,This App is used for communicating and collaborating."))
        dataList.add(Modelclass(R.drawable.instagram, "Instagram","Instagram,This App is used for communicating and collaborating"))
        dataList.add(Modelclass(R.drawable.twitter, "Twitter","Twitter,This App is used for communicating and collaborating"))
        dataList.add(Modelclass(R.drawable.google, "Google","Google,This App is used for browsing the data."))
        dataList.add(Modelclass(R.drawable.facebook, "FaceBook","FaceBook,This App connects people online."))
        dataList.add(Modelclass(R.drawable.amazon, "Amazon","Amazon,This App is used for online shopping."))
        dataList.add(Modelclass(R.drawable.itune, "Itunes","Itunes,This App is used for music."))
        dataList.add(Modelclass(R.drawable.swigy, "Swiggy","Swiggy,This App is used for ordering food online."))
        dataList.add(Modelclass(R.drawable.uber, "Uber","Uder,This App is used for booking transportation."))
        dataList.add(Modelclass(R.drawable.netflix, "Netflix","Netflix,This App is used as ott platform."))
        adaptor = Adaptor(dataList, this)

        recyclerView.layoutManager= LinearLayoutManager(this)
        recyclerView.adapter=adaptor

    }
}
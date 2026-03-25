package com.example.practice.recyclerview

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.practice.R

class recyclerViewActivity : AppCompatActivity() {
    private lateinit var adaptor: Adaptor
    private lateinit var dataList: ArrayList<Modelclass>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_recycler_view)

        val recyclerView: RecyclerView = findViewById(R.id.rclview)
        dataList = ArrayList()
        dataList.add(Modelclass(R.drawable.ic_launcher_background, "one"))
        dataList.add(Modelclass(R.drawable.ic_launcher_foreground, "two"))
        dataList.add(Modelclass(android.R.drawable.alert_light_frame, "three"))
        dataList.add(Modelclass(android.R.drawable.btn_star_big_off, "four"))
        dataList.add(Modelclass(android.R.drawable.btn_star_big_on, "five"))
        dataList.add(Modelclass(android.R.drawable.ic_delete, "six"))
        dataList.add(Modelclass(android.R.drawable.ic_menu_myplaces, "seven"))
        dataList.add(Modelclass(android.R.drawable.ic_menu_add, "eight"))
        dataList.add(Modelclass(android.R.drawable.ic_lock_idle_lock, "nine"))
        dataList.add(Modelclass(android.R.drawable.ic_menu_camera, "ten"))
        dataList.add(Modelclass(android.R.drawable.ic_media_pause, "eleven"))
        dataList.add(Modelclass(android.R.drawable.ic_lock_silent_mode_off, "twelve"))
        dataList.add(Modelclass(android.R.drawable.btn_dialog, "thirteen"))

        adaptor = Adaptor(dataList, this)

        recyclerView.layoutManager=LinearLayoutManager(this)
        recyclerView.adapter=adaptor

    }
}
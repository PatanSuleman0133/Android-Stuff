package com.example.uipractice.rim.recycler_Tab.adaptors

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.uipractice.R

import com.google.android.material.tabs.TabLayout

class RIMpa3 : AppCompatActivity() {

    private lateinit var dataList: ArrayList<Model>
    private lateinit var adaptor: Adaptor
    private lateinit var recyclerView: RecyclerView
    private lateinit var tabLayout: TabLayout


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_rimpa3)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        recyclerView = findViewById(R.id.recyclerView)
        tabLayout = findViewById(R.id.tabLayout)

        val tabTitles = listOf(
            "All Products", "Cold drinks", "Sandwish", "Crisps",
            "Food", "Breakfast", "Lunch", "Dinner", "Whisky", "Vodka"
        )

        tabTitles.forEach { title ->
            tabLayout.addTab(tabLayout.newTab().setText(title))
        }

        tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                // here
                val selectedTab = tab.text.toString()
                loadProducts(selectedTab)
            }

            override fun onTabUnselected(tab: TabLayout.Tab) {
                // here

            }
            override fun onTabReselected(tab: TabLayout.Tab) {
                // here
                val selectedTab = tab.text.toString()
                loadProducts(selectedTab)
            }
        })

        // for default item rendering purpose
        val defaultTab = tabLayout.getTabAt(0)
        defaultTab?.select()
        loadProducts("All Products")

    }


    private fun loadProducts(category: String) {
        dataList = ArrayList()
        if (category == "All Products" || category == "Cold drinks") {
            dataList.add(Model(R.drawable.thumsup, "Thums Up Cold Drink", "€2.30"))
            dataList.add(Model(R.drawable.camp, "Camp Cold Drink", "€3.30"))
            dataList.add(Model(R.drawable.pepsi, "Pepsi Cold Drink", "€6.30"))
            dataList.add(Model(R.drawable.fanta, "Fanta Cold Drink", "€1.30"))
            dataList.add(Model(R.drawable.dew, "Mountain Dew Soft Drink", "€2.30"))
            dataList.add(Model(R.drawable.fizz, "Apple Fizz Soft Drink", "€6.30"))
            dataList.add(Model(R.drawable.limca, "Soft Drink Lime Drink", "€3.30"))
            dataList.add(Model(R.drawable.sprite, "Sprite Drink", "€5.30"))
            dataList.add(Model(R.drawable.thumsup, "Thums Up Cold Drink", "€2.30"))
            dataList.add(Model(R.drawable.camp, "Camp Cold Drink", "€3.30"))
            dataList.add(Model(R.drawable.pepsi, "Pepsi Cold Drink", "€6.30"))
            dataList.add(Model(R.drawable.fanta, "Fanta Cold Drink", "€1.30"))
            dataList.add(Model(R.drawable.dew, "Mountain Dew Soft Drink", "€2.30"))
            dataList.add(Model(R.drawable.fizz, "Apple Fizz Soft Drink", "€6.30"))
            dataList.add(Model(R.drawable.limca, "Soft Drink Lime Drink", "€3.30"))
            dataList.add(Model(R.drawable.sprite, "Sprite Drink", "€5.30"))
            dataList.add(Model(R.drawable.thumsup, "Thums Up Cold Drink", "€2.30"))
            dataList.add(Model(R.drawable.camp, "Camp Cold Drink", "€3.30"))
            dataList.add(Model(R.drawable.pepsi, "Pepsi Cold Drink", "€6.30"))
            dataList.add(Model(R.drawable.fanta, "Fanta Cold Drink", "€1.30"))
            dataList.add(Model(R.drawable.dew, "Mountain Dew Soft Drink", "€2.30"))
            dataList.add(Model(R.drawable.fizz, "Apple Fizz Soft Drink", "€6.30"))
            dataList.add(Model(R.drawable.limca, "Soft Drink Lime Drink", "€3.30"))
            dataList.add(Model(R.drawable.sprite, "Sprite Drink", "€5.30"))
        } else {
            dataList.add(Model(R.drawable.rim_flight, "No products", "€0.00"))
        }

        adaptor = Adaptor(dataList, this)
        recyclerView.layoutManager = GridLayoutManager(this, 3)
        recyclerView.adapter = adaptor
    }
}
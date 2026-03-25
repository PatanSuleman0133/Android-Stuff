package com.example.poc4
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.poc4.adaptor.UserAdaptor
import com.example.poc4.viewmodel.UserViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var userViewModel: UserViewModel
    private lateinit var adaptor: UserAdaptor
    private lateinit var recyclerView: RecyclerView
    private lateinit var btnFetchUsers: Button
    private lateinit var btnDeleteUsers: Button
    private lateinit var txtNoData: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        btnFetchUsers = findViewById(R.id.btnFetchUsers)
        btnDeleteUsers = findViewById(R.id.btnDeleteUsers)
        txtNoData = findViewById(R.id.txtNoData)

        userViewModel = ViewModelProvider(this)[UserViewModel::class.java]
        adaptor = UserAdaptor(emptyList())

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adaptor

        btnFetchUsers.setOnClickListener {
            GetUsers()
        }

        btnDeleteUsers.setOnClickListener {
            DeleteUsers()
        }

        userViewModel.allUsers.observe(this) { users ->
            if (users.isNullOrEmpty()) {
                txtNoData.visibility = View.VISIBLE
                recyclerView.visibility = View.GONE
            } else {
                txtNoData.visibility = View.GONE
                recyclerView.visibility = View.VISIBLE
                adaptor.updateData(users)
            }
        }
    }
    private fun GetUsers(){
        userViewModel.fetchUsers()
    }
    private fun DeleteUsers(){
        userViewModel.deleteAllUsers()
    }
}

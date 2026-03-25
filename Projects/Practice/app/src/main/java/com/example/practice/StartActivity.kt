package com.example.practice

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.practice.animations.AnimationActivity
import com.example.practice.bottomtab.BottomTabNavActivity
import com.example.practice.buttons.SecondActivity
import com.example.practice.camera.CameraActivity
import com.example.practice.firebaseauth.LoginActivity
import com.example.practice.fragments.FragmentsActivity
import com.example.practice.recyclerview.recyclerViewActivity
import com.example.practice.retrofit.ApiActivity
import com.example.practice.security.SecurityActivity
import com.example.practice.sidenavigation.DrawNavActivity
import com.example.practice.tabnavigation.TabActivity
import com.example.practice.toolbar.ToolbarActivity1
import com.example.practice.workmanager.WorkManagerActivity
import com.google.firebase.messaging.FirebaseMessaging


class StartActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_start)

        getFCMToken()

        val btn2:Button?=findViewById(R.id.btn_types2)
        btn2?.setOnClickListener(){
            BtnTypesNavigation2()
        }
        val btn3:Button?=findViewById(R.id.recycle_btn)
        btn3?.setOnClickListener(){
            RecyclerNavigation()
        }
        val btn4:Button?=findViewById(R.id.fragment_btn)
        btn4?.setOnClickListener(){
            FragmentNavigation()
        }
        val btn5:Button?=findViewById(R.id.buttom_tab_btn)
        btn5?.setOnClickListener(){
            BottomTabNavigation()
        }
        val btn6:Button?=findViewById(R.id.draw_tab_btn)
        btn6?.setOnClickListener(){
            DrawNavigation()
        }
        val btn7:Button?=findViewById(R.id.tab_btn)
        btn7?.setOnClickListener(){
            TabNavigation()
        }
        val btn8:Button?=findViewById(R.id.api_btn)
        btn8?.setOnClickListener(){
            ApiNavigation()
        }
        val btn9:Button?=findViewById(R.id.toolbar_btn)
        btn9?.setOnClickListener(){
            ToolbarNavigation()
        }
        val btn10:Button?=findViewById(R.id.work_manager_btn)
        btn10?.setOnClickListener(){
            WorkManagerNavigation()
        }
        val btn11:Button?=findViewById(R.id.firebase_auth_btn)
        btn11?.setOnClickListener(){
            FirebaseAuthNavigation()
        }
        val btn12:Button?=findViewById(R.id.animation_btn)
        btn12?.setOnClickListener(){
            AnimationNavigation()
        }

        val btn13:Button?=findViewById(R.id.camera_btn)
        btn13?.setOnClickListener(){
            CameraNavigation()
        }

        val btn14:Button?=findViewById(R.id.security_btn)
        btn14?.setOnClickListener(){
            SecurityNavigation()
        }
    }

    private fun BtnTypesNavigation2(){
        val intent=Intent(this, SecondActivity::class.java)
        startActivity(intent)
    }
    private fun RecyclerNavigation(){
        val intent=Intent(this, recyclerViewActivity::class.java)
        startActivity(intent)
    }
    private fun FragmentNavigation(){
        val intent=Intent(this, FragmentsActivity::class.java)
        startActivity(intent)
    }
    private fun BottomTabNavigation(){
        val intent=Intent(this,BottomTabNavActivity::class.java)
        startActivity(intent)
    }
    private fun DrawNavigation(){
        val intent=Intent(this,DrawNavActivity::class.java)
        startActivity(intent)
    }
    private fun TabNavigation(){
        val intent=Intent(this,TabActivity::class.java)
        startActivity(intent)
    }
    private fun ApiNavigation(){
        val intent=Intent(this,ApiActivity::class.java)
        startActivity(intent)
    }
    private fun ToolbarNavigation(){
        val intent=Intent(this,ToolbarActivity1::class.java)
        startActivity(intent)
    }
    private fun WorkManagerNavigation(){
        val intent =Intent(this,WorkManagerActivity::class.java)
        startActivity(intent)
    }
    private fun FirebaseAuthNavigation(){
        val intent=Intent(this,LoginActivity::class.java)
        startActivity(intent)
    }

    private fun AnimationNavigation(){
        val intent=Intent(this,AnimationActivity::class.java)
        startActivity(intent)
    }

    private fun CameraNavigation(){
        val intent=Intent(this,CameraActivity::class.java)
        startActivity(intent)
    }

    private fun SecurityNavigation(){
        startActivity(Intent(this,SecurityActivity::class.java))
    }

    private fun getFCMToken() {
        FirebaseMessaging.getInstance().token.addOnCompleteListener { task ->
            if (!task.isSuccessful) {
                Log.w("FCM Token", "Fetching FCM token failed", task.exception)
                return@addOnCompleteListener
            }
            val token = task.result
            Log.d("FCM Token", "Your Token: $token")
            Toast.makeText(this, "FCM Token received!", Toast.LENGTH_SHORT).show()
        }
    }
}
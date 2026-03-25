package com.example.uipractice.practice

import android.os.Bundle
import android.text.InputType
import android.text.method.PasswordTransformationMethod
import android.widget.EditText
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatEditText
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.uipractice.R

class pa14 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pa14)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


    // for to hide and show password
        val imageView=findViewById<ImageView>(R.id.eyeImage)
        val editTextView=findViewById<AppCompatEditText>(R.id.newPasswrod)
        imageView.setOnClickListener{
            imageView.isSelected=!imageView.isSelected
            if(imageView.isSelected){
                editTextView.transformationMethod = null
            }else{
                editTextView.transformationMethod = PasswordTransformationMethod.getInstance()
            }
        }


    // for to hide and show password
        val imageView2=findViewById<ImageView>(R.id.eyeImage2)
        val editTextView2=findViewById<AppCompatEditText>(R.id.newPasswrod2)
        imageView2.setOnClickListener{
            imageView2.isSelected=!imageView2.isSelected
            if(imageView2.isSelected){
                editTextView2.transformationMethod = null
            }else{
                editTextView2.transformationMethod = PasswordTransformationMethod.getInstance()
            }
        }

    }
}
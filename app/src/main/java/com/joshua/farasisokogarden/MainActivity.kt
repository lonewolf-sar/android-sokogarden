package com.joshua.farasisokogarden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity


import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        signin intent
        val signIn=findViewById<Button>(R.id.signIn)

        signIn.setOnClickListener {
            val signIn= Intent(applicationContext, SignIn::class.java)
            startActivity(signIn)


//            signup intent
            val signUp=findViewById<Button>(R.id.signup)

            signUp.setOnClickListener {
                val signUp= Intent(applicationContext,signUp::class.java)
                startActivity(signUp)
            }
        }
        //fetch progress
        val progressBar=findViewById<ProgressBar>(R.id.progressbar)
        val recyclerView=findViewById<RecyclerView>(R.id.recyclerView)
        val api="http://higgs.alwaysdata.net/api/getproducts"
        val helper= ApiHelper(applicationContext)
        helper.loadProducts(api,recyclerView,progressBar)
    }
}
package com.joshua.farasisokogarden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import com.loopj.android.http.RequestParams

class SignIn : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val signIn=findViewById<TextView>(R.id.sign_link)

        signIn.setOnClickListener {
            val signInLink= Intent( applicationContext, SignUp::class.java)
            startActivity(signInLink)
        }   //find the edittext by id
        val email=findViewById<EditText>(R.id.email)
        val password=findViewById<EditText>(R.id.password)
        val signInn=findViewById<Button>(R.id.signInn)






        signInn.setOnClickListener {
            val api="http://joshuakarbolo.alwaysdata.net/api/signin"
            //request params is a container used to collect the user details ,like form data in js
            val data= RequestParams()
            data.put("email",email.text.toString())
            data.put("password",password.text.toString().trim())

            //api helper delivers our data to api
            val helper= ApiHelper(applicationContext)
            helper.post_login(api,data)
        }
    }






}
//http://joshuakarbolo.alwaysdata.net/api/signup

//http://joshuakarbolo.alwaysdata.net/api/getproductdetails

//http://joshuakarbolo.alwaysdata.net/api/mpesa_payment

//http://joshuakarbolo.alwaysdata.net/api/signin
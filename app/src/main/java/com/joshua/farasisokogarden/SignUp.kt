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

class SignUp : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val signUp=findViewById<TextView>(R.id.signUplink)

        signUp.setOnClickListener {
            val signUp= Intent(applicationContext, SignIn::class.java)
            startActivity(signUp)
        }
        val email=findViewById<EditText>(R.id.email)
        val phone=findViewById<EditText>(R.id.phone)
        val user=findViewById<EditText>(R.id.user)
        val pass=findViewById<EditText>(R.id.pass)
        val signUpp=findViewById<Button>(R.id.signUp)


        signUpp.setOnClickListener {
            val api=" http://joshuakarbolo.alwaysdata.net/api/signup"
            val data= RequestParams()
            data.put("email",email.text.toString())
            data.put("pass",pass.text.toString())
            data.put("user",user.text.toString())
            data.put("phone",phone.text.toString().trim())

            val helper= ApiHelper(applicationContext)
            helper.post(api,data)
        }


    }
}
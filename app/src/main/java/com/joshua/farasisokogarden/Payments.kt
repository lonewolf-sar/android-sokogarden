package com.joshua.farasisokogarden

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.loopj.android.http.RequestParams

class Payments : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payments)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //retrieve entire product from main activity
        val productname=intent.getStringExtra("product_name")
        val productcost=intent.getIntExtra("product_cost",0)
        val productphoto=intent.getStringExtra("product_photo")
        val productdescription=intent.getStringExtra("product_description")
        //finding views by id
        val phone=findViewById<EditText>(R.id.number)
        val name=findViewById<TextView>(R.id.product_name)
        val cost=findViewById<TextView>(R.id.product_cost)
        val pay=findViewById<Button>(R.id.pay)
        val description=findViewById<TextView>(R.id.product_description)
        val photo=findViewById<ImageView>(R.id.product_photo)

        //update textview with values passed via intent
        name.text=productname
        cost.text="ksh $productcost"
        description.text=productdescription

        Glide.with(this)
            .load(productphoto)
            .centerCrop()
            .into(photo)

        pay.setOnClickListener {
            //set api endpoint
            val api="http://joshuakarbolo.alwaysdata.net/api/mpesa_payment "
            //create data using Request params
            val data= RequestParams()
            data.put("amount",productcost)//passed via intent
            data.put("phone",phone.text.toString())//Entered by user in phone endpoint

            //access api helper
            val helper= ApiHelper(applicationContext)
            //post data to api endpoint
            helper.post(api,data)
        }






    }
}
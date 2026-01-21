package com.example.collegeonlinecomplaintapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import com.google.firebase.database.DatabaseReference

class details : AppCompatActivity() {
    var name: String? = null
    var material: String? = null
    var manifacute: String? = null
    var origin: String? = null
    var weight: String? = null
    var rating: String? = null
    var demi: String? = null
    var price: String? = null

    var ref: DatabaseReference? = null
    var username: String? = null
    var usermobile: String? = null
    var useremail: String? = null
    var useraddress: String? = null
    var url: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)

        val txtproname = findViewById<TextView>(R.id.txtname)
        val txtmaterial = findViewById<TextView>(R.id.txtmaterial)
        val txtaddress = findViewById<TextView>(R.id.txtmanifacture)

        val txtarea = findViewById<TextView>(R.id.txtorigin)
        val txtwight = findViewById<TextView>(R.id.txtweigth)
        val txtrating = findViewById<TextView>(R.id.txtrating)



        val image = findViewById<ImageView>(R.id.image1)
        val bundle = intent.extras

        name = bundle?.getString("name")
        material = bundle?.getString("class")
        manifacute = bundle?.getString("department")
        origin = bundle?.getString("batch")
        weight = bundle?.getString("des")
        rating = bundle?.getString("location")
        demi = bundle?.getString("url")


        url = bundle?.getString("url")

        Glide.with(this@details).load(url).into(image)

        txtproname.setText("name:" + name)
        txtmaterial.setText("class: " + material)
        txtaddress.setText("department: " + manifacute)
        txtarea.setText("batch: " + origin)
        txtwight.setText("des: " + weight)
        txtrating.setText("location: " + rating)

//        txtprice.setText("Price: " + price)


    }
}
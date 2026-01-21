package com.example.collegeonlinecomplaintapp

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.preference.PreferenceManager
import android.widget.ImageView
import android.widget.TextView
import com.google.firebase.database.DatabaseReference

class detailsfeedback : AppCompatActivity() {


    var sname: String? = null
    var myclass: String? = null
    var dept: String? = null
    var enterfeedback: String? = null
    var hodname: String? = null
    var teachername: String? = null


    var ref: DatabaseReference? = null
    var username: String? = null
    var usermobile: String? = null
    var useremail: String? = null
    var useraddress: String? = null
    var url: String? = null

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detailsfeedback)
        val txtproname = findViewById<TextView>(R.id.txtname)
        val txtmaterial = findViewById<TextView>(R.id.txtmaterial)
        val txtaddress = findViewById<TextView>(R.id.txtmanifacture)

        val txtarea = findViewById<TextView>(R.id.txtorigin)
        val txtwight = findViewById<TextView>(R.id.txtweigth)
        val txtrating = findViewById<TextView>(R.id.txtrating)


        val image = findViewById<ImageView>(R.id.image1)

        val mSharedPreference = PreferenceManager.getDefaultSharedPreferences(baseContext)
        val value = mSharedPreference.getString("user-email", "DEFAULT")

        val bundle = intent.extras




        sname = bundle?.getString("name")
        myclass = bundle?.getString("class")
        dept   = bundle?.getString("dept")
        enterfeedback = bundle?.getString("enter-feedback")
        hodname = bundle?.getString("hodname")
        teachername = bundle?.getString("teacher name")



        txtproname.setText("name:" + sname)
        txtmaterial.setText("class: " + myclass)
        txtaddress.setText("dept: " + dept)
        txtarea.setText("enter-feedback: " + enterfeedback)
        txtwight.setText("hodname: " + hodname)
        txtrating.setText("teacher name: " + teachername)

    }
}
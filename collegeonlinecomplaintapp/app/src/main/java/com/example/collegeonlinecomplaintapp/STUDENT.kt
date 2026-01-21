package com.example.collegeonlinecomplaintapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.google.android.material.bottomnavigation.BottomNavigationView

class STUDENT : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student)

        val bottom = findViewById<BottomNavigationView>(R.id.bottom)

        bottom.setOnNavigationItemSelectedListener {
            when(it.itemId)
            {


                R.id.shop ->
                {

                    val i = Intent(applicationContext,department::class.java)
                    startActivity(i)
                    true

                }


                R.id.feedback ->
                {

                    Toast.makeText(applicationContext,"Upload Complaint", Toast.LENGTH_LONG).show()
                    val i = Intent(applicationContext,Uploadstudentcompalint::class.java)
                    startActivity(i)
                    true
                }
                R.id.showre ->
                {

                    Toast.makeText(applicationContext,"Add feedback", Toast.LENGTH_LONG).show()
                    val i = Intent(applicationContext,addfeedback::class.java)
                    startActivity(i)

                    true
                }




                else -> {false}
            }
        }

    }
}
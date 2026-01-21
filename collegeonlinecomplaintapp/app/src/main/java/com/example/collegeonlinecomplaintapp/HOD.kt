package com.example.collegeonlinecomplaintapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.google.android.material.bottomnavigation.BottomNavigationView

class HOD : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hod)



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

                    Toast.makeText(applicationContext,"show complaint",Toast.LENGTH_LONG).show()
                    val i = Intent(applicationContext,showcomplaint::class.java)
                    startActivity(i)
                    true
                }
                R.id.showre ->
                {

                    Toast.makeText(applicationContext,"show feedback",Toast.LENGTH_LONG).show()
                    val i = Intent(applicationContext,showfeedback::class.java)
                    startActivity(i)
                    true
                }




                else -> {false}
            }
        }

    }
}
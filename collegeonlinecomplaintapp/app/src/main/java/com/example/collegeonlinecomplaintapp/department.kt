package com.example.collegeonlinecomplaintapp

import android.R.attr.name
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.collegeonlinecomplaintapp.databinding.ActivityDepartmentBinding


class department : AppCompatActivity() {

    private lateinit var binding: ActivityDepartmentBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDepartmentBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        val img1 = binding.computer
        val img2 = binding.civil
        val img3 = binding.mechanical
        val img4 = binding.electronics


        img1.setOnClickListener {
            Toast.makeText(applicationContext,"Computer Engineer department selected", Toast.LENGTH_LONG).show()

            val sharedPreferences = getSharedPreferences("MySharedPref", MODE_PRIVATE)
            val myEdit = sharedPreferences.edit()
            myEdit.putString("dept", "Computer")
            myEdit.commit()
            myEdit.apply()
        }
        img2.setOnClickListener {
            Toast.makeText(applicationContext,"Civil Engineer department selected", Toast.LENGTH_LONG).show()
            val sharedPreferences = getSharedPreferences("MySharedPref", MODE_PRIVATE)
            val myEdit = sharedPreferences.edit()
            myEdit.putString("dept", "Civil")
            myEdit.commit()
            myEdit.apply()
        }
        img3.setOnClickListener {
            Toast.makeText(applicationContext,"Mechanical Engineer department selected", Toast.LENGTH_LONG).show()
            val sharedPreferences = getSharedPreferences("MySharedPref", MODE_PRIVATE)
            val myEdit = sharedPreferences.edit()
            myEdit.putString("dept", "Mechanical")
            myEdit.commit()
            myEdit.apply()
        }
        img4.setOnClickListener {
            Toast.makeText(applicationContext,"Electronics Engineer department selected", Toast.LENGTH_LONG).show()
            val sharedPreferences = getSharedPreferences("MySharedPref", MODE_PRIVATE)
            val myEdit = sharedPreferences.edit()
            myEdit.putString("dept", "Electronics")
            myEdit.commit()
            myEdit.apply()
        }
    }
}
package com.example.collegeonlinecomplaintapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.collegeonlinecomplaintapp.databinding.ActivityMyhomeBinding

class myhome : AppCompatActivity() {
    private lateinit var binding: ActivityMyhomeBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMyhomeBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        val img1 = binding.client
        val img2 = binding.owner



        img1.setOnClickListener {
            val intent = Intent(applicationContext,MainActivity::class.java)
            startActivity(intent)
        }
        img2.setOnClickListener {
            val intent = Intent(applicationContext,Student_login::class.java)
            startActivity(intent)
        }

    }
}
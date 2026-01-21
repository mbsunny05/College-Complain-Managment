package com.example.collegeonlinecomplaintapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import com.google.firebase.database.FirebaseDatabase

class addfeedback : AppCompatActivity() {

    var name: EditText?=null
    var Class: EditText?=null
    var dept: EditText?=null
    var feedback: EditText?=null
    var hodname: EditText?=null
    var teachername: EditText?=null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_addfeedback)

        name = findViewById<EditText>(R.id.name)
        Class = findViewById<EditText>(R.id.Class)
        dept = findViewById<EditText>(R.id.dept)
        feedback = findViewById<EditText>(R.id.feedback)
        hodname = findViewById<EditText>(R.id.hodname)
        teachername = findViewById<EditText>(R.id.teachername)
    }


    fun UploadData(view: View?) {
        val sname = name!!.text.toString()
        val Class = Class!!.text.toString()
        val dept = dept!!.text.toString()
        val myfeedback = feedback!!.text.toString()
        val hodname = hodname!!.text.toString()
        val teachername = teachername!!.text.toString()






        val data = FirebaseDatabase.getInstance().reference.child("complaint")
        //val service = service(category,name,description,price)

        val feedback = feedback(sname,Class,dept,myfeedback,hodname,teachername)
        data.push().setValue(feedback)

        Toast.makeText(applicationContext,"Feedback Uploaded Sucessfully", Toast.LENGTH_LONG).show()



    }
}



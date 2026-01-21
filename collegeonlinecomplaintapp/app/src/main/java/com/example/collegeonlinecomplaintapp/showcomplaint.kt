package com.example.collegeonlinecomplaintapp

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.Query
import com.google.firebase.database.ValueEventListener

class showcomplaint : AppCompatActivity() {
    private var database: FirebaseDatabase? = null
    private var ref: DatabaseReference? = null

    private var adapter:OurAdapter?=null
    private var list: ArrayList<MyComplaint>? = null

   // var searchView: SearchView? = null

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_showcomplaint)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerview)
        recyclerView.setHasFixedSize(true)
        recyclerView.layoutManager = LinearLayoutManager(this)

        list = ArrayList()
        val sh1 = getSharedPreferences("MySharedPref", MODE_PRIVATE)
        var dept = sh1.getString("dept", "")

        Toast.makeText(applicationContext, dept, Toast.LENGTH_LONG).show()



        database = FirebaseDatabase.getInstance()


        val mDatabaseRef = FirebaseDatabase.getInstance().getReference("clgcomplaint")

        val query: Query = mDatabaseRef.orderByChild("dept").equalTo(dept)

        query.addValueEventListener(object : ValueEventListener {
            @SuppressLint("SuspiciousIndentation")
            override fun onDataChange(dataSnapshot: DataSnapshot) {

              //  print(dataSnapshot)


                for (data in dataSnapshot.children) {
                   // println(data)




                    val models: MyComplaint? = data.getValue(MyComplaint::class.java)
//                    println(models)
                       if (models != null) {
                        list!!.add(models)
                    }

                }

                adapter = OurAdapter(list,applicationContext)
                recyclerView.adapter = adapter

            }

            override fun onCancelled(databaseError: DatabaseError) {}
        })




    }






}
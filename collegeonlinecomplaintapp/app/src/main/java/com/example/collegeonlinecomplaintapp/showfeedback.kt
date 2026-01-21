package com.example.collegeonlinecomplaintapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.SearchView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener


class showfeedback : AppCompatActivity() {

    var ref: DatabaseReference? = null
    var list: ArrayList<feedback>? = null
    private var listener: MyAdapter.RecyclerViewClickListener? = null

    var recyclerView: RecyclerView? = null

   // var searchView: SearchView? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_showfeedback)

        ref = FirebaseDatabase.getInstance().reference.child("complaint")
        recyclerView = findViewById(R.id.recyclerview)
       // searchView = findViewById(R.id.searchview)

    }

    override fun onStart() {
        super.onStart()

        if (ref != null) {
            ref!!.addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    if (snapshot.exists()) {
                        list = ArrayList()
                        for (ds in snapshot.children) {
                            list!!.add(ds.getValue(feedback::class.java)!!)
                        }
                        setOnClickListner()
                        val adapter = MyAdapter(list, listener)
                        recyclerView!!.adapter = adapter
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    Toast.makeText(this@showfeedback, "error", Toast.LENGTH_SHORT).show()
                }
            })
        }



    }

    private fun setOnClickListner() {
        listener = MyAdapter.RecyclerViewClickListener { v, position ->
            val intent = Intent(applicationContext, detailsfeedback::class.java)
            intent.putExtra("name", list!![position].sname)
            intent.putExtra("class",list!![position].myclass)
            intent.putExtra("dept",list!![position].dept)
            intent.putExtra("enter-feedback",list!![position].enterfeedback)
            intent.putExtra("hodname",list!![position].hodname)
            intent.putExtra("teacher name",list!![position].teachername)

            startActivity(intent)
        }
    }

    private fun search(s: String) {

        try{
            val mylist = ArrayList<feedback?>()
            for (`object` in list!!) {
                if (`object`!!.getTeachername().toLowerCase().contains(s.toLowerCase())) {
                    mylist.add(`object`)
                }
            }
            val adapter = MyAdapter(mylist,listener)
            recyclerView!!.adapter = adapter
        }catch (e:Exception){
            e.printStackTrace()
        }


    }


}

package com.example.collegeonlinecomplaintapp

import android.Manifest
import android.annotation.SuppressLint
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.location.Geocoder
import android.location.LocationManager
import android.media.ThumbnailUtils
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.provider.Settings
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.util.Locale

class Uploadstudentcompalint : AppCompatActivity() {


    var imageView: ImageView? = null


    var fusedLocationProviderClient: FusedLocationProviderClient? = null
    var lat: String? = null
    var log: String? = null

    var txtlocation: TextView? = null
    var result: TextView? = null
    var imageSize = 32
    var MY_PREFS_NAME = "MyPrefsFile"
    var address: String? = null

    var weather:kotlin.String? = null
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_uploadstudentcompalint)

        val btnlocation = findViewById<Button>(R.id.btnlocation)
//        txtlocation= findViewById<TextView>(R.id.location)
        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(this)




        btnlocation.setOnClickListener {

            getlocation()
        }


        val btn = findViewById<Button>(R.id.btnnext)

        btn.setOnClickListener {
            val intent = Intent(applicationContext,add::class.java)
            startActivity(intent)
        }

        imageView = findViewById(R.id.imageView2)

       val camera = findViewById<Button>(R.id.btnregister)


        camera.setOnClickListener {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                if (checkSelfPermission(Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
                    val cameraintent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                    startActivityForResult(cameraintent, 3)
                } else {
                    requestPermissions(
                        arrayOf(Manifest.permission.CAMERA),
                        100
                    )
                }
            }
        }



    }

    private fun getlocation() {
        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            // TODO: Consider calling
            //    ActivityCompat#requestPermissions
            // here to request the missing permissions, and then overriding
            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
            //                                          int[] grantResults)
            // to handle the case where the user grants the permission. See the documentation
            // for ActivityCompat#requestPermissions for more details.
            return
        }
        fusedLocationProviderClient!!.lastLocation.addOnSuccessListener { location ->
            if (location != null) {
                val geocoder = Geocoder(applicationContext, Locale.getDefault())
                try {
                    val addresses = geocoder.getFromLocation(location.latitude, location.longitude, 1)


                    lat = addresses!![0].latitude.toString()
                    log = addresses!![0].longitude.toString()
                    address = addresses!![0].getAddressLine(0)
                    val city = addresses!![0].locality

//                    txtlocation!!.setText(city.toString())


                    Toast.makeText(applicationContext,city.toString(), Toast.LENGTH_LONG).show()

                    val sharedPreferences = getSharedPreferences("MY_PREFS_NAME", MODE_PRIVATE)
                    val myEdit = sharedPreferences.edit()
                    myEdit.putString("address",city)

                    myEdit.apply()
                    myEdit.commit()




                } catch (e: IOException) {
                    e.printStackTrace()
                }
            }
        }

    }


    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 3) {
            var image = data!!.extras!!["data"] as Bitmap?
            val dimension = Math.min(image!!.width, image!!.height)
            image = ThumbnailUtils.extractThumbnail(image, dimension, dimension)
            imageView!!.setImageBitmap(image)
            image = Bitmap.createScaledBitmap(image, imageSize, imageSize, false)
            classifyImage(image)
        }
    }

    private fun classifyImage(bmp: Bitmap?) {
        if (Build.VERSION.SDK_INT >= 30) {
            if (!Environment.isExternalStorageManager()) {
                val getpermission = Intent()
                getpermission.action = Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION
                startActivity(getpermission)
            }
        }

        val bytes = ByteArrayOutputStream()
        bmp!!.compress(Bitmap.CompressFormat.JPEG,40,bytes)
        val filepath = Environment.getExternalStorageDirectory().absolutePath + File.separator + "test.jpeg"

        try {
            val f = File(filepath)
            f.createNewFile()
            val fo = FileOutputStream(f)
            fo.write(bytes.toByteArray())
            fo.close()
        }catch (e:Exception)
        {
            e.printStackTrace()
        }
    }
}
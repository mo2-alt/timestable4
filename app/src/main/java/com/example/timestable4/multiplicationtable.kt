package com.example.timestable4

import android.content.Intent
import android.os.Bundle
import android.os.PersistableBundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class multiplicationtable : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_multiplicationtable)

        class MainActivity : AppCompatActivity(){
            override fun onCreate(
                savedInstanceState: Bundle?,) {
                super.onCreate(savedInstanceState)
                enableEdgeToEdge()
                setContentView(R.layout.activity_main)
                //added variable to hold the multiplication button
                val multiplybtn = findViewById<Button>(R.id.multiplicationbutton)
                //added variable to hold users input
                val enternumber = findViewById<EditText>(R.id.enternumber)

                // added a listener to listen for when the button is clicked
                multiplybtn.setOnClickListener{
                    //get the number entered by the user
                    val enternumber = enternumber.text.toString()
                     //created a variable to hold the switch between
                    val Intent = Intent(packageContext=this,cls=multiplybtn::class.java)

                    /*when this is called, the3 current home page is closed and multiply page is opened */
                    startActivity(Intent)

                }



            }
        }










        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
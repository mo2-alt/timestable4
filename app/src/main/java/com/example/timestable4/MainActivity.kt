package com.example.timestable4

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //added a variable to hold the multiplication button
        val Multiply = findViewById<Button>(R.id.multiplicationbutton)
        //added variable to hold the users input
        val enternumber = findViewById<EditText>(R.id.enternumber)

        //added a listener to listen for  when the button is clicked
        Multiply.setOnClickListener {
            //get the number entered by user
            val enternumber = NumInput.text.toString()

            // created a variable to hold the switch between pages
            val Intent = Intent(pageContext = this, cls = Multiply::class.java)

            //pass the number to next activity
            val NumberentEred = null
            Intent.putExtra(name = "tablenumber", value = NumberentEred)
            /*when this is called, the current/home page is closed and the multiply page is opened*/
            startActivity(Intent)


        }








        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }


}





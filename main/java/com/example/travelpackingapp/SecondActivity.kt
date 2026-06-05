package com.example.travelpackingapp

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)

        val btnDisplay=findViewById<Button>(R.id.btnDisplay)
        val btnQuantity=findViewById<Button>(R.id.btnQuantity)
        val btnBack=findViewById<Button>(R.id.btnBack)
        val txtOutput=findViewById<TextView>(R.id.txtOutput)

        //DISPLAY FULL PACKING LIST BUTTON
        btnDisplay.setOnClickListener {
            var output=""

            for (i in 0 until MainActivity.itemArray.size){
                //Correct use of multi-line string(three quotes at the start and the end)
                output+="""
                    item:${MainActivity.itemArray[i]}
                    Category:${MainActivity.categoryArray[i]}
                    Quantity:${MainActivity.quantityArray[i]}
                    Comments:${MainActivity.commentsArray[i]}
                    
                    """.trimIndent()
                output+="\n\n"
            }
            txtOutput.text=output

            Log.d("Packing_APP","Display full packing list")
        }

        //FILTERED QUANTITY BUTTON(Displays items with quantity>=2)
        btnQuantity.setOnClickListener {

            var output = ""

            //Using a safe loop range that works with your ArrayList setup
            for (i in 0 until MainActivity.quantityArray.size) {

                //Convert the text string into a whole number so we can do math check
                val qty = MainActivity.quantityArray[i].toIntOrNull()?:0

                if (qty >= 2) {
                    output += "${MainActivity.itemArray[i]} - Quantity: ${MainActivity.quantityArray[i]}\n"
                }
            }
            txtOutput.text = output

            Log.d("PACKING APP", "Displayed quantity>=2")
        }

                    btnBack.setOnClickListener {
            finish()


        }
    }
}
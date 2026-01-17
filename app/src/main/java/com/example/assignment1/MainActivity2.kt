package com.example.assignment1

import android.os.Bundle
import android.content.Intent
import android.app.Activity
import android.provider.ContactsContract
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.animation.defaultDecayAnimationSpec
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity2 : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        val c1=findViewById<androidx.cardview.widget.CardView>(R.id.cv1)
        val c2=findViewById<androidx.cardview.widget.CardView>(R.id.cv2)
        val c3=findViewById<androidx.cardview.widget.CardView>(R.id.cv3)
        val c4=findViewById<androidx.cardview.widget.CardView>(R.id.cv4)
        val c5=findViewById<androidx.cardview.widget.CardView>(R.id.cv5)
        val c6=findViewById<androidx.cardview.widget.CardView>(R.id.cv6)
        val phone=findViewById<Button>(R.id.phone)
        phone.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            startActivity(intent)
        }

        c1.setOnClickListener {
            val intent = Intent(this, cv1::class.java)
            startActivity(intent)
        }
        c2.setOnClickListener {
            val intent = Intent(this, cv2::class.java)
            startActivity(intent)
        }
        c3.setOnClickListener {
            val intent = Intent(this, cv3::class.java)
            startActivity(intent)
        }
        c4.setOnClickListener {
            val intent = Intent(this, cv4::class.java)
            startActivity(intent)
        }
        c5.setOnClickListener {
            val intent = Intent(this, cv5::class.java)
            startActivity(intent)
        }
        c6.setOnClickListener {
            val intent = Intent(this, cv6::class.java)
            startActivity(intent)
        }

    }
}
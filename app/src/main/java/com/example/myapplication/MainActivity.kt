package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var btnCircle: Button
    private lateinit var btnSquare: Button
    private lateinit var btnTriangle: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnCircle = findViewById(R.id.btnCircle)
        btnSquare = findViewById(R.id.btnSquare)
        btnTriangle = findViewById(R.id.btnTriangle)

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, CircleFragment())
            .commit()

        btnCircle.setOnClickListener {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, CircleFragment())
                .commit()
        }

        btnSquare.setOnClickListener {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, SquareFragment())
                .commit()
        }

        btnTriangle.setOnClickListener {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, TriangleFragment())
                .commit()
        }
    }

    override fun onStart() {
        super.onStart()
        Toast.makeText(this, "onStart", Toast.LENGTH_SHORT).show()
    }

    override fun onResume() {
        super.onResume()
        Toast.makeText(this, "onResume", Toast.LENGTH_SHORT).show()
    }

    override fun onPause() {
        super.onPause()
        Toast.makeText(this, "onPause", Toast.LENGTH_SHORT).show()
    }
}
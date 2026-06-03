package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment

class TriangleFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(
            R.layout.fragment_triangle,
            container,
            false
        )

        val etBase = view.findViewById<EditText>(R.id.etBase)
        val etHeight = view.findViewById<EditText>(R.id.etHeight)
        val tvResult = view.findViewById<TextView>(R.id.tvResult)
        val btnCalculate = view.findViewById<Button>(R.id.btnCalculate)

        btnCalculate.setOnClickListener {

            if (etBase.text.toString().isNotEmpty() &&
                etHeight.text.toString().isNotEmpty()) {

                val base = etBase.text.toString().toDouble()
                val height = etHeight.text.toString().toDouble()

                val area = (base * height) / 2

                tvResult.text =
                    "Площа = %.2f".format(area)
            }
            else {
                tvResult.text = "Заповніть усі поля"
            }
        }


        return view
    }
}
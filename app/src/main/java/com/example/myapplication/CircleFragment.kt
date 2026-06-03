package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment

class CircleFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(
            R.layout.fragment_circle,
            container,
            false
        )

        val etRadius = view.findViewById<EditText>(R.id.etRadius)
        val tvResult = view.findViewById<TextView>(R.id.tvResult)
        val btnCalculate = view.findViewById<Button>(R.id.btnCalculate)

        btnCalculate.setOnClickListener {

            if (etRadius.text.toString().isNotEmpty()) {

                val radius = etRadius.text.toString().toDouble()

                val area = Math.PI * radius * radius

                tvResult.text =
                    "Площа = %.2f".format(area)

            } else {

                tvResult.text =
                    "Введіть радіус"

            }
        }

        return view
    }
}
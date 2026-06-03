package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment

class SquareFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(
            R.layout.fragment_square,
            container,
            false
        )

        val etSide = view.findViewById<EditText>(R.id.etSide)
        val tvResult = view.findViewById<TextView>(R.id.tvResult)
        val btnCalculate = view.findViewById<Button>(R.id.btnCalculate)

        btnCalculate.setOnClickListener {

            if (etSide.text.toString().isNotEmpty()) {

                val side = etSide.text.toString().toDouble()

                val area = side * side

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
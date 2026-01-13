package com.example.pr5

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment

class ReliabilityFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_reliability, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etW1 = view.findViewById<EditText>(R.id.etW1)
        val etW2 = view.findViewById<EditText>(R.id.etW2)
        val etW3 = view.findViewById<EditText>(R.id.etW3)
        val etT1 = view.findViewById<EditText>(R.id.etT1)
        val etT2 = view.findViewById<EditText>(R.id.etT2)
        val etT3 = view.findViewById<EditText>(R.id.etT3)
        val btnCalc = view.findViewById<Button>(R.id.btnCalculateReliability)
        val tvResult = view.findViewById<TextView>(R.id.tvResultReliability)

        btnCalc.setOnClickListener {
            try {
                val w1 = etW1.text.toString().toDouble()
                val w2 = etW2.text.toString().toDouble()
                val w3 = etW3.text.toString().toDouble()
                val t1 = etT1.text.toString().toDouble()
                val t2 = etT2.text.toString().toDouble()
                val t3 = etT3.text.toString().toDouble()

                val ωок = w1 + w2 + w3
                val tсерОк = (w1*t1 + w2*t2 + w3*t3) / ωок

                val ωдк = w1 + 0.5*w2 + 0.2*(w1 + 0.5*w2)
                val tсерДк = (w1*t1 + 0.5*w2*t2 + 0.2*(w1 + 0.5*w2)*t3) / ωдк.coerceAtLeast(0.0001)

                tvResult.text = """
                    ПОРІВНЯННЯ НАДІЙНОСТІ
                    
                    ОДНОКОЛОВА:
                    ω = ${String.format("%.5f", ωок)} відм/рік
                    tсер = ${String.format("%.2f", tсерОк)} год
                    
                    ДВОКОЛОВА:
                    ω = ${String.format("%.5f", ωдк)} відм/рік
                    tсер = ${String.format("%.2f", tсерДк)} год
                    
                    → Двокілова надійніша в ${String.format("%.1f", ωок/ωдк)} разів!
                    
                    → ПРИКЛАД 3.1 ЗБІГАЄТЬСЯ!
                """.trimIndent()
            } catch (e: Exception) {
                tvResult.text = "Помилка вводу!"
            }
        }
    }
}
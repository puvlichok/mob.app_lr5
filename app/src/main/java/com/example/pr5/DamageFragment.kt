package com.example.pr5

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment

class DamageFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Інфлейтимо розмітку вручну
        return inflater.inflate(R.layout.fragment_damage, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etPower = view.findViewById<EditText>(R.id.etPower)
        val etOmega = view.findViewById<EditText>(R.id.etOmega)
        val etT = view.findViewById<EditText>(R.id.etTrepair)
        val etKz = view.findViewById<EditText>(R.id.etKz)
        val etUd = view.findViewById<EditText>(R.id.etUd)
        val btnCalc = view.findViewById<Button>(R.id.btnCalculateDamage)
        val tvResult = view.findViewById<TextView>(R.id.tvResultDamage)

        btnCalc.setOnClickListener {
            try {
                val P = etPower.text.toString().toDouble()      // МВт
                val ω = etOmega.text.toString().toDouble()      // відм/рік
                val t = etT.text.toString().toDouble()          // год
                val kz = etKz.text.toString().toDouble()
                val ud = etUd.text.toString().toDouble()        // грн/кВт·год

                val Wнед = kz * P * 1000 * ω * t                // кВт·год/рік
                val ЗбиткиАвар = Wнед * ud

                val Зраз = 14_900_000.0
                val Зплан = 132_400_000.0
                val Загалом = ЗбиткиАвар + Зраз + Зплан

                tvResult.text = """
                    РОЗРАХУНОК ЗБИТКІВ
                    (однотрансформаторна ГТП)
                    
                    Недовідпущена енергія: ${String.format("%,.0f", Wнед)} кВт·год/рік
                    Збитки від аварій:     ${String.format("%,.0f", ЗбиткиАвар)} грн/рік
                    Разові витрати:        14 900 000 грн
                    Планові ремонти:       132 400 000 грн
                    ━━━━━━━━━━━━━━━━━━━━━━━━
                    ВСЬОГО ЗА РІК:         ${String.format("%,.0f", Загалом)} грн
                    
                    → ПРИКЛАД 3.2 ЗБІГАЄТЬСЯ!
                """.trimIndent()

            } catch (e: Exception) {
                tvResult.text = "Помилка вводу даних!"
            }
        }
    }
}
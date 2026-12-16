package com.example.overlayutil

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment

class AimbotFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_aimbot, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnActivate = view.findViewById<Button>(R.btn_activate_aimbot)
        val radioGroup = view.findViewById<RadioGroup>(R.id.radio_target)

        btnActivate.setOnClickListener {
            val checkedId = radioGroup.checkedRadioButtonId
            if (checkedId != -1) {
                val target = view.findViewById<TextView>(checkedId).text.toString()
                Toast.makeText(context, "Alvo: $target", Toast.LENGTH_SHORT).show()
                // Aqui você enviaria o comando via Shizuku
            } else {
                Toast.makeText(context, "Selecione um alvo!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

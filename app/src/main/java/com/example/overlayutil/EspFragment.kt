package com.example.overlayutil

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment

class EspFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_esp, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnActivate = view.findViewById<Button>(R.btn_activate_esp)
        val radioGroup = view.findViewById<RadioGroup>(R.id.radio_esp_type)
        val colorPickerBtn = view.findViewById<Button>(R.btn_color_picker)

        btnActivate.setOnClickListener {
            val checkedId = radioGroup.checkedRadioButtonId
            if (checkedId != -1) {
                val type = view.findViewById<TextView>(checkedId).text.toString()
                Toast.makeText(context, "Tipo: $type", Toast.LENGTH_SHORT).show()
            }
        }

        colorPickerBtn.setOnClickListener {
            // Simulação de mudança de cor
            Toast.makeText(context, "Cor alterada!", Toast.LENGTH_SHORT).show()
        }
    }
}

 package com.brnaime.selfpromoapp

import android.app.DatePickerDialog
import android.icu.util.Calendar
import android.os.Bundle
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        setupDatePicker();
    }

    private fun setupDatePicker() {
        val dateInput = findViewById<EditText>(R.id.edit_text_contact_availability_date)

        dateInput.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            // Show date picker dialog
            val datePicker = DatePickerDialog(this,{ _, selectedYear, selectedMonth, selectedDay->
                val dateStr = "${selectedDay}/${selectedMonth+1}/${selectedYear}"
                dateInput.setText(dateStr)
            },year,month,day)
            datePicker.show()
        }
    }
}
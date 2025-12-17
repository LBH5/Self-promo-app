 package com.brnaime.selfpromoapp

import android.app.DatePickerDialog
import android.content.Intent
import android.icu.util.Calendar
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.brnaime.selfpromoapp.databinding.ActivityMainBinding

 class MainActivity : AppCompatActivity() {

     private lateinit var binding: ActivityMainBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        setupDatePicker();
        binding.buttonPreview.setOnClickListener {
            onPreviewBtnClicked()
        }
    }

    private fun onPreviewBtnClicked() {
        val contactName = binding.editTextContactName.text.toString()
        val contactNumber = binding.editTextContactNumber.text.toString()
        val displayName = binding.editTextDisplayName.text.toString()
        val includeJunior = binding.checkBoxJunior.isChecked
        val jobTitle = binding.spinnerJobTitle.selectedItem?.toString()
        val immediateStart =  binding.checkBoxImmediateStart.isChecked
        val startDate = binding.editTextContactAvailabilityDate.text.toString()

        val previewMessageIntent = Intent(this, PreviewActivity::class.java)
        startActivity(previewMessageIntent)
    }

    private fun setupDatePicker() {
        binding.editTextContactAvailabilityDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            // Show date picker dialog
            val datePicker = DatePickerDialog(this,{ _, selectedYear, selectedMonth, selectedDay->
                val dateStr = "${selectedDay}/${selectedMonth+1}/${selectedYear}"
                binding.editTextContactAvailabilityDate.setText(dateStr)
            },
                year,
                month,
                day)
            datePicker.show()
        }
    }
}
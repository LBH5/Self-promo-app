 package com.brnaime.selfpromoapp

import android.app.DatePickerDialog
import android.content.Intent
import android.icu.util.Calendar
import android.os.Bundle
import android.widget.ArrayAdapter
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
        val spinnerValues: List<String> = listOf("Student Intern","Android Engineer","Backend Engineer","DevOps Engineer")
        val spinnerAdapter = ArrayAdapter<String>(this,android.R.layout.simple_spinner_dropdown_item,spinnerValues)
        binding.spinnerJobTitle.adapter = spinnerAdapter

    }

    private fun onPreviewBtnClicked() {
        val message = Message(
            contactName = binding.editTextContactName.text.toString(),
            contactNumber = binding.editTextContactNumber.text.toString(),
            displayName = binding.editTextDisplayName.text.toString(),
            includeJunior = binding.checkBoxJunior.isChecked,
            immediateStart =  binding.checkBoxImmediateStart.isChecked,
            jobTitle = binding.spinnerJobTitle.selectedItem?.toString(),
            startDate = binding.editTextContactAvailabilityDate.text.toString()
        )
        val previewMessageIntent = Intent(this, PreviewActivity::class.java)
        previewMessageIntent.putExtra("Message",message)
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
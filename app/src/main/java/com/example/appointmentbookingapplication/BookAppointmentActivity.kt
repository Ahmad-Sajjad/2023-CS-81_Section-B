package com.example.appointmentbookingapplication

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.util.*

class BookAppointmentActivity : AppCompatActivity() {

    private lateinit var fullNameEditText: EditText
    private lateinit var phoneEditText: EditText
    private lateinit var emailEditText: EditText
    private lateinit var appointmentTypeSpinner: Spinner
    private lateinit var datePickerButton: Button
    private lateinit var timePickerButton: Button
    private lateinit var genderRadioGroup: RadioGroup
    private lateinit var termsCheckBox: CheckBox
    private lateinit var confirmBookingButton: Button

    private var selectedDate = ""
    private var selectedTime = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_appointment)

        fullNameEditText = findViewById(R.id.fullNameEditText)
        phoneEditText = findViewById(R.id.phoneEditText)
        emailEditText = findViewById(R.id.emailEditText)
        appointmentTypeSpinner = findViewById(R.id.appointmentTypeSpinner)
        datePickerButton = findViewById(R.id.datePickerButton)
        timePickerButton = findViewById(R.id.timePickerButton)
        genderRadioGroup = findViewById(R.id.genderRadioGroup)
        termsCheckBox = findViewById(R.id.termsCheckBox)
        confirmBookingButton = findViewById(R.id.confirmBookingButton)

        datePickerButton.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePickerDialog = DatePickerDialog(this, { _, yearSelected, monthOfYear, dayOfMonth ->
                selectedDate = "$dayOfMonth/${monthOfYear + 1}/$yearSelected"
                datePickerButton.text = selectedDate
            }, year, month, day)
            datePickerDialog.show()
        }

        timePickerButton.setOnClickListener {
            val calendar = Calendar.getInstance()
            val hour = calendar.get(Calendar.HOUR_OF_DAY)
            val minute = calendar.get(Calendar.MINUTE)

            val timePickerDialog = TimePickerDialog(this, { _, hourOfDay, minuteOfHour ->
                selectedTime = String.format(Locale.getDefault(), "%02d:%02d", hourOfDay, minuteOfHour)
                timePickerButton.text = selectedTime
            }, hour, minute, true)
            timePickerDialog.show()
        }

        confirmBookingButton.setOnClickListener {
            if (validateInputs()) {
                val intent = Intent(this, ConfirmationActivity::class.java).apply {
                    putExtra("FULL_NAME", fullNameEditText.text.toString())
                    putExtra("PHONE", phoneEditText.text.toString())
                    putExtra("EMAIL", emailEditText.text.toString())
                    putExtra("APPOINTMENT_TYPE", appointmentTypeSpinner.selectedItem.toString())
                    putExtra("DATE", selectedDate)
                    putExtra("TIME", selectedTime)
                    val selectedGenderId = genderRadioGroup.checkedRadioButtonId
                    val gender = findViewById<RadioButton>(selectedGenderId)?.text.toString()
                    putExtra("GENDER", gender)
                }
                startActivity(intent)
            }
        }
    }

    private fun validateInputs(): Boolean {
        if (fullNameEditText.text.trim().isEmpty()) {
            Toast.makeText(this, getString(R.string.err_name_empty), Toast.LENGTH_SHORT).show()
            return false
        }
        if (phoneEditText.text.trim().isEmpty()) {
            Toast.makeText(this, getString(R.string.err_phone_empty), Toast.LENGTH_SHORT).show()
            return false
        }
        if (emailEditText.text.trim().isEmpty()) {
            Toast.makeText(this, getString(R.string.err_email_empty), Toast.LENGTH_SHORT).show()
            return false
        }
        if (selectedDate.isEmpty()) {
            Toast.makeText(this, getString(R.string.err_date_empty), Toast.LENGTH_SHORT).show()
            return false
        }
        if (selectedTime.isEmpty()) {
            Toast.makeText(this, getString(R.string.err_time_empty), Toast.LENGTH_SHORT).show()
            return false
        }
        if (genderRadioGroup.checkedRadioButtonId == -1) {
            Toast.makeText(this, getString(R.string.err_gender_empty), Toast.LENGTH_SHORT).show()
            return false
        }
        if (!termsCheckBox.isChecked) {
            Toast.makeText(this, getString(R.string.err_terms_not_accepted), Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }
}
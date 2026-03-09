package com.example.appointmentbookingapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ConfirmationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmation)

        val name = intent.getStringExtra("FULL_NAME") ?: ""
        val phone = intent.getStringExtra("PHONE") ?: ""
        val email = intent.getStringExtra("EMAIL") ?: ""
        val type = intent.getStringExtra("APPOINTMENT_TYPE") ?: ""
        val date = intent.getStringExtra("DATE") ?: ""
        val time = intent.getStringExtra("TIME") ?: ""
        val gender = intent.getStringExtra("GENDER") ?: ""

        findViewById<TextView>(R.id.confNameTextView).text = getString(R.string.conf_name, name)
        findViewById<TextView>(R.id.confPhoneTextView).text = getString(R.string.conf_phone, phone)
        findViewById<TextView>(R.id.confEmailTextView).text = getString(R.string.conf_email, email)
        findViewById<TextView>(R.id.confTypeTextView).text = getString(R.string.conf_type, type)
        findViewById<TextView>(R.id.confDateTextView).text = getString(R.string.conf_date, date)
        findViewById<TextView>(R.id.confTimeTextView).text = getString(R.string.conf_time, time)
        findViewById<TextView>(R.id.confGenderTextView).text = getString(R.string.conf_gender, gender)

        findViewById<Button>(R.id.homeButton).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}
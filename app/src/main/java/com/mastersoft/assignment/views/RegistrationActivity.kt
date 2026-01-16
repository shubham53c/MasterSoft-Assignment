package com.mastersoft.assignment.views

import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.datepicker.MaterialDatePicker
import com.mastersoft.assignment.R
import com.mastersoft.assignment.view_models.RegistrationViewModel
import com.mastersoft.assignment.databinding.ActivityRegistrationBinding
import com.mastersoft.assignment.entities.User
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone
import java.util.Date

class RegistrationActivity : AppCompatActivity() {
    private val regViewModel: RegistrationViewModel by viewModels()
    private lateinit var binding: ActivityRegistrationBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityRegistrationBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.editTextDob.setOnClickListener { showDatePicker() }
        binding.buttonRegister.setOnClickListener { onRegister() }
        bindToViewModel()
    }

    private fun showDatePicker() {
        // Create a MaterialDatePicker builder
        val datePicker = MaterialDatePicker.Builder.datePicker()
            .setTitleText("Select Date of Birth")
            // You can set a default selection, e.g., today
            .setSelection(MaterialDatePicker.todayInUtcMilliseconds())
            .build()

        // Set up a listener for when the user confirms the date
        datePicker.addOnPositiveButtonClickListener { selectedDateInMillis ->
            // The selectedDateInMillis is in UTC. We need to format it to a readable string.

            // Create a formatter
            val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

            // The picker returns a UTC timestamp. To avoid timezone issues,
            // we explicitly set the timezone to UTC for formatting.
            sdf.timeZone = TimeZone.getTimeZone("UTC")

            // Format the date and set it to the EditText
            val formattedDate = sdf.format(Date(selectedDateInMillis))
            binding.editTextDob.setText(formattedDate)
        }

        // Show the date picker
        datePicker.show(supportFragmentManager, "DATE_PICKER_TAG")
    }

    private fun bindToViewModel() {
        regViewModel.registerResult.observe(this) { result ->
            result.onSuccess {
                Toast.makeText(this, "Registration successful!", Toast.LENGTH_SHORT).show()
                finish()
            }
            result.onFailure {
                Toast.makeText(
                    this,
                    it.message ?: "Registration failed",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun onRegister() {
        if (!validateForm()) return
        val user = User(
            fullName = binding.editTextName.text?.trim().toString(),
            email = binding.editTextEmail.text?.trim().toString(),
            password = binding.editTextPassword.text?.trim().toString(),
            dateOfBirth = binding.editTextDob.text?.trim().toString(),
            mobileNumber = binding.editTextMobile.text?.trim().toString()
        )
        regViewModel.registerUser(user)
    }

    private fun clearErrors() {
        binding.textFieldName.error = null
        binding.textFieldMobile.error = null
        binding.textFieldEmail.error = null
        binding.textFieldDob.error = null
        binding.textFieldPassword.error = null
    }


    private fun validateForm(): Boolean {
        clearErrors()

        val name = binding.editTextName.text.toString().trim()
        val mobile = binding.editTextMobile.text.toString().trim()
        val email = binding.editTextEmail.text.toString().trim()
        val dob = binding.editTextDob.text.toString().trim()
        val password = binding.editTextPassword.text.toString().trim()

        if (name.isEmpty()) {
            binding.textFieldName.error = "Please enter full name"
            binding.editTextName.requestFocus()
            return false
        }

        if (mobile.isEmpty() || mobile.length != 10) {
            binding.textFieldMobile.error = "Enter valid 10-digit mobile number"
            binding.editTextMobile.requestFocus()
            return false
        }

        if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.textFieldEmail.error = "Enter valid email address"
            binding.editTextEmail.requestFocus()
            return false
        }

        if (dob.isEmpty()) {
            binding.textFieldDob.error = "Please select date of birth"
            binding.editTextDob.requestFocus()
            return false
        }

        if (password.length < 6) {
            binding.textFieldPassword.error = "Password must be at least 6 characters"
            binding.editTextPassword.requestFocus()
            return false
        }

        return true
    }

}
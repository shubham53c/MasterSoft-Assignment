package com.mastersoft.assignment.views

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.mastersoft.assignment.R
import com.mastersoft.assignment.databinding.ActivityMainBinding
import com.mastersoft.assignment.view_models.LoginViewModel
import kotlin.getValue
import kotlin.onFailure
import kotlin.onSuccess

class MainActivity : AppCompatActivity() {
    private val loginViewModel: LoginViewModel by viewModels()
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
        binding.loginBtn.setOnClickListener { onLogin() }
        binding.registerBtn.setOnClickListener {
            startActivity(Intent(this, RegistrationActivity::class.java))
        }
        bindToViewModel()
    }

    private fun bindToViewModel() {
        loginViewModel.loginResult.observe(this) { result ->
            result.onSuccess { user ->
                finishAffinity()
                val intent = Intent(this, DashboardActivity::class.java)
                intent.putExtra(DashboardActivity.EXTRA_MESSAGE, user?.fullName)
                startActivity(intent)
            }
            result.onFailure {
                Toast.makeText(
                    this,
                    it.message ?: "Login failed",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun onLogin() {
        if (!validateForm()) return
        loginViewModel.loginUser(
            mobileNo = binding.editTextMobile.text?.trim().toString(),
            password = binding.editTextPassword.text?.trim().toString()
        )
    }

    private fun clearErrors() {
        binding.textFieldMobile.error = null
        binding.textFieldPassword.error = null
    }

    private fun validateForm(): Boolean {
        clearErrors()

        val mobile = binding.editTextMobile.text.toString().trim()
        val password = binding.editTextPassword.text.toString().trim()

        if (mobile.isEmpty() || mobile.length != 10) {
            binding.textFieldMobile.error = "Enter valid 10-digit mobile number"
            binding.editTextMobile.requestFocus()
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
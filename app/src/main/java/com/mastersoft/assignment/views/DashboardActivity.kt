package com.mastersoft.assignment.views

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.mastersoft.assignment.R
import com.mastersoft.assignment.databinding.ActivityDashboardBinding

class DashboardActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_MESSAGE = "USER_DETAILS"
    }
    private lateinit var binding: ActivityDashboardBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val userName = intent.getStringExtra(EXTRA_MESSAGE)
        binding.userDetails.text = "Welcome,\n$userName"
    }
}
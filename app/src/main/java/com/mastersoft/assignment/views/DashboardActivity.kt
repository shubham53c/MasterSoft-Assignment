package com.mastersoft.assignment.views

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.mastersoft.assignment.R
import com.mastersoft.assignment.databinding.ActivityDashboardBinding
import com.mastersoft.assignment.entities.Employee
import com.mastersoft.assignment.view_models.EmployeeViewModel

class DashboardActivity : AppCompatActivity() {
    companion object {
        const val EXTRA_MESSAGE = "USER_DETAILS"
    }

    private lateinit var binding: ActivityDashboardBinding
    private val employeeViewModel: EmployeeViewModel by viewModels()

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
        binding.tvWelcomeUser.text = "Welcome, $userName"
        binding.btnCreateEmployee.setOnClickListener {
            startActivity(Intent(this, CreateEmployeeActivity::class.java))
        }
        bindToViewModel()
    }

    private fun deleteEmployee(employee: Employee) {
        employeeViewModel.deleteEmployee(employee)
    }

    private fun editEmployee(employee: Employee) {
        val intent = Intent(this, CreateEmployeeActivity::class.java)
        intent.putExtra("employee", employee)
        startActivity(intent)
    }

    private fun bindToViewModel() {
        employeeViewModel.employees.observe(this) { employeeList ->
            binding.rvEmployees.apply {
                layoutManager = LinearLayoutManager(this@DashboardActivity)
                adapter = EmployeeAdapter(employeeList, ::editEmployee, ::deleteEmployee)
            }
        }
        employeeViewModel.totalSalary.observe(this) { totalSalary ->
            binding.tvTotalSalary.text = totalSalary.toString()
        }
    }
}
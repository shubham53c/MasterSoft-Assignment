package com.mastersoft.assignment.views

import android.os.Build
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.mastersoft.assignment.R
import com.mastersoft.assignment.databinding.ActivityCreateEmployeeBinding
import com.mastersoft.assignment.entities.Employee
import com.mastersoft.assignment.view_models.EmployeeViewModel
import kotlin.getValue

class CreateEmployeeActivity : AppCompatActivity() {

    private var employee: Employee? = null

    private val employeeViewModel: EmployeeViewModel by viewModels()

    private lateinit var designationAdapter: ArrayAdapter<String>
    private lateinit var binding: ActivityCreateEmployeeBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCreateEmployeeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.btnSubmit.setOnClickListener { onSubmit() }
        setupDesignationSpinner()
        bindToViewModel()
        getIntentData()
    }

    private fun getIntentData() {
        employee = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("employee", Employee::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("employee")
        }
        if (employee != null) setupEdit()
    }

    private fun setupEdit() {
        binding.etName.setText(employee?.employeeName)
        binding.etSalary.setText(employee?.salary.toString())
        val position = designationAdapter.getPosition(employee?.designation ?: "Select Designation")
        if (position >= 0) {
            binding.spDesignation.setSelection(position)
        }
    }

    private fun bindToViewModel() {
        employeeViewModel.operationResult.observe(this) { result ->
            result.onSuccess {
                Toast.makeText(this, "Operation successful!", Toast.LENGTH_SHORT).show()
                finish()
            }
            result.onFailure {
                Toast.makeText(
                    this,
                    it.message ?: "Operation failed",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun setupDesignationSpinner() {
        val designationList = listOf(
            "Select Designation",
            "Software Engineer",
            "Senior Engineer",
            "Team Lead",
            "Manager",
            "HR"
        )
        designationAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            designationList
        )
        designationAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spDesignation.adapter = designationAdapter
    }

    private fun onSubmit() {
        if (!validateForm()) return
        if (employee != null) {
            employeeViewModel.updateEmployee(
                Employee(
                    id = employee!!.id,
                    employeeName = binding.etName.text.toString().trim(),
                    salary = binding.etSalary.text.toString().trim().toLong(),
                    designation = binding.spDesignation.selectedItem.toString()
                )
            )
        } else {
            employeeViewModel.createEmployee(
                Employee(
                    employeeName = binding.etName.text.toString().trim(),
                    salary = binding.etSalary.text.toString().trim().toLong(),
                    designation = binding.spDesignation.selectedItem.toString()
                )
            )
        }
    }


    private fun validateForm(): Boolean {
        val name = binding.etName.text.toString().trim()
        val salary = binding.etSalary.text.toString().trim()
        val designation = binding.spDesignation.selectedItem.toString()

        if (name.isEmpty() || salary.isEmpty() || designation == "Select Designation") {
            Toast.makeText(this, "Please enter all details", Toast.LENGTH_SHORT).show()
            return false
        }

        return true
    }
}
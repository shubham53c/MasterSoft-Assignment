package com.mastersoft.assignment.views

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.mastersoft.assignment.R
import com.mastersoft.assignment.entities.Employee

class EmployeeAdapter(
    private val employees: List<Employee>,
    private val onEditClick: (Employee) -> Unit,
    private val onDeleteClick: (Employee) -> Unit
) : RecyclerView.Adapter<EmployeeAdapter.EmployeeViewHolder>() {

    class EmployeeViewHolder(view: View): RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.tvEmployeeName)
        val designation: TextView = view.findViewById(R.id.tvEmployeeDesignation)
        val salary: TextView = view.findViewById(R.id.tvEmployeeSalary)

        val btnEdit: TextView = view.findViewById(R.id.btnEdit)

        val btnDelete: TextView = view.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): EmployeeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_employee, parent, false)
        return EmployeeViewHolder(view)
    }

    override fun onBindViewHolder(holder: EmployeeViewHolder, position: Int) {
        val employee = employees[position]
        holder.name.text = employee.employeeName
        holder.designation.text = employee.designation
        holder.salary.text = employee.salary.toString()
        holder.btnDelete.setOnClickListener {
            onDeleteClick(employee)
        }
        holder.btnEdit.setOnClickListener {
            onEditClick(employee)
        }
    }

    override fun getItemCount(): Int = employees.size
}
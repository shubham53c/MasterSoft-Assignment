package com.mastersoft.assignment.view_models

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.mastersoft.assignment.core.AppDatabase
import com.mastersoft.assignment.daos.EmployeeDao
import com.mastersoft.assignment.entities.Employee
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class EmployeeViewModel(application: Application) : AndroidViewModel(application) {
    private val employeeDao: EmployeeDao

    init {
        val database = AppDatabase.getDatabase(getApplication())
        employeeDao = database.employeeDao()
    }

    private val _operationResult = MutableLiveData<Result<Unit>>()
    val operationResult: LiveData<Result<Unit>> = _operationResult

    val employees: LiveData<List<Employee>> =
        employeeDao.getAllEmployees().asLiveData()

    val totalSalary: LiveData<Long> =
        employeeDao.getAllEmployees()
            .map { list -> list.sumOf { it.salary } }
            .asLiveData()

    fun createEmployee(employee: Employee) {
        viewModelScope.launch {
            try {
                employeeDao.insertEmployee(employee)
                _operationResult.postValue(Result.success(Unit))
            } catch (e: Exception) {
                Log.e("InsertEmployeeError", "InsertEmployee failed", e)
                _operationResult.postValue(Result.failure(e))
            }
        }
    }

    fun updateEmployee(employee: Employee) {
        viewModelScope.launch {
            try {
                employeeDao.updateEmployee(employee)
                _operationResult.postValue(Result.success(Unit))
            } catch (e: Exception) {
                Log.e("UpdateEmployeeError", "UpdateEmployee failed", e)
                _operationResult.postValue(Result.failure(e))
            }
        }
    }

    fun deleteEmployee(employee: Employee) {
        viewModelScope.launch {
            try {
                employeeDao.deleteEmployee(employee)
                _operationResult.postValue(Result.success(Unit))
            } catch (e: Exception) {
                Log.e("DeleteEmployeeError", "DeleteEmployee failed", e)
                _operationResult.postValue(Result.failure(e))
            }
        }
    }
}
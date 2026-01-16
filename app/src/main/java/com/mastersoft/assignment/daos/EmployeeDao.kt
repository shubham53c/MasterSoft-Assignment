package com.mastersoft.assignment.daos


import androidx.room.*
import com.mastersoft.assignment.entities.Employee
import kotlinx.coroutines.flow.Flow

@Dao
interface EmployeeDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertEmployee(employee: Employee)

    @Update
    suspend fun updateEmployee(employee: Employee)

    @Delete
    suspend fun deleteEmployee(employee: Employee)

    @Query("SELECT * FROM employees ORDER BY employeeName ASC")
    fun getAllEmployees(): Flow<List<Employee>>
}

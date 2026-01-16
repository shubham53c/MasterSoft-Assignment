package com.mastersoft.assignment.entities

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity(tableName = "employees")
data class Employee(
    @PrimaryKey(autoGenerate = true) val id: Int = 0, // Auto-generated primary key
    val employeeName: String,
    val salary: Long,
    val designation: String,
) : Parcelable

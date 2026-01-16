package com.mastersoft.assignment.entities

// User.kt
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true) val id: Int = 0, // Auto-generated primary key
    val fullName: String,
    val mobileNumber: String,
    val email: String,
    val dateOfBirth: String,
    val password: String
    // Note: Storing passwords directly is not recommended.
    // In a real app, you should store a hashed version.
)


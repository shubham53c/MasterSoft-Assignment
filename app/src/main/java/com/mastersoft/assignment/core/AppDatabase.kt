package com.mastersoft.assignment.core

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.mastersoft.assignment.daos.EmployeeDao
import com.mastersoft.assignment.daos.UserDao
import com.mastersoft.assignment.entities.Employee
import com.mastersoft.assignment.entities.User

@Database(entities = [User::class, Employee::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao

    abstract fun employeeDao(): EmployeeDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_database" // Name of the database file
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}

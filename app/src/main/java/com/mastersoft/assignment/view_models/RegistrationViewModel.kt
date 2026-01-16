package com.mastersoft.assignment.view_models

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.mastersoft.assignment.core.AppDatabase
import com.mastersoft.assignment.entities.User
import com.mastersoft.assignment.daos.UserDao
import kotlinx.coroutines.launch

class RegistrationViewModel(application: Application) : AndroidViewModel(application) {
    private val userDao: UserDao

    init {
        val database = AppDatabase.getDatabase(getApplication())
        userDao = database.userDao()
    }
        private val _registerResult = MutableLiveData<Result<Unit>>()
        val registerResult: LiveData<Result<Unit>> = _registerResult

    fun registerUser(newUser: User) {
        viewModelScope.launch {
            try {
                userDao.insertUser(newUser)
                _registerResult.postValue(Result.success(Unit))
            } catch (e: Exception) {
                Log.e("RegistrationError", "registerUser failed", e)
                _registerResult.postValue(Result.failure(e))
            }
        }
    }
}

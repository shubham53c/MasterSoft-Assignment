package com.mastersoft.assignment.view_models

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.mastersoft.assignment.core.AppDatabase
import com.mastersoft.assignment.daos.UserDao
import com.mastersoft.assignment.entities.User
import kotlinx.coroutines.launch

class LoginViewModel(application: Application) : AndroidViewModel(application) {
    private val userDao: UserDao

    init {
        val database = AppDatabase.getDatabase(getApplication())
        userDao = database.userDao()
    }

    private val _loginResult = MutableLiveData<Result<User?>>()
    val loginResult: LiveData<Result<User?>> = _loginResult

    fun loginUser(mobileNo: String, password: String) {
        viewModelScope.launch {
            try {
                val user = userDao.getUserByMobileAndPassword(mobileNo, password)
                if (user != null) {
                    _loginResult.postValue(Result.success(user))
                } else {
                    _loginResult.postValue(Result.failure(Exception("Incorrect Credentials or User not registered")))
                }
            } catch (e: Exception) {
                Log.e("RegistrationError", "registerUser failed", e)
                _loginResult.postValue(Result.failure(e))
            }
        }
    }
}
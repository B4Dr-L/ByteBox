package com.example.bytebox.data.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.bytebox.data.ByteBoxRepository
import com.example.bytebox.data.local.ByteBoxDatabase
import com.example.bytebox.data.model.UserEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class UserViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ByteBoxRepository

    val loggedInUser = MutableLiveData<UserEntity?>()

    val isError = MutableLiveData<Boolean>(false)

    init {
        val dao = ByteBoxDatabase.getDatabase(application).dao()
        repository = ByteBoxRepository(dao)
    }

    fun login(email: String, pass: String) {
        isError.value = false

        viewModelScope.launch(Dispatchers.IO) {
            val user = repository.loginUser(email, pass)

            if (user != null) {
                loggedInUser.postValue(user)
            } else {
                isError.postValue(true)
            }
        }
    }

    fun signUp(user: UserEntity, onSuccess: () -> Unit, onError: () -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                repository.registerUser(user)
                viewModelScope.launch(Dispatchers.Main) {
                    onSuccess()
                }
            } catch (e: Exception) {
                viewModelScope.launch(Dispatchers.Main) {
                    onError()
                }
            }
        }
    }
}
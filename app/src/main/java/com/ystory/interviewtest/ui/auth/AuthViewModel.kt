package com.ystory.interviewtest.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ystory.interviewtest.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    val currentUser = authRepository.currentUser

    fun signInWithGoogle(idToken: String) {
        viewModelScope.launch {
            try {
                authRepository.signInWithGoogle(idToken)
            } catch (e: Exception) {
                // Handle error
                android.util.Log.e("AuthViewModel", "Firebase Auth with Google failed", e)
                e.printStackTrace()
            }
        }
    }

    fun signOut() {
        authRepository.signOut()
    }
}

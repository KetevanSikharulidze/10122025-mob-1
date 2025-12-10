package com.example.a10122025_mob_1

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class MyViewModel : ViewModel() {
    fun fetchJoke() {
        viewModelScope.launch {
            try {
                    val joke = RetrofitClient.apiService.getRandomJoke()
                    println("The joke is: ${joke.value}")
                } catch (e: Exception) {
                    // Handle error, e.g., show a Toast or update UI with error state
                    e.printStackTrace()
            }
        }
    }
}
package com.example.androidjetpack._2_Asynchronous_Kotlin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch

class CountDownViewmodel: ViewModel(){


    val countDonwFlow= flow<Int>{
        val startingValue=10
        var currentValue=startingValue

        while (currentValue>=0){
            delay(1000L)
            emit(currentValue)
            currentValue--

        }

    }

    init {
        collectFlow()
    }


    fun collectFlow(){
        viewModelScope.launch {
            countDonwFlow.collectLatest {
                delay(2000L)
                println("The current Value is $it")
            }
        }
    }


}
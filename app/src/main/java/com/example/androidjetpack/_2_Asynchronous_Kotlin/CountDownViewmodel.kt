package com.example.androidjetpack._2_Asynchronous_Kotlin

import androidx.compose.runtime.MutableState
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
 public class CountDownViewmodel: ViewModel(){



    private val _statecount= MutableStateFlow<Int>(0)
    val statecount= _statecount
    private val _currentstate = MutableLiveData<Int>()
    val state: LiveData<Int> = _currentstate
    var n=1

    fun updateCurrentstate(){
         n++
        _currentstate.value+=1
    }



    fun setvaluedemo(){
        _currentstate.value = 100
    }
    fun postvaluedemo(){
        _currentstate.postValue(1001)
    }


    fun updatestateflow(){
        _statecount.value+=1
    }



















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
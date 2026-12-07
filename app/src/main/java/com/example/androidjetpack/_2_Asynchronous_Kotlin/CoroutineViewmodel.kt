package com.example.androidjetpack._2_Asynchronous_Kotlin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CoroutineViewmodel : ViewModel(){

    private val _stateflow= MutableStateFlow("Hello stateflow")
    val stateflow:StateFlow<String> = _stateflow



    private val _sharedFlow= MutableSharedFlow<String>()
    val sharedFlow: SharedFlow<String> = _sharedFlow

     fun updatestateflow(){
        _stateflow.value="STATEFLOW"
    }

     fun updatesharedflow(){
         viewModelScope.launch {
             _sharedFlow.emit("Hellow shareFlow")
         }
     }





















}
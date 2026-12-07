package com.example.androidjetpack._2_Asynchronous_Kotlin

import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

fun main(){
    print("Coroutine Cancellations")

    GlobalScope.launch {
        try {
            launch {
                throw Exception("Something went Wrong...")
            }
        }catch (e: Exception){
            print("Cought Exception $e")
        }
    }
}
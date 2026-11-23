package com.example.androidjetpack._2_Asynchronous_Kotlin

import android.util.Log
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main(): kotlin.Unit = runBlocking{
    Log.d("dddd","main started")
    networkCall0()
    networkCall2()
    Log.d("dddd"," end of the main")


}

suspend fun networkCall0():String{


    GlobalScope.launch {

    }
    Log.d("dddd","networkCall0 started")
    delay(3000L)
    Log.d("dddd","networkCall0 Ends Before Return")
    return "Data1"
}
suspend fun networkCall2():String{
    Log.d("dddd","networkCall2 started")
    delay(3000L)
    Log.d("dddd","networkCall2 Ends Before Return")
    return "Data2"
}
package com.example.androidjetpack._2_Asynchronous_Kotlin

import android.os.Bundle
import android.os.PersistableBundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.androidjetpack._2_Asynchronous_Kotlin.ui.theme.AndroidJetpackTheme
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.job
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.concurrent.thread
import kotlin.concurrent.timerTask
import kotlin.system.measureTimeMillis

class CoroutineActivity : ComponentActivity() {
    val coroutineViewmodel: CoroutineViewmodel = CoroutineViewmodel()
    val stateflowValue=coroutineViewmodel.stateflow
    val shareflowValue=coroutineViewmodel.sharedFlow
    private var time=0L
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val TAG=javaClass.simpleName
        enableEdgeToEdge()
        setContent {

            AndroidJetpackTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                  Text("CoroutinActivity",
                      Modifier.padding(innerPadding))
                }






                Column(
                    modifier=Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(text = stateflowValue.value, fontSize = 12.sp)
                    Button(onClick = {
                        coroutineViewmodel.updatestateflow()
                    }) {
                        Text("click")
                    }

                    Text(text = shareflowValue.value, fontSize = 12.sp)
                    Button(onClick = {
                        coroutineViewmodel.updatesharedflow()
                    }) {
                        Text("click")
                    }

                }

            }
        }

  val job=GlobalScope.launch(Dispatchers.IO){
           time= measureTimeMillis {

                launch{
                    delay(5000L)
                    Log.d(TAG,"Coroutine A is Completed")
                }

                launch{
                    delay(5000L)
                    Log.d(TAG,"Coroutine B is Completed")
                }

            }

            Log.d(TAG,"Parent completed")
            Log.d(TAG,"Time tekan by :: $time")

        }












        /* GlobalScope.launch(Dispatchers.Main) {
             Log.d("CoroutineActivity","Globalscope Launch has started...${Thread.currentThread().name }}")
             val time= measureTimeMillis  {
                 val answer1=networkCall()
                 val answer2=networkCall1()
             }


             Log.d("CoroutineActivity","total time tekan$time}")

         }*/



      /*   runBlocking( Dispatchers.IO) {

             Log.d("CoroutineActivity","runblocking Launch has started...${Thread.currentThread().name }}")
             val time= measureTimeMillis  {
                 val answer1=networkCall()
                 val answer2=networkCall1()
             }


             Log.d("CoroutineActivity","total time tekan$time}")
         }*/




      /*  runBlocking {


            launch(Dispatchers.IO) {
                delay(3000L)
                Log.d(TAG,"Coroutine A is Finished")
            }

            launch(Dispatchers.IO) {
                delay(3000L)
                Log.d(TAG,"Coroutine B is Finished")
            }

            Log.d(TAG,"Runblocking started")
            delay(3000L)
            Log.d(TAG,"Runblocking End")
        }*/


        val context= Job() + Dispatchers.IO+ CoroutineName("MyCoroutine")
       /* runBlocking(context) {

            Log.d("CoroutineActivity","runblocking Launch has started...${Thread.currentThread().name }}")
            val time= measureTimeMillis  {
                val answer1=networkCall()
                val answer2=networkCall1()
            }


            Log.d("CoroutineActivity","total time tekan$time}")
        }*/


        Log.d(TAG,"total time tekan $time")
        Log.d(TAG,"back to Main")


    }
}








suspend fun networkCall():String {
    Log.d("CoroutineActivity","Network Call 1 started")
    delay(3000L)
    Log.d("CoroutineActivity","Network Call 1 Finished")
    return "Data 1"
}

suspend fun networkCall1():String {
    Log.d("CoroutineActivity","Network Call 2 started")
    delay(3000L)
    Log.d("CoroutineActivity","Network Call 2 Finished")
    return "Data 2"
}









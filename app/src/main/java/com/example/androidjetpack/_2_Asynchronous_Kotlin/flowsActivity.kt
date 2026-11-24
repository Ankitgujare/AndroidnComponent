package com.example.androidjetpack._2_Asynchronous_Kotlin

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.androidjetpack._2_Asynchronous_Kotlin.ui.theme.AndroidJetpackTheme
import androidx.compose.runtime.livedata.observeAsState
import androidx.lifecycle.asFlow
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class flowsActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
//            val viewmodel : CountDownViewmodel = viewModel()




            LaunchedEffect(Unit) {
                Log.d("dddd","Current Thread is :: ${Thread.currentThread().name}")
                val startTime = System.currentTimeMillis()
               /* val ans1= async {networkCall1()}.await()
                val ans2=async {networkCall2()}.await()*/

                networkCall1()
                networkCall2()
                val endTime = System.currentTimeMillis()
                Log.d("dddd","total Time tekan ${endTime-startTime}")
              /*  Log.d("dddd","Ans1 ${ans1}")
                Log.d("dddd","Ans2 ${ans2}")*/






            }
            Log.d("dddd","Out of the LaunchEffect")

            val stateflowstate=viewmodel.statecount
            val currentstate=viewmodel.state.asFlow()
                val composestate=viewmodel.state.observeAsState()
            val lifecycleOwner = LocalLifecycleOwner.current
            val timer=viewmodel.countDonwFlow.collectAsState(10)

            Column (
                modifier=Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = timer.value.toString(),
                    textAlign = TextAlign.Center,
                    fontSize = 30.sp
                )


                viewmodel.state.observe(lifecycleOwner){ value->
                    Log.d("currentstateValue","$value")

                }

                viewmodel.state.observe(this@flowsActivity){ value->
                    Log.d("setValueHappend","$value")

                }


                Button(
                    onClick = { viewmodel.updateCurrentstate()},
                    shape = ButtonDefaults.outlinedShape,

                ) {
                    Text("Clicked Button to ++")
                }


                viewmodel.state.observe(this@flowsActivity){data->
                    Log.d("setValueOutput"," Observed the Data from the Viewmodel :: $data")
                }

                Text(
                    text = composestate.value.toString(),
                    textAlign = TextAlign.Center,
                    fontSize = 30.sp
                )



                LaunchedEffect(Unit) {
                    Log.d("setValueOutput","LaunchEffect Entered")
                    Log.d("setValueOutput","Calling the setValue Functions On the IO Thread")
                    GlobalScope.launch {
                        Log.d("setValueOutput","Calling the setValue Functions On the IO Thread")
                        delay(3000L)
                       // viewmodel.setvaluedemo()
                        viewmodel.postvaluedemo()

                    }
                    Log.d("setValueOutput","Finished")
                }

                Button(
                    onClick = { viewmodel.setvaluedemo()},
                    shape = ButtonDefaults.outlinedShape,

                    ) {
                    Text("setValue")
                }

                Text(
                    text = stateflowstate.value.toString(),
                    textAlign = TextAlign.Center,
                    fontSize = 30.sp
                )

                Button(onClick = {
                    viewmodel.updatestateflow()
                }) {
                    Text("stateflow")
                }



                Text(
                    text = stateflowstate.value.toString(),
                    textAlign = TextAlign.Center,
                    fontSize = 30.sp
                )

                Button(onClick = {
                    viewmodel.updatestateflow()
                }) {
                    Text("stateflow")
                }





            }

        }
    }



    suspend fun networkCall1():String{
        Log.d("dddd","networkCall1 started")
        delay(3000L)
        Log.d("dddd","networkCall1 Ends Before Return")
        return "Data1"
    }
    suspend fun networkCall2():String{
        Log.d("dddd","networkCall2 started")
        delay(3000L)
        Log.d("dddd","networkCall2 Ends Before Return")
        return "Data2"
    }
}


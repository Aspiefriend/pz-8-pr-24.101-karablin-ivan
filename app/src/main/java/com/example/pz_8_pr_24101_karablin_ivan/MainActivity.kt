package com.example.pz_8_pr_24101_karablin_ivan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.pz_8_pr_24101_karablin_ivan.ui.theme.Pz8pr24101karablinivanTheme
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.time.Duration.Companion.milliseconds

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Pz8pr24101karablinivanTheme {
                Surface(color = Color.White, modifier = Modifier.fillMaxSize()){
                    DateAndTime()
                }

            }
        }
    }
}


@Composable
fun DateAndTime(){
    val initialTime = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())
    val initialDate = SimpleDateFormat("dd MMMM yyyy", Locale("ru")).format(Date())
    var currentTime by remember{mutableStateOf(initialTime)}
    var currentDate by remember{ mutableStateOf(initialDate)}


    LaunchedEffect(Unit){

        val timeFormat = SimpleDateFormat("HH:mm::ss", Locale.getDefault())
        val dateFormat = SimpleDateFormat("dd MMMM",Locale("ru"))

        while(true) {
            val now = Date()
            currentTime = timeFormat.format(now)
            currentDate = dateFormat.format(now)
            delay(1000.milliseconds)
        }







    }
    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center){

        Text(text = "Текущее время : $currentTime", fontSize=24.sp, fontWeight = FontWeight.Bold,)
        Text(text = "Текущая дата : $currentDate", fontSize=24.sp,fontWeight=FontWeight.Bold,)

    }
}

@Preview
@Composable
fun ShowDateAndTime(){

    Pz8pr24101karablinivanTheme {
        Surface(color = Color.White, modifier = Modifier.fillMaxSize()){
            DateAndTime()
        }

    }
}



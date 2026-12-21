package com.mououoo.kotlinpractices.trial.side_effect

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun SplashScreen() {
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        delay(2000.milliseconds)
        isLoading = false
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (isLoading) {
            CircularProgressIndicator()
            Text("Loading Mini Store")
        } else {
            Text("Welcome to Mini Store")
        }
    }
}

@Composable
fun FlashSaleScreen() {
    var seconds by remember { mutableIntStateOf(10) }
    var resetKey by remember { mutableIntStateOf(0) }

    LaunchedEffect(resetKey) {
        seconds = 10
        while (seconds > 0) {
            delay(1000.milliseconds)
            seconds--
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            if (seconds > 0) {
                "Flash sale will end in $seconds seconds"
            } else {
                "Flash sale ended"
            }
        )

        Button(
            onClick = {
                resetKey++
            }
        ) {
            Text("Restart Flash Sale")
        }
    }
}
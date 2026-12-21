package com.mououoo.kotlinpractices.trial.rol

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun DisposableEffect(
    viewModel: RepeatOnLifecycleViewModel = remember {
        RepeatOnLifecycleViewModel()
    }
) {

    val counter by viewModel.counter.collectAsStateWithLifecycle()

    DisposableEffect(Unit) {

        Log.d(
            "DisposableEffectScreen",
            "Register Listener"
        )

        onDispose {

            Log.d(
                "DisposableEffectScreen",
                "Unregister Listener"
            )
        }
    }

    Text(
        text = "Counter : $counter"
    )
}

@Composable
fun DisposableEffectScreen() {

    var showScreen by remember {
        mutableStateOf(true)
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Button(
            onClick = {
                showScreen = !showScreen
            }
        ) {
            Text("Toggle")
        }

        if (showScreen) {

            DisposableEffect()

        }
    }
}
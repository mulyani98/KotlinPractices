package com.mououoo.kotlinpractices.trial.rol

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

@Composable
fun RememberCoroutineScopeScreen(
    viewModel: RepeatOnLifecycleViewModel = remember {
        RepeatOnLifecycleViewModel()
    }
) {

    val scope = rememberCoroutineScope()

    var latestValue by remember {
        mutableIntStateOf(0)
    }

    var collectCount by remember {
        mutableIntStateOf(0)
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Current Value = $latestValue"
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Text(
            text = "Collect Count = $collectCount"
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        Button(
            onClick = {

                scope.launch {

                    collectCount++

                    val value =
                        viewModel.counter.first()

                    latestValue = value

                    Log.d(
                        "RememberCoroutineScopeScreen",
                        "Button collect value=$value"
                    )
                }
            }
        ) {

            Text("Collect Now")
        }
    }
}
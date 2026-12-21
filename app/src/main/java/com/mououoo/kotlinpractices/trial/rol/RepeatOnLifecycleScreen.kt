package com.mououoo.kotlinpractices.trial.rol

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle

@Preview
@Composable
fun RepeatOnLifecycleScreen(
    viewModel: RepeatOnLifecycleViewModel = remember { RepeatOnLifecycleViewModel() }
) {
    val lifecycleOwner = LocalLifecycleOwner.current

    var currentValue by remember {
        mutableIntStateOf(0)
    }

    var startCount by remember {
        mutableIntStateOf(0)
    }

    var cancelCount by remember {
        mutableIntStateOf(0)
    }

    LaunchedEffect(lifecycleOwner) {
        lifecycleOwner.repeatOnLifecycle(
            Lifecycle.State.STARTED
        ) {
            startCount++

            Log.d(
                "RepeatOnLifecycleScreen",
                "Collector Start ($startCount)"
            )

            try {
                viewModel.counter.collect {
                    currentValue = it

                    Log.d(
                        "RepeatOnLifecycleScreen",
                        "Collect ($it)"
                    )
                }
            } finally {
                cancelCount++

                Log.d(
                    "RepeatOnLifecycleScreen",
                    "Collector Cancel ($cancelCount)"
                )
            }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Collect Value : $currentValue"
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Text(
            text = "Collector Start : $startCount"
        )

        Text(
            text = "Collector Cancel : $cancelCount"
        )
    }
}
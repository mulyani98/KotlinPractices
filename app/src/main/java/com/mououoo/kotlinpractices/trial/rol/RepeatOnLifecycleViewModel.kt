package com.mououoo.kotlinpractices.trial.rol

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

class RepeatOnLifecycleViewModel : ViewModel() {

    private val _counter = MutableStateFlow(0)

    val counter = _counter.asStateFlow()

    init {
        startCounter()
    }

    private fun startCounter() {
        viewModelScope.launch {
            while (true) {
                delay(1000.milliseconds)

                _counter.value++

                println(
                    "View model emit ${_counter.value} " +
                            "thread= ${Thread.currentThread().name}"
                )
            }
        }
    }
}
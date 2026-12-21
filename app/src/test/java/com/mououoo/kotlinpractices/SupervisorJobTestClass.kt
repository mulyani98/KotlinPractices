package com.mououoo.kotlinpractices

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.runTest
import org.junit.Test
import kotlin.coroutines.cancellation.CancellationException
import kotlin.time.Duration.Companion.milliseconds

class SupervisorJobTestClass {

    @Test
    fun test() {
        supervisorJobTest()
    }

    private fun supervisorJobTest() = runTest {
        val parentJob = SupervisorJob()
        val scope = CoroutineScope(Dispatchers.Default + parentJob)

        // Launch child jobs
        val child1 = scope.launch {
            println("Child 1 started")
            delay(1000.milliseconds)
            println("Child 1 completed")
        }

        val child2 = scope.launch {
            println("Child 2 started")
            delay(500.milliseconds)
            throw RuntimeException("Child 2 failed") // This won't cancel child1 or the scope
        }

        run {
            delay(1500.milliseconds)
            println("Parent is active: ${parentJob.isActive}")
        }

        child1.join()
        child2.join()
    }

    @Test
    fun testTwo() {
        supervisorJobTestTwo()
    }

    private fun supervisorJobTestTwo() = runTest {
        val supervisorJob = SupervisorJob()
        val scope = CoroutineScope(Dispatchers.Default + supervisorJob)

        val child1 = scope.launch {
            try {
                println("Child 1 started")
                delay(3000.milliseconds)
                println("Child 1 finished")
            } catch (e: CancellationException) {
                println("Child 1 cancelled due to parent failure, exception: e$e")
            }
        }

        val child2 = scope.launch {
            println("Child 2 started")
            delay(1000.milliseconds)
            println("Cancelling parent job")
            supervisorJob.cancel() // Cancels the parent → all children canceled
        }

        delay(4000.milliseconds)

        child1.join()
        child2.join()
    }
}
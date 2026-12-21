package com.mououoo.kotlinpractices.trial.side_effect

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.mououoo.kotlinpractices.ui.theme.MyAppTheme

class LaunchedEffectActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            MyAppTheme {
                FlashSaleScreen()
            }
        }
    }
}
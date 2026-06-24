package com.bogl.reperandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.bogl.reperandroid.core.designsystem.theme.BOGLReperAndroidTheme
import com.bogl.reperandroid.navigation.AppNavHost

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            BOGLReperAndroidTheme {
                AppNavHost()
            }
        }
    }
}
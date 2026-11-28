package com.ravi.practical5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.ravi.practical5.ui.navigation.RestaurantNavHost
import com.ravi.practical5.ui.theme.Practical5Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practical5Theme {
                RestaurantNavHost()
            }
        }
    }
}

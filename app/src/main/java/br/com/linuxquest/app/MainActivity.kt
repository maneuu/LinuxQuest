package br.com.linuxquest.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import br.com.linuxquest.app.ui.navigation.MainScreen
import br.com.linuxquest.app.ui.theme.LinuxQuestTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            LinuxQuestTheme {
                MainScreen()
            }
        }
    }
}

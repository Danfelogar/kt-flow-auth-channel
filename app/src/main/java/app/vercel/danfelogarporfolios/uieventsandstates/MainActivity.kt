package app.vercel.danfelogarporfolios.uieventsandstates

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.Modifier
import app.vercel.danfelogarporfolios.uieventsandstates.ui.demo.AuthScreen
import app.vercel.danfelogarporfolios.uieventsandstates.ui.theme.UIEventsAndStatesTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UIEventsAndStatesTheme {
                AuthScreen(
                    modifier = Modifier
                )
            }
        }
    }
}
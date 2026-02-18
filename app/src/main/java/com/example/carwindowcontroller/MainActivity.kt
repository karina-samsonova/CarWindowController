package com.example.carwindowcontroller

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import com.example.carwindowcontroller.ui.theme.CarWindowControllerTheme
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {

            CarWindowControllerTheme {
                KeyTestScreen(
                    onOpenWindows = {
                        lifecycleScope.launch {
                            canBusManager.setWindowPosition(
                                WindowSubject.ALL_WINDOW,
                                WindowPositionControl.FULL_OPEN
                            )
                        }
                    },
                    onCloseWindows = {
                        lifecycleScope.launch {
                            canBusManager.setWindowPosition(
                                WindowSubject.ALL_WINDOW,
                                WindowPositionControl.FULL_CLOSE
                            )
                        }
                    },
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }

    override fun onResume() {
        super.onResume()
//        initSteeringWheelButtonListener()
    }

    override fun onPause() {
//        deInitSteeringWheelButtonListener()
        super.onPause()
    }

    private val vehicleState = MutableStateFlow<Int>(-999)

    val canBusManager: CanBusManagerImpl by lazy {
        CanBusManagerImpl(
            CanBusServiceProvider()
        )
    }
}

@Composable
fun KeyTestScreen(
    onOpenWindows: () -> Unit,
    onCloseWindows: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.padding(start = 160.dp),
        contentAlignment = Alignment.Center
    ) {
        Column {
            Row(modifier = Modifier.fillMaxWidth()) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = onOpenWindows
                    ) {
                        Text(text = "Открыть окна")
                    }
                    Button(
                        onClick = onCloseWindows
                    ) {
                        Text(text = "Закрыть окна")
                    }
                }
            }

        }
    }
}
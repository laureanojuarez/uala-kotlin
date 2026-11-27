package com.laureano.uala_clone

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import com.laureano.uala_clone.ui.theme.Uala_cloneTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Uala_cloneTheme {
                Uala_cloneApp()
            }
        }
    }
}

@PreviewScreenSizes
@Composable
fun Uala_cloneApp() {
    var currentDestination by rememberSaveable { mutableStateOf(Navegacion.HOME) }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            Navegacion.entries.forEach {

                val isQr = it == Navegacion.CODE_QR
                item(
                    icon = {
                        if (isQr) {
                            Box(
                                modifier = Modifier
                                    .size(52.dp)
                                    .background(
                                        color = MaterialTheme.colorScheme.primary,
                                        shape = CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    painter = painterResource(id = it.icon),
                                    contentDescription = it.contentDescription,
                                    tint = Color.White,
                                    modifier = Modifier.size(30.dp)

                                )
                            }
                        } else {
                            Icon(
                                painter = painterResource(it.icon),
                                contentDescription = it.contentDescription,
                                modifier = Modifier.size(28.dp)
                            )

                        }

                    },
                    label = it.label?.let { text -> { Text(text) } },
                    selected = !isQr && it == currentDestination,
                    onClick = {
                        if (isQr) {
                            // Abrir escáner / modal de QR sin perder la pestaña actual
                        } else {
                            currentDestination = it
                        }
                    }
                )
            }
        }
    ) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Greeting(
                name = "Android",
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Uala_cloneTheme {
        Greeting("Laureano")
    }
}
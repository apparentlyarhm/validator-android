package com.validator.console

import com.validator.console.utils.Greeting
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.DataThresholding
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import com.validator.console.screens.server.MachineScreen
import com.validator.console.screens.summary.SummaryScreen
import com.validator.console.screens.user.UserScreen
import com.validator.console.ui.theme.ConsoleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ConsoleTheme {
                ConsoleApp()
            }
        }
    }
}

@PreviewScreenSizes
@Composable
fun ConsoleApp() {
    var currentDestination: AppDestinations by rememberSaveable { mutableStateOf(AppDestinations.SUMMARY) }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach {
                item(
                    icon = { Icon(it.icon, contentDescription = it.label) },
                    selected = it == currentDestination,
                    onClick = { currentDestination = it }
                )
            }
        }
    ) {
        when(currentDestination){
            AppDestinations.SUMMARY -> SummaryScreen()
            AppDestinations.SERVER-> MachineScreen()
            AppDestinations.USER -> UserScreen()
        }
    }
}

// It makes sense to leave it here.
enum class AppDestinations(
    val label: String,
    val icon: ImageVector,
) {
    SUMMARY("Summary", Icons.Filled.DataThresholding),
    SERVER("Server Status", Icons.Filled.Computer),
    USER("User", Icons.Default.AccountBox),
}
package org.example.project

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import kmpproject.composeapp.generated.resources.Res
import kmpproject.composeapp.generated.resources.current_level
import kmpproject.composeapp.generated.resources.youtube_circle_grey
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App(
    batteryManager: BatteryManager
) {
    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentAlignment = Alignment.Center
        ) {
            Column {
                Text(stringResource(Res.string.current_level, batteryManager.getBatteryLevel()))
                Image(
                    painter = painterResource(Res.drawable.youtube_circle_grey),
                    contentDescription = "Compose Multiplatform"
                )
            }
        }
    }
}
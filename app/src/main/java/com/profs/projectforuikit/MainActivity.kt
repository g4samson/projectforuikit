package com.profs.projectforuikit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.profs.projectforuikit.ui.theme.ProjectforuikitTheme
import com.test.uikit.composable.CustomButton
import com.test.uikit.theme.UikitLibraryTheme
import com.test.uikit.theme.UikitTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Column {
                ProjectforuikitTheme {
                    CustomButton("Project Theme", MaterialTheme.colorScheme.primary) { }

                }
                UikitLibraryTheme {
                    CustomButton("Uikit Theme", UikitTheme.colorScheme.primary) { }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Column {
        ProjectforuikitTheme {
            CustomButton("Project Theme", MaterialTheme.colorScheme.secondary) { }
        }
        UikitLibraryTheme {
            CustomButton("Uikit Theme", UikitTheme.colorScheme.secondary) { }
        }
    }
}
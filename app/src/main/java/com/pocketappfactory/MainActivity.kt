package com.pocketappfactory

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { FactoryApp() }
    }
}

@Composable
fun FactoryApp() {
    var idea by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("Ready to plan your first app.") }

    MaterialTheme(colorScheme = darkColorScheme()) {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            Column(
                modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text("POCKET APP FACTORY", style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary)
                Text("Build apps from your phone.", style = MaterialTheme.typography.headlineMedium)
                Text("Describe an idea. Organise the project. Build and test an Android app.")

                OutlinedTextField(
                    value = idea,
                    onValueChange = { idea = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("What app do you want to create?") },
                    placeholder = { Text("Example: a personal expense tracker") },
                    minLines = 4
                )
                Button(
                    onClick = {
                        status = if (idea.isBlank()) "Add an app idea first."
                        else "Idea saved in this session. AI generation will be connected in the next stage."
                    },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Start a project") }

                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("PROJECT STATUS", style = MaterialTheme.typography.labelLarge)
                        Text(status)
                    }
                }

                Text("Factory pipeline", style = MaterialTheme.typography.titleLarge)
                PipelineStep("1", "Describe", "Turn an idea into a project brief.")
                PipelineStep("2", "Generate", "AI-assisted code generation (not connected yet).")
                PipelineStep("3", "Build", "Compile an APK with GitHub Actions.")
                PipelineStep("4", "Install", "Download and test the APK on this phone.")

                Spacer(Modifier.height(12.dp))
                Text("Version 0.1.0 • Android foundation", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
private fun PipelineStep(number: String, title: String, detail: String) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(14.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(number, color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.titleLarge)
            Column {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Text(detail, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

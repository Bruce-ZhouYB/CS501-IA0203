package com.example.ia2_03

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ia2_03.ui.theme.IA203Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            IA203Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    KotlinPracticeScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun KotlinPracticeScreen(modifier: Modifier = Modifier) {
    var animalInput by remember { mutableStateOf("cat") }
    var displayedAnimal by remember { mutableStateOf("") }

    var optionalMessage by remember { mutableStateOf<String?>("Hello Kotlin!") }

    var counter by remember { mutableStateOf(0) }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
    ) {
        // 1. 'when' expression
        Text(text = "When expression result:")

        OutlinedTextField(
            value = animalInput,
            onValueChange = { animalInput = it },
            label = { Text("Enter an animal (e.g., cat, dog, fish)") }
        )

        Button(onClick = { displayedAnimal = animalInput }) {
            Text("Output")
        }

        if (displayedAnimal.isNotBlank()) {
            val animalSound = when (displayedAnimal.lowercase()) {
                "cat" -> "Meow"
                "dog" -> "Woof"
                "fish" -> "..."
                else -> "wowoooo"
            }
            Text(text = "The $displayedAnimal says $animalSound")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 2. Nullable string with ?.let
        Text(text = "Nullable string check:")
        optionalMessage?.let {
            Text(text = "Message is: \"$it\"")
        }
        Button(onClick = {
            optionalMessage = if (optionalMessage == null) "Hello again!" else null
        }) {
            Text(text = if (optionalMessage == null) "Show Message" else "Hide Message")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 3. Counter
        Text(text = "Counter (max 5):")
        Text(text = "Current count: $counter")
        Button(onClick = {
            if (counter < 5) {
                counter++
            }
        }) {
            Text("Increment")
        }
    }
}


@Preview(showBackground = true)
@Composable
fun KotlinPracticeScreenPreview() {
    IA203Theme {
        KotlinPracticeScreen()
    }
}
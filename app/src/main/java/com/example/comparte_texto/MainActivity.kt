package com.example.comparte_texto

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.comparte_texto.ui.theme.ComparteTextoTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ComparteTextoTheme {
                ShareTextScreen()
            }
        }
    }
}


@Composable
fun ShareTextScreen() {

    var textToShare by remember { mutableStateOf("") }


    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Escribe algo para compartir :)",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        OutlinedTextField(
            value = textToShare,
            onValueChange = { textToShare = it },
            label = { Text("Expresate como quieras ;)") },
            minLines = 1,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))


        val brush = if (textToShare.isNotEmpty()) {
            Brush.linearGradient(
                colors = listOf(Color.Blue, Color(0xFFFFA500)),
                start = Offset.Zero,
                end = Offset.Infinite
            )
        } else {
            Brush.linearGradient(
                colors = listOf(Color.Black, Color.Gray),
                start = Offset.Zero,
                end = Offset.Infinite
            )
        }

        Button(
            onClick = {
                if (textToShare.isNotEmpty()) {
                    val shareIntent = Intent().apply {
                        action = Intent.ACTION_SEND
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, textToShare)
                    }
                    context.startActivity(Intent.createChooser(shareIntent, "Reina, Por donde lo mandamos?"))
                }
            },
            enabled = textToShare.isNotEmpty(),
            contentPadding = PaddingValues(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
            )
        ) {
            Box(
                modifier = Modifier
                    .background(brush)
                    .padding(ButtonDefaults.ContentPadding),
                contentAlignment = Alignment.Center
            ) {
                Text("Atentamente yo", color = Color.White)
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ShareTextScreenPreview() {
    ComparteTextoTheme {
        ShareTextScreen()
    }
}

package com.example.clickerbydefrostiks

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.clickerbydefrostiks.ui.theme.ClickerByDefrostiksTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ClickerByDefrostiksTheme {
                ClickerApp()
            }
        }
    }
}

@Composable
fun ClickerApp() {
    var counter by remember { mutableStateOf(0) }

    // Выбор картинки в зависимости от счётчика
    val imageRes = when {
        counter >= 500 -> R.drawable.level5
        counter >= 100 -> R.drawable.level4
        counter >= 50 -> R.drawable.level3
        counter >= 10 -> R.drawable.level2
        else -> R.drawable.level1
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Текст счётчика
        Text(
            text = counter.toString(),
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Изображение
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = "Уровень кликера",
            modifier = Modifier.size(200.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Кнопка
        Button(onClick = { counter++ }) {
            Text("Тыкай")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ClickerPreview() {
    ClickerByDefrostiksTheme {
        ClickerApp()
    }
}
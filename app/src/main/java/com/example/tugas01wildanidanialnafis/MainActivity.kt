package com.example.tugas01wildanidanialnafis

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.tugas01wildanidanialnafis.ui.theme.Tugas01WildaniDanialNafisTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Tugas01WildaniDanialNafisTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Wildani Danial Nafis",
                        address = "Jl. Sidomukti I No. 55, Malang",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, address: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(text = "Hello $name!")
        Text(text = "Alamat: $address")
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Tugas01WildaniDanialNafisTheme {
        Greeting(
            name = "Wildani Danial Nafis",
            address = "Jl. Sidomukti I No. 55, Malang"
        )
    }
}
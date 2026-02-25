package me.alejandromoreno.trabajoenclase25_feb_2025

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import me.alejandromoreno.trabajoenclase25_feb_2025.ui.theme.TrabajoEnClase25feb2025Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Check()
            Cuadrante()

        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun Check(){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {
        val painter = painterResource(R.drawable.checkScreen)
        Image(
            painter = painter,
            contentDescription = "Check Screen  ",
            modifier = Modifier
                .size(200.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )
        Text(
            text = "All tasks completed",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(
                    top = 24.dp,
                    bottom = 8.dp,
                )
        )
        Text(
            text = "Nice Work!",
            fontSize = 16.sp,

        )

    }

}

@Preview(showSystemUi = true)
@Composable
fun Cuadrante (){
    Column(modifier = Modifier.fillMaxSize()) {
        Row(modifier = Modifier.weight(1f).fillMaxSize()) {
            Column(modifier = Modifier.background(Color(0xFFEADDFF)).weight(1f).fillMaxSize()) {
                Text(text = "Text composable")
                Text(text = "")
            }
            Column(modifier = Modifier.background(Color(0xFFD0BCFF)).weight(1f).fillMaxSize()) {
                Text(text = "Image composable" )
                Text(text = "")
            }
        }
        Row(modifier = Modifier.weight(1f).fillMaxSize()) {
            Column(modifier = Modifier.background(Color(0xFFB69CFF)).weight(1f).fillMaxSize()) {
                Text(text = "Row composble" )
                Text(text = "")
            }
            Column(modifier = Modifier.background(Color(0xFFD08BCFF)).weight(1f).fillMaxSize()) {
                Text(text = "Column composable" )
                Text(text = "")
            }
        }

    }

}
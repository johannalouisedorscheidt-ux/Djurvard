
package com.example.djurvard.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.djurvard.R

@Composable
fun WelcomeScreen(onStartClick: () -> Unit) {

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.djurgrupp),
            contentDescription = "Appens husdjur",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Välkomsttexten placeras ovanför djuren på startskärmen
        Text(
            text = "Välkommen till djur appen",
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .padding(
                    start = 16.dp,
                    end = 16.dp,
                    top = 75.dp
                )
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xEFFFFFF0))
                .border(
                    2.dp,
                    Color(0xFF40BFC1),
                    RoundedCornerShape(16.dp)
                )
                .padding(12.dp),
            textAlign = TextAlign.Center,
            color = Color(0xFF007F86),
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        // Startknappen placeras i mitten på startskärmen
        Button(
            onClick = onStartClick,
            modifier = Modifier
                .align(Alignment.Center)
                .padding(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF40BFC1)
            )
        ) {
            Text(
                text = "Start",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}

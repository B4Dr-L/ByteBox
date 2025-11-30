package com.example.bytebox.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.bytebox.R
import com.example.bytebox.navigation.Screen
import com.example.bytebox.ui.theme.ByteBoxBackGround
import com.example.bytebox.ui.theme.ByteBoxButton
import com.example.bytebox.ui.theme.ByteBoxText
import com.example.bytebox.ui.theme.SpaceGroteskFontFamily
import androidx.compose.ui.res.stringResource

@Composable
fun WelcomeScreen(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ByteBoxBackGround)
    ) {
         Image(
             painter = painterResource(id = R.drawable.circuit_bg),
             contentDescription = null,
             modifier = Modifier
                 .fillMaxWidth()
                 .align(Alignment.BottomCenter),
             contentScale = ContentScale.FillWidth,
         )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Spacer(modifier = Modifier.height(150.dp))
            Text(
                text = stringResource(R.string.welcome_slogan),
                style = MaterialTheme.typography.headlineMedium,
                color = ByteBoxText,
                fontFamily = SpaceGroteskFontFamily,
                fontWeight = FontWeight.Bold
            )


            Spacer(modifier = Modifier.height(150.dp))

            Button(
                onClick = { navController.navigate(Screen.Login.route) },
                colors = ButtonDefaults.buttonColors(containerColor = ByteBoxButton),
                modifier = Modifier
                    .height(50.dp)
                    .width(150.dp),
                shape = MaterialTheme.shapes.small
            ) {
                Text(
                    text = stringResource(R.string.welcome_get_started),
                    fontSize = 18.sp,
                    fontFamily = SpaceGroteskFontFamily,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}
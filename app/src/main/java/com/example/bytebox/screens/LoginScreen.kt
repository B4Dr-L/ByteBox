package com.example.bytebox.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.bytebox.R
import com.example.bytebox.data.viewmodels.UserViewModel
import com.example.bytebox.navigation.Screen
import com.example.bytebox.ui.theme.*

@Composable
fun LoginScreen(navController: NavController, userViewModel: UserViewModel) {
    // États pour les champs de saisie
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    // Utilisateur connecté actuel (null si déconnecté)
    val user by userViewModel.loggedInUser.observeAsState()

    // États pour gérer les erreurs d'affichage
    var emptyFieldsError by remember { mutableStateOf(false) }
    val isLoginError by userViewModel.isError.observeAsState(initial = false)

    // Réinitialiser l'état d'erreur à l'entrée de l'écran
    LaunchedEffect(Unit) {
        userViewModel.isError.value = false
    }

    // Observer si l'utilisateur est connecté, puis naviguer vers Home
    LaunchedEffect(user) {
        if (user != null) {
            navController.navigate(Screen.Home.route) {
                popUpTo(Screen.Welcome.route) { inclusive = true }
            }
            userViewModel.loggedInUser.value = null
        }
    }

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
                .background(ByteBoxBackGround)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Text(
                text = stringResource(R.string.login_title),
                style = MaterialTheme.typography.headlineMedium,
                color = ByteBoxText,
                fontFamily = SpaceGroteskFontFamily,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Email:
            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    if (it.isNotBlank()) emptyFieldsError = false
                },
                label = { Text(stringResource(R.string.label_email), fontFamily = SpaceGroteskFontFamily) },
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.small,
                isError = emptyFieldsError && email.isBlank(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = ByteBoxText,
                    unfocusedTextColor = ByteBoxText,
                    focusedContainerColor = ByteBoxNavBar,
                    unfocusedContainerColor = ByteBoxNavBar,
                    unfocusedBorderColor = ByteBoxOutline,
                    focusedBorderColor = ByteBoxOutline,
                    focusedLabelColor = ByteBoxLabel,
                    unfocusedLabelColor = ByteBoxLabel,
                    cursorColor = ByteBoxButton,
                    errorContainerColor = ByteBoxNavBar,
                    errorBorderColor = Color.Red
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Password:
            OutlinedTextField(
                value = password,
                onValueChange = {
                    password = it
                    if (it.isNotBlank()) emptyFieldsError = false
                },
                label = { Text(stringResource(R.string.label_password), fontFamily = SpaceGroteskFontFamily) },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.small,
                isError = emptyFieldsError && password.isBlank(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = ByteBoxText,
                    unfocusedTextColor = ByteBoxText,
                    focusedContainerColor = ByteBoxNavBar,
                    unfocusedContainerColor = ByteBoxNavBar,
                    unfocusedBorderColor = ByteBoxOutline,
                    focusedBorderColor = ByteBoxOutline,
                    focusedLabelColor = ByteBoxLabel,
                    unfocusedLabelColor = ByteBoxLabel,
                    cursorColor = ByteBoxButton,
                    errorContainerColor = ByteBoxNavBar,
                    errorBorderColor = Color.Red
                )
            )

            // Affichage de l'erreur si les champs sont vides
            if (emptyFieldsError) {
                Text(
                    text = stringResource(R.string.login_error_empty),
                    color = Color.Red,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(top = 8.dp),
                    fontFamily = SpaceGroteskFontFamily
                )
            }

            // Affichage de l'erreur de connexion si les identifiants sont incorrects
            else if (isLoginError) {
                Text(
                    text = stringResource(R.string.login_error_incorrect),
                    color = Color.Red,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(top = 8.dp),
                    fontFamily = SpaceGroteskFontFamily
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    // Vérifier si les champs ne sont pas vides avant de connecter
                    if (email.isBlank() || password.isBlank()) {
                        emptyFieldsError = true
                    } else {
                        emptyFieldsError = false
                        userViewModel.login(email, password)
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = ByteBoxButton),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = MaterialTheme.shapes.small
            ) {
                Text(
                    text = stringResource(R.string.login_button),
                    fontSize = 18.sp,
                    fontFamily = SpaceGroteskFontFamily,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = stringResource(R.string.login_no_account_prompt),
                    color = ByteBoxLabel,
                    fontFamily = SpaceGroteskFontFamily
                )
                Text(
                    text = stringResource(R.string.login_signup_link),
                    color = ByteBoxButton,
                    fontWeight = FontWeight.Bold,
                    fontFamily = SpaceGroteskFontFamily,
                    modifier = Modifier.clickable {
                        navController.navigate(Screen.SignUp.route)
                    }
                )
            }
        }
    }
}
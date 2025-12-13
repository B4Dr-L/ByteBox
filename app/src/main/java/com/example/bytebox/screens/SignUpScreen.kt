package com.example.bytebox.screens

import android.util.Patterns
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
import com.example.bytebox.data.model.UserEntity
import com.example.bytebox.navigation.Screen
import com.example.bytebox.ui.theme.*

@Composable
fun SignUpScreen(navController: NavController, userViewModel: UserViewModel) {
    // États pour les champs de saisie
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    // États pour gérer les erreurs d'affichage
    var nameError by remember { mutableStateOf(false) }
    var emailError by remember { mutableStateOf(false) }
    var emailTakenError by remember { mutableStateOf(false) }
    var passwordError by remember { mutableStateOf(false) }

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
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Text(
                text = stringResource(R.string.signup_title),
                style = MaterialTheme.typography.headlineMedium,
                color = ByteBoxText,
                fontFamily = SpaceGroteskFontFamily,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(32.dp))

            OutlinedTextField(
                value = name,
                onValueChange = {
                    name = it
                    nameError = false
                },
                label = { Text(stringResource(R.string.label_name), fontFamily = SpaceGroteskFontFamily) },
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.small,
                isError = nameError,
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
            if (nameError) {
                Text(
                    text = stringResource(R.string.signup_error_name_empty),
                    color = Color.Red,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.align(Alignment.Start).padding(top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Email:
            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    emailError = false
                },
                label = { Text(stringResource(R.string.label_email), fontFamily = SpaceGroteskFontFamily) },
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.small,
                isError = emailError || emailTakenError,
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
            // Vérifier si l'adresse e-mail est valide
            if (emailError) {
                Text(
                    text = stringResource(R.string.signup_error_email_invalid),
                    color = Color.Red,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.align(Alignment.Start).padding(top = 4.dp)
                )
            }
            // Vérifier si l'adresse e-mail est déjà utilisée
            else if (emailTakenError) {
                Text(
                    text = stringResource(R.string.signup_error_email_taken),
                    color = Color.Red,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.align(Alignment.Start).padding(top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Password:
            OutlinedTextField(
                value = password,
                onValueChange = {
                    password = it
                    passwordError = false
                },
                label = { Text(stringResource(R.string.label_password), fontFamily = SpaceGroteskFontFamily) },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.small,
                isError = passwordError,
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
            // Vérifier si le mot de passe est valide
            if (passwordError) {
                Text(
                    text = stringResource(R.string.signup_error_password_policy),
                    color = Color.Red,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.align(Alignment.Start).padding(top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    // Réinitialiser les erreurs avant validation
                    nameError = false
                    emailError = false
                    passwordError = false

                    // Validation : Le nom ne doit pas être vide
                    if (name.isBlank()) nameError = true

                    // Validation : Format de l'email
                    if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) emailError = true

                    // Validation : Mot de passe (8+ chars, au moins 1 lettre et 1 chiffre)
                    val hasLetter = password.any { it.isLetter() }
                    val hasDigit = password.any { it.isDigit() }
                    if (password.length < 8 || !hasLetter || !hasDigit) passwordError = true

                    // Si tout est valide, tenter l'inscription
                    if (!nameError && !emailError && !passwordError) {
                        val newUser = UserEntity(name = name, email = email, password = password)
                        userViewModel.signUp(
                            user = newUser,
                            onSuccess = {
                                // Navigation vers le login en cas de succès
                                navController.navigate(Screen.Login.route) {
                                    popUpTo(Screen.Login.route) { inclusive = true }
                                }
                            },
                            onError = {
                                emailTakenError = true
                            }
                        )
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = ByteBoxButton),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = MaterialTheme.shapes.small
            ) {
                Text(
                    text = stringResource(R.string.signup_button),
                    fontSize = 18.sp,
                    fontFamily = SpaceGroteskFontFamily,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}
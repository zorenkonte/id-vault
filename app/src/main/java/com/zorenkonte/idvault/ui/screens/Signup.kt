package com.zorenkonte.idvault.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Divider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SignupScreen(modifier: Modifier = Modifier) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordVisibility: Boolean by remember { mutableStateOf(false) }
    var checked by remember { mutableStateOf(false) }

    Box (
        // Style
        modifier = modifier
            .fillMaxSize()
            .background(color = Color(0xFF4B57DB))){
        // Content
        Column (
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 150.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card (
                modifier = Modifier.fillMaxSize(),
                colors = CardDefaults.cardColors(
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(16.dp, 16.dp, 0.dp, 0.dp),
            ) {
                Column (
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(text = "Get Started",
                        modifier = Modifier.padding(52.dp),
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF4B57DB)
                    )

//                    Spacer(Modifier.height(32.dp))

//                    Name
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        placeholder = { Text("Enter Your name") },
                        label = { Text("Name") },
                        shape = RoundedCornerShape(16.dp),
                    )

                    Spacer(Modifier.height(16.dp))

//                    Email
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        placeholder = { Text("Enter Your Email") },
                        label = { Text("Email") },
                        shape = RoundedCornerShape(16.dp),
                    )

                    Spacer(Modifier.height(16.dp))

//                    Password
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        placeholder = { Text("Enter Your Password") },
                        label = { Text("Password") },
                        shape = RoundedCornerShape(16.dp),
                        visualTransformation = if (passwordVisibility) VisualTransformation.None else PasswordVisualTransformation(),
                    )

                    Spacer(Modifier.height(16.dp))

//                    Confirm Password
                    OutlinedTextField(
                        value = confirmPassword,
                        onValueChange = { confirmPassword = it },
                        placeholder = { Text("Confirm Your Password") },
                        label = { Text("Confirm Password") },
                        shape = RoundedCornerShape(16.dp),
                        visualTransformation = if (passwordVisibility) VisualTransformation.None else PasswordVisualTransformation(),
                    )

                    Spacer(Modifier.height(12.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Checkbox(
                                checked = checked,
                                onCheckedChange = { checked = it }
                            )
                            Text(text = "Remember me",
                                color = Color(0xFF4B57DB),
                                fontSize = 14.sp,
                            )
                        }
                        TextButton(onClick = { println("Clicked") }) { Text(text = "Forgot Password?",
                            color = Color(0xFF4B57DB),
                            fontSize = 14.sp,) }
                    }

//                    Login Button
                    Button(
                        onClick = { println("Clicked") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 42.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF4B57DB)
                        )
                    ) {
                        Text("Signup", fontWeight = FontWeight.SemiBold)
                    }

//                    Spacer(modifier = Modifier.height(24.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp),
//                            .alpha(0.6f),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(text = "Already have an account?",
                            modifier = Modifier.alpha(0.8f),
                            color = Color.DarkGray,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                        TextButton(onClick = { println("Clicked") }) {
                            Text(text = "Login",
                                modifier = Modifier.alpha(0.8f),
                                color = Color(0xFF4B57DB),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium)
                        }

//                        Divider(modifier = Modifier.weight(1f)) // Left Divider
//                        Text(
//                            text = "Sign in with",
//                            modifier = Modifier.padding(horizontal = 8.dp),
//                            color = Color.DarkGray,
//                            fontSize = 14.sp,
//                            fontWeight = FontWeight.Medium
//                        ) // Middle Text
//                        Divider(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun SignupScreenPreview() {
    SignupScreen()
}
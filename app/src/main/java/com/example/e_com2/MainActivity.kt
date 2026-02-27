package com.example.e_com2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                App()
            }
        }
    }
}

@Composable
fun App() {

    val products = listOf(
        Product("Running Shoes", 2999, R.drawable.running_shoes),
        Product("Football Shoes", 3499, R.drawable.football_shoes),
        Product("Basketball Shoes", 3999, R.drawable.basketball_shoes),
        Product("Gym Shoes", 2499, R.drawable.gym_shoes),
        Product("Gym Bag", 1499, R.drawable.gym_bag),
        Product("Sports Backpack", 1799, R.drawable.sports_backpack)
    )

    // FIXED HERE
    var screen by remember { mutableStateOf("login") }

    val cart = remember { mutableStateListOf<Product>() }

    when (screen) {

        "login" -> LoginScreen(
            onLoginSuccess = { screen = "home" },
            onSignupClick = { screen = "signup" }
        )

        "signup" -> SignupScreen {
            screen = "login"
        }

        "home" -> HomeScreen(
            products = products,
            cart = cart,
            goToCart = { screen = "cart" },
            onLogout = { screen = "login" }
        )

        "cart" -> CartScreen(
            cart = cart,
            onBack = { screen = "home" },
            onPlaceOrder = {
                if (cart.isNotEmpty()) {
                    screen = "payment"
                }
            }
        )

        "payment" -> PaymentScreen(
            onDone = { screen = "success" },
            onBack = { screen = "cart" }
        )

        "success" -> SuccessScreen(
            onContinue = {
                cart.clear()
                screen = "home"
            }
        )
    }
}
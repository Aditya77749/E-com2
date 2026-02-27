package com.example.e_com2

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    products: List<Product>,
    cart: MutableList<Product>,
    goToCart: () -> Unit,
    onLogout: () -> Unit
) {
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {

                Spacer(Modifier.height(24.dp))
                Text(
                    "Sports Store",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(16.dp)
                )

                Divider()

                NavigationDrawerItem(
                    label = { Text("Home") },
                    selected = true,
                    onClick = { scope.launch { drawerState.close() } }
                )

                NavigationDrawerItem(
                    label = { Text("Cart") },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        goToCart()
                    }
                )

                Spacer(Modifier.weight(1f))
                Divider()

                NavigationDrawerItem(
                    label = { Text("Logout") },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        onLogout()
                    }
                )

                Spacer(Modifier.height(16.dp))
            }
        }
    ) {

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Sports Store") },
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch { drawerState.open() }
                        }) {
                            Icon(Icons.Default.Menu, contentDescription = null)
                        }
                    },
                    actions = {
                        TextButton(onClick = goToCart) {
                            Text("Cart (${cart.size})")
                        }
                    }
                )
            }
        ) { padding ->

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.padding(padding),
                contentPadding = PaddingValues(8.dp)
            ) {
                items(products) { product ->

                    val isInCart = cart.contains(product)

                    Card(
                        modifier = Modifier
                            .padding(8.dp)
                            .fillMaxWidth()
                    ) {
                        Column {

                            Image(
                                painter = painterResource(product.image),
                                contentDescription = product.name,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(150.dp),
                                contentScale = ContentScale.Crop
                            )

                            Column(Modifier.padding(8.dp)) {
                                Text(product.name)
                                Text("₹${product.price}")

                                Spacer(Modifier.height(6.dp))

                                Button(
                                    onClick = {
                                        if (isInCart) cart.remove(product)
                                        else cart.add(product)
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = if (isInCart)
                                        ButtonDefaults.buttonColors(
                                            containerColor = MaterialTheme.colorScheme.error
                                        )
                                    else ButtonDefaults.buttonColors()
                                ) {
                                    Text(if (isInCart) "Remove from Cart" else "Add to Cart")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
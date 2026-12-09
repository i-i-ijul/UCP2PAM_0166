package com.example.ucp2.uicontroller

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ucp2.uicontroller.route.DestinasiDetail
import com.example.ucp2.uicontroller.route.DestinasiEdit
import com.example.ucp2.uicontroller.route.DestinasiEntry
import com.example.ucp2.uicontroller.route.DestinasiHome
import com.example.ucp2.uicontroller.route.DestinasiLogin
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ucp2.uicontroller.route.DestinasiRegister
import com.example.ucp2.view.DetailHewanScreen
import com.example.ucp2.view.EditHewanScreen
import com.example.ucp2.view.EntryHewanScreen
import com.example.ucp2.view.HomeScreen
import com.example.ucp2.view.LoginScreen
import com.example.ucp2.view.RegisterScreen
import com.example.ucp2.viewmodel.LoginViewModel
import com.example.ucp2.viewmodel.PenyediaViewModel
import com.example.ucp2.viewmodel.RegisterViewModel

@Composable
fun DataHewanApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    HostNavigasi(navController = navController, modifier = modifier)
}

@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = DestinasiLogin.route,
        modifier = modifier

    ) {

        composable(DestinasiLogin.route) {
            val loginViewModel: LoginViewModel =
                viewModel(factory = PenyediaViewModel.Factory)

            LoginScreen(
                onLogin = { email, password ->
                    loginViewModel.login(email, password) {
                        navController.navigate(DestinasiHome.route) {
                            popUpTo(DestinasiLogin.route) {
                                inclusive = true
                            }
                            launchSingleTop = true
                        }
                    }
                },
                onRegisterClick = {
                    navController.navigate(DestinasiRegister.route)
                }
            )
        }
        composable(DestinasiRegister.route) {
            val registerViewModel: RegisterViewModel =
                viewModel(factory = PenyediaViewModel.Factory)
            RegisterScreen(
                onRegister = { username, email, password ->
                    registerViewModel.register(username, email, password)
                },
                onLoginClick = {
                    navController.navigate(DestinasiLogin.route)
                }
            )
        }
        composable(DestinasiHome.route) {
            HomeScreen(
                navigateToItemEntry = { navController.navigate(DestinasiEntry.route)},
                navigateToItemUpdate = {
                    navController.navigate("${DestinasiDetail.route}/${it}")
                }
            )
        }
        composable(DestinasiEntry.route) {
            EntryHewanScreen(
                navigateBack = { navController.navigate(DestinasiHome.route) }
            )
        }
        composable(
            route = DestinasiDetail.routeWithArgs,
            arguments = listOf(navArgument(DestinasiDetail.itemIdArg) {
                type = NavType.IntType
            })
        ) {
            DetailHewanScreen(
                navigateToEditItem = {
                    navController.navigate("${DestinasiEdit.route}/$it")
                },
                navigateBack = { navController.navigate(DestinasiHome.route) }
            )
        }
        composable(
            route = DestinasiEdit.routeWithArgs,
            arguments = listOf(navArgument(DestinasiEdit.itemIdArg) {
                type = NavType.IntType
            })
        ) {
            EditHewanScreen(
                navigateBack = { navController.navigate(DestinasiHome.route) },
                onNavigateUp = { navController.navigateUp() }
            )
        }
    }
}

package servando.contreras.practicaautenticacion_contrerasjimenezservando

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.google.firebase.auth.FirebaseAuth
import servando.contreras.practicaautenticacion_contrerasjimenezservando.presentacion.home.HomeScreen
import servando.contreras.practicaautenticacion_contrerasjimenezservando.presentacion.inicial.InicialScreen
import servando.contreras.practicaautenticacion_contrerasjimenezservando.presentacion.login.LoginScreen
import servando.contreras.practicaautenticacion_contrerasjimenezservando.presentacion.signup.SignUpScreen


@Composable
fun NavigationWrapper(navHostController: NavHostController, auth: FirebaseAuth) {

    NavHost(navHostController, startDestination = "inicial") {
        composable("inicial") {
            InicialScreen(
                navigationToLogin = { navHostController.navigate("login") },
                naviationToSignUp = { navHostController.navigate("signUp") }
            )
        }
        composable("login") {
            LoginScreen(
                auth = auth,
                onLoginSuccess = {
                    navHostController.navigate("home") {
                        popUpTo("inicial") { inclusive = true }
                    }
                }
            )
        }
        composable("signUp") {
            SignUpScreen(
                auth = auth,
                onSignUpSuccess = {
                    navHostController.navigate("home") {
                        popUpTo("inicial") { inclusive = true }
                    }
                }
            )
        }
        composable("home") {
            HomeScreen(
                email = auth.currentUser?.email ?: "",
                onLogout = {
                    auth.signOut()
                    navHostController.navigate("inicial") {
                        popUpTo("home") { inclusive = true }
                    }
                }
            )
        }
    }
}
package com.example.hudumapay.navigations

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.hudumapay.ui.screens.main.MainScreen
import com.example.hudumapay.ui.screens.payments.BillPaymentScreen
import com.example.hudumapay.ui.screens.payments.BillReceiptScreen
import com.example.hudumapay.ui.screens.payments.ElectricityPaymentScreen
import com.example.hudumapay.ui.screens.payments.ElectricityReceiptScreen
import com.example.hudumapay.ui.screens.payments.InternetPaymentScreen
import com.example.hudumapay.ui.screens.payments.WaterPaymentScreen
import com.example.hudumapay.ui.theme.screens.loginscreen.LoginScreen
import com.example.hudumapay.ui.theme.screens.signup.SignupScreen

@Composable
fun AppNavHost(navController: NavHostController = rememberNavController(),
        startDestination:String = ROUTE_MAIN){
    NavHost(navController = navController, startDestination = startDestination) {
        composable(ROUTE_LOGIN) { LoginScreen(navController) }
        composable(ROUTE_SIGNUP) { SignupScreen(navController) }
        composable(ROUTE_MAIN) { MainScreen(navController) }
        composable(ROUTE_ELECTRICITY) { ElectricityPaymentScreen(navController) }
        composable(
            route = "electricity_receipt/{meter}/{amount}/{units}/{token}"
        ) { backStackEntry ->

            ElectricityReceiptScreen(
                navController = navController,
                meterNumber = backStackEntry.arguments?.getString("meter") ?: "",
                amount = backStackEntry.arguments?.getString("amount") ?: "",
                units = backStackEntry.arguments?.getString("units") ?: "",
                token = backStackEntry.arguments?.getString("token") ?: ""
            )
        }
        composable(ROUTE_BILL) {
            BillPaymentScreen(navController)
        }

        composable(
            route = "bill_receipt/{service}/{account}/{amount}/{txnId}"
        ) { backStackEntry ->

            BillReceiptScreen(
                navController = navController,
                service = backStackEntry.arguments?.getString("service") ?: "",
                accountNumber = backStackEntry.arguments?.getString("account") ?: "",
                amount = backStackEntry.arguments?.getString("amount") ?: "",
                transactionId = backStackEntry.arguments?.getString("txnId") ?: ""
            )
        }

        composable("water") { WaterPaymentScreen(navController) }
        composable("internet") { InternetPaymentScreen(navController) }



    }



}


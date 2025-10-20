package com.baonhutminh.ui_th2_navandoop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.baonhutminh.ui_th2_navandoop.ui.screen.GetStartFirtScreen
import com.baonhutminh.ui_th2_navandoop.ui.screen.GetStartSecondScreen
import com.baonhutminh.ui_th2_navandoop.ui.screen.GetStartThirdScreen
import com.baonhutminh.ui_th2_navandoop.ui.screen.SplashScreen


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
           MainApp()
        }
    }
}

data class TextContent(val title:String, val content:String)

@Composable
fun MainApp() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "splash"){


            composable("splash"){
                SplashScreen (
                    onNavigationToStartFirt={
                        navController.navigate("getstartfirt")
                    }
                )
            }

            composable(route="getstartfirt"){
                GetStartFirtScreen(
                    clickNext_toSecond={
                        navController.navigate("getstartsecond")
                    },
                    clickSkip={
                        navController.navigate("splash")
                    }

                )
            }
            composable(route="getstartsecond"){
                GetStartSecondScreen(
                    clickNext_toThrid = {
                        navController.navigate("getstartthird")
                    },
                    clickSkip = {
                        navController.navigate("splash")
                    },
                    clickBack = {
                        navController.popBackStack()
                    }
                )
            }

            composable(route="getstartthird"){
                GetStartThirdScreen(
                    clickGetStarted = {
                        navController.navigate("splash")
                    },
                    clickBack = {
                        navController.popBackStack()
                    },
                    clickSkip = {navController.navigate("splash")}
                )

            }
        }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MainApp()
}
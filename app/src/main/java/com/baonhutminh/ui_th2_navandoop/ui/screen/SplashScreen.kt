package com.baonhutminh.ui_th2_navandoop.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.baonhutminh.ui_th2_navandoop.ui.theme.LightBlue

@Composable
fun SplashScreen(onNavigationToStartFirt:()-> Unit){
    Column(
        modifier = Modifier.fillMaxSize().clickable(onClick = onNavigationToStartFirt),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
        ){

        Image(
            painter = painterResource(id=com.baonhutminh.ui_th2_navandoop.R.drawable.uth),
            contentDescription = "UTH image",
            modifier = Modifier.size(120.dp)
        )
        Text(text="UTH SmartTasks",
            color= LightBlue,
            fontWeight = FontWeight.Bold,
            fontSize = 35.sp
        )
    }

}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SplashScreen(onNavigationToStartFirt={})
}
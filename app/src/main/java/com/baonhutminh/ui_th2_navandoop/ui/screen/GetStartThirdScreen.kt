package com.baonhutminh.ui_th2_navandoop.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.baonhutminh.ui_th2_navandoop.R
import com.baonhutminh.ui_th2_navandoop.TextContent
import com.baonhutminh.ui_th2_navandoop.ui.screen.TextContent3.textcontent3
import com.baonhutminh.ui_th2_navandoop.ui.theme.Gray00
import com.baonhutminh.ui_th2_navandoop.ui.theme.LightBlue
import com.baonhutminh.ui_th2_navandoop.ui.theme.White


object TextContent3{
    val textcontent3 by mutableStateOf(
        TextContent("Reminder Notification","The advantage of this application is that it also provides reminders for you so you don't forget to keep doing your assignments well and according to the time you have set")
    )

}

@Composable
fun GetStartThirdScreen(clickGetStarted:()-> Unit,clickBack:()->Unit ,clickSkip:()->Unit){
    Column(Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Row(Modifier.fillMaxWidth().padding(50.dp),
            verticalAlignment = Alignment.CenterVertically){
            ChiMuc(Gray00,Gray00,LightBlue)
            Spacer(Modifier.weight(1f))
            Text(
                text="skip",
                modifier = Modifier.clickable(onClick = clickSkip),
                color=LightBlue
            )
        }
        Spacer(modifier= Modifier.height(100.dp))
        Image(
            painter = painterResource(id= R.drawable.getstartthird_img),
            contentDescription = "Image Get Start Second Screen",
            modifier = Modifier.size(320.dp)
        )

        Text(text=textcontent3.title,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp)
        )

        Text(
            text=textcontent3.content,
            textAlign = TextAlign.Center,
            fontSize = 16.sp,
            modifier = Modifier.width(320.dp).height(280.dp)
        )

        Row(Modifier
            .width(380.dp)
            .height(60.dp)){

            IconButton(
                onClick = clickBack,
                Modifier
                    .size(60.dp)
                ,
                colors = IconButtonColors(containerColor = LightBlue, contentColor = White,LightBlue,White)
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "arrow back"
                )
            }
            Spacer(Modifier.width(30.dp))
            Button (
                onClick = clickGetStarted,
                modifier = Modifier
                    .width(290.dp)
                    .height(60.dp),
                shape = RoundedCornerShape(30.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = LightBlue,
                    contentColor = Color.White
                )
            ){
                Text(text="Get Started")
            }
        }


    }

}
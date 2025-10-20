package com.baonhutminh.ui_th2_navandoop.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.baonhutminh.ui_th2_navandoop.R
import com.baonhutminh.ui_th2_navandoop.TextContent
import com.baonhutminh.ui_th2_navandoop.ui.screen.TextContent1.textcontent1
import com.baonhutminh.ui_th2_navandoop.ui.theme.Gray00
import com.baonhutminh.ui_th2_navandoop.ui.theme.LightBlue


object TextContent1{
    val textcontent1 by mutableStateOf(TextContent("Easy Time Management","With management based on priority and daily tasks, it will give you convenience in managing and determining the tasks that must be done first"))
}

@Composable
fun GetStartFirtScreen(clickNext_toSecond: () -> Unit,clickSkip: () -> Unit){
    Column(Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Row(Modifier.fillMaxWidth().padding(50.dp),
            verticalAlignment = Alignment.CenterVertically){
            ChiMuc(LightBlue,Gray00,Gray00)
            Spacer(Modifier.weight(1f))
            Text(
                text="skip",
                modifier = Modifier.clickable(onClick = clickNext_toSecond),
                color=LightBlue
            )
        }
        Spacer(modifier= Modifier.height(100.dp))
        Image(
            painter = painterResource(id= R.drawable.getstartfirt_img),
                contentDescription = "Image Get Start Firt Screen",
            modifier = Modifier.size(320.dp)
        )

        Text(text=textcontent1.title,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp)
        )

        Text(
            text=textcontent1.content,
            textAlign = TextAlign.Center,
            fontSize = 16.sp,
            modifier = Modifier.width(320.dp).height(280.dp)
            )

        Button (
            onClick = clickNext_toSecond,
            modifier = Modifier
                .width(380.dp)
                .height(60.dp),
            shape = RoundedCornerShape(30.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = LightBlue,
                contentColor = Color.White
            )
        ){
            Text(text="Next")
        }

    }
}


@Composable
fun ChiMuc(color1:Color,color2:Color,color3: Color){
    Row(){
        Box(
            modifier = Modifier
                .padding(horizontal = 4.dp)
                .clip(CircleShape)
                .size(10.dp)
                .background(color1)
        )
        Box(
            modifier = Modifier
                .padding(horizontal = 4.dp)
                .clip(CircleShape)
                .size(10.dp)
                .background(color2)
        )
        Box(
            modifier = Modifier
                .padding(horizontal = 4.dp)
                .clip(CircleShape)
                .size(10.dp)
                .background(color3)
        )
    }
}



@Preview(showBackground = true)
@Composable
fun G1() {
    //GetStartFirtScreen {  }
}
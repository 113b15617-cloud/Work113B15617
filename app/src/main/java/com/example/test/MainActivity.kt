package com.example.test

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF0D0E12)) {
                DrinkOrderApp()
            }
        }
    }
}

data class Drink(val name: String, val icon: String, val themeGradient: Brush, val themeColor: Color)

val NeonPurple = Color(0xFFBD00FF)
val NeonBlue = Color(0xFF00E0FF)
val NeonPink = Color(0xFFFF005C)
val ThaiOrange = Color(0xFFFF8C00) // 泰奶橘
val ThaiDarkOrange = Color(0xFFFF4500)
val MatchaGreen = Color(0xFF32CD32) // 抹茶綠
val MatchaDarkGreen = Color(0xFF006400)

@Composable
fun DrinkOrderApp() {

    val drinks = listOf(
        Drink(
            "珍珠奶茶 / BOBA TEA", 
            "🧋", 
            Brush.horizontalGradient(listOf(NeonPurple, NeonBlue)),
            NeonBlue
        ),
        Drink(
            "泰式奶茶 / THAI TEA", 
            "🍹", 
            Brush.horizontalGradient(listOf(ThaiOrange, ThaiDarkOrange)),
            ThaiOrange
        ),
        Drink(
            "抹茶拿鐵 / MATCHA", 
            "🍵", 
            Brush.horizontalGradient(listOf(MatchaGreen, MatchaDarkGreen)),
            MatchaGreen
        )
    )

    var selectedDrink by remember { mutableStateOf(drinks[0]) }
    var selectedSugar by remember { mutableStateOf("全糖") }
    var selectedIce by remember { mutableStateOf("正常冰") }
    var orderResult by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "🥤 FUTURE DRINK",
            style = TextStyle(
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                brush = Brush.horizontalGradient(listOf(Color.White, selectedDrink.themeColor))
            ),
            modifier = Modifier.padding(bottom = 24.dp)
        )

        Text(
            text = "選擇飲料 / DRINK",
            fontWeight = FontWeight.Medium,
            color = selectedDrink.themeColor,
            fontSize = 16.sp,
            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
        )
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            drinks.forEach { drink ->
                val shortName = drink.name.split(" / ")[0]
                NeumorphicButton(
                    text = shortName,
                    isSelected = selectedDrink == drink,
                    activeColor = drink.themeColor,
                    onClick = { selectedDrink = drink; orderResult = "" }
                )
            }
        }

        NeumorphicCard(isPressed = true, containerColor = Color(0xFF161920)) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(140.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color.Black)
                        .border(2.dp, selectedDrink.themeGradient, RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(selectedDrink.icon, fontSize = 80.sp)
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = selectedDrink.name,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "甜度 / SUGAR",
            fontWeight = FontWeight.Medium,
            color = selectedDrink.themeColor,
            fontSize = 16.sp,
            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            val sugars = listOf("全糖", "半糖", "無糖")
            sugars.forEach { sugar ->
                NeumorphicButton(
                    text = sugar,
                    isSelected = selectedSugar == sugar,
                    activeColor = selectedDrink.themeColor,
                    onClick = { selectedSugar = sugar; orderResult = "" }
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "冰塊 / ICE",
            fontWeight = FontWeight.Medium,
            color = selectedDrink.themeColor,
            fontSize = 16.sp,
            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            val iceOptions = listOf("正常冰", "少冰", "去冰")
            iceOptions.forEach { ice ->
                NeumorphicButton(
                    text = ice,
                    isSelected = selectedIce == ice,
                    activeColor = selectedDrink.themeColor,
                    onClick = { selectedIce = ice; orderResult = "" }
                )
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .clip(RoundedCornerShape(30.dp))
                .background(selectedDrink.themeGradient)
                .clickable { 
                    val drinkName = selectedDrink.name.split(" / ")[0]
                    orderResult = "你點的是：$drinkName + $selectedSugar + $selectedIce" 
                },
            contentAlignment = Alignment.Center
        ) {
            Text(
                "✅ 確認訂單 / CONFIRM",
                color = Color.Black,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        if (orderResult.isNotEmpty()) {
            Spacer(modifier = Modifier.height(20.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .border(2.dp, selectedDrink.themeGradient, RoundedCornerShape(12.dp))
                    .background(Color(0xFF1A1D27))
                    .padding(16.dp)
            ) {
                Text(
                    text = orderResult,
                    color = selectedDrink.themeColor,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}


@Composable
fun NeumorphicCard(
    isPressed: Boolean = false,
    containerColor: Color,
    content: @Composable () -> Unit
) {
    val cornerRadius = 16.dp
    val shadowColor = if (isPressed) Color.Black else Color(0xFF1F222B)
    val lightColor = if (isPressed) Color(0xFF060709) else Color(0xFF22262F)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .then(
                if (isPressed) {
                    Modifier
                        .shadow(4.dp, RoundedCornerShape(cornerRadius), clip = false)
                        .background(containerColor, RoundedCornerShape(cornerRadius))
                        .border(1.dp, lightColor, RoundedCornerShape(cornerRadius))
                } else {
                    Modifier
                        .shadow(8.dp, RoundedCornerShape(cornerRadius), ambientColor = shadowColor, spotColor = shadowColor)
                        .background(containerColor, RoundedCornerShape(cornerRadius))
                        .border(1.dp, lightColor, RoundedCornerShape(cornerRadius))
                }
            )
    ) {
        content()
    }
}

@Composable
fun RowScope.NeumorphicButton(
    text: String,
    isSelected: Boolean,
    activeColor: Color,
    onClick: () -> Unit
) {
    val cornerRadius = 10.dp
    val inactiveBorder = Modifier.border(1.dp, Color(0xFF2F3444), RoundedCornerShape(cornerRadius))

    Box(
        modifier = Modifier
            .weight(1f)
            .height(50.dp)
            .clip(RoundedCornerShape(cornerRadius))
            .then(if (isSelected) Modifier.border(2.dp, activeColor, RoundedCornerShape(cornerRadius)) else inactiveBorder)
            .background(if (isSelected) Color(0xFF2A2A2A) else Color(0xFF1A1D27))
            .clickable { onClick() },
        contentAlignment = Alignment.Center

    ) {
        Text(
            text = text,
            fontWeight = FontWeight.Medium,
            color = if (isSelected) Color.White else Color(0xFF8A8F9F),
            fontSize = 14.sp
        )
    }
}
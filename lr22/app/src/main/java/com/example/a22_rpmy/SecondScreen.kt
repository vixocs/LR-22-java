package com.example.a22_rpmy

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun SecondScreen(
    navController: NavController,
) {
    val context = LocalContext.current

    // Получаем данные напрямую из того же object
    val isHot = OrderViewModel.isHot.value

    val needMilk = OrderViewModel.needMilk.value
    val needCream = OrderViewModel.needCream.value
    val needSugar = OrderViewModel.needSugar.value
    val needSyrup = OrderViewModel.needSyrup.value

    val isPickUp = OrderViewModel.isPickUp.value

    Column(
        modifier = Modifier
            .padding(16.dp)
            .background(Color.LightGray)
            .fillMaxSize(),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Ваш заказ:", style = MaterialTheme.typography.headlineMedium)

        Text("Тип: ${if (isHot) "Горячий" else "Холодный"}")

        Text("Добавки:", style = MaterialTheme.typography.titleMedium)
        if (needMilk) Text("• Молоко")
        if (needCream) Text("• Сливки")
        if (needSugar) Text("• Сахар")
        if (needSyrup) Text("• Сироп")
        if (!needMilk && !needCream && !needSugar && !needSyrup) Text("• Без добавок")

        Text("Способ получения: ${if (isPickUp) "Самовывоз" else "Доставка"}")

        Button(
            onClick = {
                Toast.makeText(context, "Приложение сделал ВВВ", Toast.LENGTH_LONG).show()
                navController.popBackStack() },
            modifier = Modifier.padding(top = 20.dp)
        ) {
            Text("Назад к выбору")
        }
    }
}

@Composable
@Preview(showBackground = true)
fun SecondScreenPreview(){
    SecondScreen(navController = rememberNavController())
}
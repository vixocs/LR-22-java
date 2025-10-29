package com.example.a22_rpmy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.a22_rpmy.ui.theme._22RPMYTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _22RPMYTheme {
                val navController = rememberNavController()
                NavGraph(navController = navController)
            }
        }
    }
}

@Composable
fun MainScreen(
    navController: NavController
    // Убираем viewModel из параметров
){
    // Получаем данные напрямую из object
    val isHot = OrderViewModel.isHot.value
    val needMilk = OrderViewModel.needMilk.value
    val needCream = OrderViewModel.needCream.value
    val needSugar = OrderViewModel.needSugar.value
    val needSyrup = OrderViewModel.needSyrup.value
    val isPickUp = OrderViewModel.isPickUp.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.LightGray),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Checkbox(
                        checked = isHot,
                        onCheckedChange = { OrderViewModel.setTemperature(true) }
                    )
                    Text(text = "Горячий", modifier = Modifier.padding(16.dp))
                }

                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Checkbox(
                        checked = !isHot,
                        onCheckedChange = { OrderViewModel.setTemperature(false) }
                    )
                    Text(text = "Холодный", modifier = Modifier.padding(16.dp))
                }
            }

            Box(modifier = Modifier
                .background(color = if (isHot) Color.Red else Color.Blue, CircleShape)
                .size(120.dp)
            )
        }

        Column (
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Text(text = "Выберете добавку", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(vertical = 10.dp))

            Row {
                Checkbox(
                    checked = needMilk,
                    onCheckedChange = { OrderViewModel.toggleMilk() }
                )
                Text(text = "Молоко", modifier = Modifier.padding(16.dp))
            }

            Row {
                Checkbox(
                    checked = needCream,
                    onCheckedChange = { OrderViewModel.toggleCream() }
                )
                Text(text = "Сливки", modifier = Modifier.padding(16.dp))
            }

            Row {
                Checkbox(
                    checked = needSugar,
                    onCheckedChange = { OrderViewModel.toggleSugar() }
                )
                Text(text = "Сахар", modifier = Modifier.padding(16.dp))
            }

            Row {
                Checkbox(
                    checked = needSyrup,
                    onCheckedChange = { OrderViewModel.toggleSyrup() }
                )
                Text(text = "Сироп", modifier = Modifier.padding(16.dp))
            }
        }

        Text(text = "Выберите способ получения товара", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(vertical = 10.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = isPickUp,
                onCheckedChange = { OrderViewModel.setPickUp(true) }
            )
            Text(text = "Самовывоз")

            Checkbox(
                checked = !isPickUp,
                onCheckedChange = { OrderViewModel.setPickUp(false) }
            )
            Text(text = "Доставка")
        }

        Button(
            onClick = {
                navController.navigate(SealedScreens.Second.route)
            }
        ) {
            Text(text = "Подтвердить заказ")
        }
    }
}

@Composable
@Preview(showBackground = true)
fun MainScreenPreview(){
    MainScreen(
        navController = rememberNavController()
    )
}
package ru.module2.practice

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

private val primaryColor = Color(0xFF415F91)
private val secondaryColor = Color(0xFF565F71)

// Задание 8
@Composable
fun WaterTracker() {
    var waterCount by rememberSaveable { mutableIntStateOf(100) }
    var streak by rememberSaveable { mutableIntStateOf(0) }
    Column(Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {
        Text("Трекер воды", fontSize = 32.sp,
            fontWeight = FontWeight.Bold, color = primaryColor)
        Spacer(Modifier.height(48.dp))
        Text("$waterCount мл", fontSize = 48.sp,
            fontWeight = FontWeight.Bold, color = secondaryColor)
        Spacer(Modifier.height(24.dp))
        Button(onClick = { waterCount += 250 },
            colors = ButtonDefaults.buttonColors(backgroundColor = primaryColor,
                contentColor = Color.White)) {
            Text("+250 мл", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
        Button(onClick = {
            streak = if (waterCount >= 1500) streak + 1 else 0
            waterCount = 0
        }, colors = ButtonDefaults.buttonColors(backgroundColor = primaryColor,
            contentColor = Color.White)) {
            Text("Завершить день")
        }
        Spacer(Modifier.height(16.dp))
        Text("Дней подряд с 1500 мл и больше: $streak", textAlign = TextAlign.Center)
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 640)
@Composable fun WaterTrackerPreview() = PracticeTheme { WaterTracker() }

// Задание 10
data class Product(val id: Int, val name: String, val price: Int)
data class Cart(val products: List<Product>)

@Composable
fun ShoppingCartScreen() {
    var products by remember { mutableStateOf(listOf(
        Product(0, "Товар #1", 100),
        Product(1, "Товар #2", 150),
        Product(2, "Товар #3", 56)
    )) }
    val totalSum = products.sumOf { it.price }
    val context = LocalContext.current
    Column(Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())) {
        products.forEach { product ->
            Text("${product.name} - ${product.price} рублей")
        }
        Spacer(Modifier.height(10.dp))
        Text("Товаров на сумму: $totalSum рублей")
        AddProductSection {
            val nextProducts = products + Product(
                id = products.size,
                name = "Товар #${products.size + 1}",
                price = Random.nextInt(0, 100)
            )
            products = nextProducts
            if (nextProducts.sumOf { it.price } > 500) {
                Toast.makeText(context, "Доставка бесплатная!", Toast.LENGTH_SHORT).show()
            }
        }
        RemoveProductSection(products.isNotEmpty()) {
            products = products.dropLast(1)
        }
    }
}

@Composable
fun AddProductSection(onAdd: () -> Unit) {
    Button(onClick = onAdd) { Text("Добавить товар") }
}

@Composable
fun RemoveProductSection(hasProducts: Boolean, onRemove: () -> Unit) {
    if (hasProducts) {
        Button(onClick = onRemove) { Text("Удалить товар") }
    }
}

@Preview(showBackground = true)
@Composable fun ShoppingCartPreview() = PracticeTheme { ShoppingCartScreen() }

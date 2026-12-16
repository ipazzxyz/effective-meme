package mephi.practice.module2

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.*
import androidx.compose.ui.draw.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.*
import androidx.compose.ui.text.*
import androidx.compose.ui.text.style.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*

import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import kotlin.random.Random

@Composable
fun WaterTracker() {
    var water by rememberSaveable { mutableIntStateOf(100) }
    var streak by rememberSaveable { mutableIntStateOf(0) }
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Трекер воды", style = MaterialTheme.typography.headlineLarge)
        Text("$water мл", style = MaterialTheme.typography.displaySmall)
        Text("Дней подряд: $streak")
        Button(onClick = { water += 250 }) { Text("+250 мл") }
        Button(onClick = {
            streak = if (water >= 1500) streak + 1 else 0
            water = 0
        }) { Text("Завершить день") }
    }
}

private data class Product(val id: Int, val price: Int)

@Composable
fun ShoppingCart() {
    var products by remember { mutableStateOf(listOf(Product(1, 100), Product(2, 150), Product(3, 56))) }
    val context = LocalContext.current
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        products.forEach { product -> Text("Товар #${product.id} — ${product.price} рублей") }
        Text("Товаров на сумму: ${products.sumOf(Product::price)} рублей")
        Button(onClick = {
            products = products + Product(products.size + 1, Random.nextInt(0, 100))
            if (products.sumOf(Product::price) > 500) {
                Toast.makeText(context, "Доставка бесплатная!", Toast.LENGTH_SHORT).show()
            }
        }) { Text("Добавить товар") }
        if (products.isNotEmpty()) {
            Button(onClick = { products = products.dropLast(1) }) { Text("Удалить товар") }
        }
    }
}

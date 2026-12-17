package mephi.practice.cart

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import kotlin.random.Random

private const val FREE_DELIVERY_THRESHOLD = 500
private data class Product(val id: Int, val price: Int)

@Composable
fun ShoppingCart() {
    val context = LocalContext.current
    val products = remember {
        mutableStateListOf(Product(1, 100), Product(2, 150), Product(3, 56))
    }

    // Сумма всегда соответствует текущему списку, даже после удаления.
    fun totalPrice() = products.sumOf { product -> product.price }

    fun addProduct() {
        val product = Product(id = products.size + 1, price = Random.nextInt(0, 100))
        products.add(product)

        // Показываем уведомление только при добавлении, а не при перерисовке экрана.
        if (totalPrice() > FREE_DELIVERY_THRESHOLD) {
            Toast.makeText(context, "Доставка бесплатная!", Toast.LENGTH_SHORT).show()
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        products.forEach { product ->
            Text("Товар #${product.id} — ${product.price} рублей")
        }
        Text("Товаров на сумму: ${totalPrice()} рублей")

        Button(onClick = ::addProduct) {
            Text("Добавить товар")
        }
        if (products.isNotEmpty()) {
            Button(onClick = { products.removeAt(products.lastIndex) }) {
                Text("Удалить товар")
            }
        }
    }
}

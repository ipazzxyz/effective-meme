package mephi.practice.water

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.*
import androidx.compose.ui.text.*
import androidx.compose.ui.text.style.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*

@Preview
@Composable
fun CornerCircle() {
    Box(Modifier.size(240.dp, 120.dp).background(Color.Black), contentAlignment = Alignment.TopEnd) {
        Image(painterResource(R.drawable.circle), "Круг")
    }
}

@Preview
@Composable
fun StretchedCircle() {
    Box(Modifier.size(240.dp, 120.dp).background(Color.Blue), contentAlignment = Alignment.Center) {
        Image(painterResource(R.drawable.circle), "Фиолетовый круг", Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds, colorFilter = ColorFilter.tint(Color(0xFF802B8B)))
    }
}

private data class Contact(
    val name: String,
    val patronymic: String,
    val surname: String,
    val phone: String?,
    val address: String
)

private val contacts = listOf(
    Contact("Евгений", "Андреевич", "Лукашин", "+7 495 495 95 95",
        "г. Москва, 3-я улица Строителей, д. 25, кв. 12"),
    Contact("Василий", "Егорович", "Кузякин", null,
        "Ивановская область, дер. Крутово, д. 4"),
    Contact("Людмила", "Прокофьевна", "Калугина", "+7 495 788 78 78",
        "г. Москва, Большая Никитская, д. 43, кв. 290")
)

@Composable
private fun ContactColumn(contact: Contact, modifier: Modifier = Modifier,
                          alignment: Alignment.Horizontal = Alignment.Start) {
    Column(modifier, horizontalAlignment = alignment) {
        ProvideTextStyle(MaterialTheme.typography.bodyMedium.copy(lineHeight = 17.sp)) {
            Text("Имя: ${contact.name}")
            Text("Отчество: ${contact.patronymic}")
            Text("Фамилия: ${contact.surname}")
            Text("Мобильный телефон: ${contact.phone ?: "---"}")
            Text("Адрес: ${contact.address}")
        }
    }
}

@Preview(showBackground = true, widthDp = 392)
@Composable
fun SingleContact() {
    ContactColumn(contacts.first())
}

@Preview(showBackground = true, widthDp = 392)
@Composable
fun ContactList() {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        contacts.forEach {
            ContactColumn(it, Modifier.fillMaxWidth().background(Color.LightGray).padding(8.dp),
                Alignment.CenterHorizontally)
        }
    }
}

@Preview(showBackground = true, widthDp = 392)
@Composable
fun ContactRow() {
    Row(Modifier.fillMaxWidth().background(Color.LightGray).padding(8.dp),
        verticalAlignment = Alignment.CenterVertically) {
        ContactColumn(contacts.first(), Modifier.weight(1f), Alignment.CenterHorizontally)
        Image(painterResource(R.drawable.circle), null, Modifier.size(24.dp))
    }
}

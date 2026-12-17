package mephi.practice.module2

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

@Composable
fun Hello(name: String?) {
    Text(if (name == null) "Имя не задано" else "Привет, $name!")
}

@Preview(name = "portrait", showSystemUi = true, widthDp = 360, heightDp = 640)
@Preview(name = "landscape", showSystemUi = true, widthDp = 640, heightDp = 360)
@Preview(name = "round", showSystemUi = true, device = "spec:width=200dp,height=200dp,isRound=true",
    showBackground = true, backgroundColor = 0xFFFFFF00)
@Composable
fun HelloPreview() {
    Hello("Максим")
}

@Preview
@Composable
fun TextStyles() {
    val phrase = stringResource(R.string.compose_description)
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(phrase, Modifier.fillMaxWidth(), color = Color(0xFF247C25), fontSize = 16.sp,
            fontStyle = androidx.compose.ui.text.font.FontStyle.Italic, textAlign = TextAlign.Center)
        Text(phrase, maxLines = 1, overflow = TextOverflow.Ellipsis)
        Text(phrase, Modifier.background(Color.Green), color = Color.Black, fontSize = 24.sp,
            textDecoration = TextDecoration.Underline,
            style = TextStyle(textIndent = TextIndent(firstLine = 48.sp)))
    }
}

@Preview
@Composable
fun StyledButton() {
    Button(onClick = {}, modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp), border = BorderStroke(2.dp, Color.Gray),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.LightGray, contentColor = Color.Black)) {
        Text("Нажми на меня")
    }
}

@Preview
@Composable
fun Initials() {
    Box(Modifier.fillMaxWidth().height(100.dp).background(Color.LightGray).padding(vertical = 16.dp),
        contentAlignment = Alignment.Center) {
        Box(Modifier.fillMaxHeight().aspectRatio(1f, matchHeightConstraintsFirst = true)
            .background(Color(0xFFFF5722), CircleShape), contentAlignment = Alignment.Center) {
            Text("МБ", color = Color.Black)
        }
    }
}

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

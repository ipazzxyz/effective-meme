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
        Text("Кнопка")
    }
}

@Preview
@Composable
fun Initials() {
    Box(Modifier.fillMaxWidth().height(100.dp).background(Color.LightGray).padding(vertical = 16.dp),
        contentAlignment = Alignment.Center) {
        Box(Modifier.fillMaxHeight().aspectRatio(1f, matchHeightConstraintsFirst = true)
            .background(Color(0xFF4F378B), CircleShape), contentAlignment = Alignment.Center) {
            Text("МБ", color = Color.White)
        }
    }
}

@Composable
fun CircleSamples() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Box(Modifier.size(240.dp, 120.dp).background(Color.Black), contentAlignment = Alignment.TopEnd) {
            Image(painterResource(R.drawable.circle), "Круг")
        }
        Box(Modifier.size(240.dp, 120.dp).background(Color.Blue), contentAlignment = Alignment.Center) {
            Image(painterResource(R.drawable.circle), "Фиолетовый круг", Modifier.fillMaxSize(),
                contentScale = ContentScale.FillBounds, colorFilter = ColorFilter.tint(Color(0xFFAA50EF)))
        }
    }
}

@Composable
fun LayoutSamples() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Image(painterResource(R.drawable.circle), null)
                Text("Заголовок", style = MaterialTheme.typography.titleLarge)
                Text("Описание")
            }
        }
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Заголовок", style = MaterialTheme.typography.titleLarge)
                Text("Описание")
                Button(onClick = {}) { Text("Подробнее") }
            }
        }
        Card(Modifier.fillMaxWidth()) {
            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("Заголовок", style = MaterialTheme.typography.titleLarge)
                    Text("Описание")
                }
                Image(painterResource(R.drawable.circle), null)
            }
        }
    }
}

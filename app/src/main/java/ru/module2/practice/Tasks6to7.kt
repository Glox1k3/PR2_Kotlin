package ru.module2.practice

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Задание 6
@Composable
fun CircleCorner() {
    Box(Modifier.size(240.dp, 120.dp).background(Color.Black),
        contentAlignment = Alignment.TopEnd) {
        Image(painterResource(R.drawable.circle), "Оранжевый круг",
            modifier = Modifier.size(48.dp))
    }
}

@Composable
fun CircleScaled() {
    Box(Modifier.size(240.dp, 120.dp).background(Color.Blue),
        contentAlignment = Alignment.Center) {
        Image(painterResource(R.drawable.circle), "Фиолетовый круг",
            modifier = Modifier.fillMaxSize(), contentScale = ContentScale.FillBounds,
            colorFilter = ColorFilter.tint(Color(0xFF7B1FA2)))
    }
}

@Preview(showBackground = true)
@Composable fun CircleCornerPreview() = CircleCorner()
@Preview(showBackground = true)
@Composable fun CircleScaledPreview() = CircleScaled()

// Задание 7
data class Contact(val name: String, val patronymic: String, val surname: String,
    val phone: String, val address: String) {
    fun lines() = listOf("Имя: $name", "Отчество: $patronymic", "Фамилия: $surname",
        "Мобильный телефон: $phone", "Адрес: $address")
}

private val contacts = listOf(
    Contact("Евгений", "Андреевич", "Лукашин", "+7 495 495 95 95",
        "г. Москва, 3-я улица Строителей, д. 25, кв. 12"),
    Contact("Василий", "Егорович", "Кузякин", "---",
        "Ивановская область, дер. Крутово, д. 4"),
    Contact("Людмила", "Прокофьевна", "Калугина", "+7 495 788 78 78",
        "Москва, Большая Никитская, д. 43, кв. 290")
)

@Composable
fun ContactColumn(contact: Contact, modifier: Modifier = Modifier,
    centered: Boolean = false) {
    Column(modifier = modifier,
        horizontalAlignment = if (centered) Alignment.CenterHorizontally else Alignment.Start) {
        contact.lines().forEach { line ->
            Text(line, fontSize = 14.sp, lineHeight = 16.sp, letterSpacing = 0.sp,
                textAlign = if (centered) TextAlign.Center else TextAlign.Start)
        }
    }
}

@Composable
fun ContactsList() {
    Column(Modifier.fillMaxWidth().padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)) {
        contacts.forEach { contact ->
            ContactColumn(contact, Modifier.fillMaxWidth().background(Color.LightGray)
                .padding(8.dp), centered = true)
        }
    }
}

@Composable
fun ContactRow(contact: Contact) {
    Row(Modifier.fillMaxWidth().padding(8.dp).background(Color.LightGray).padding(8.dp),
        verticalAlignment = Alignment.CenterVertically) {
        ContactColumn(contact, Modifier.weight(1f), centered = true)
        Spacer(Modifier.width(8.dp))
        Image(painterResource(R.drawable.star), "Избранный контакт", Modifier.size(24.dp))
    }
}

@Composable
fun ContactExamples() {
    Column(Modifier.verticalScroll(rememberScrollState())) {
        ContactColumn(contacts.first())
        Spacer(Modifier.height(16.dp))
        ContactsList()
        Spacer(Modifier.height(16.dp))
        ContactRow(contacts.first())
    }
}

@Preview(name = "ContactColumn", showSystemUi = true)
@Composable fun ContactColumnPreview() = PracticeTheme { ContactColumn(contacts.first()) }
@Preview(name = "List", showSystemUi = true)
@Composable fun ListPreview() = PracticeTheme { ContactsList() }
@Preview(name = "ContactRow", showSystemUi = true)
@Composable fun ContactRowPreview() = PracticeTheme { ContactRow(contacts.first()) }


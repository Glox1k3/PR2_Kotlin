package ru.module2.practice

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextIndent
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Задание 1
@Composable
fun Hello(name: String?) {
    Text(text = if (name == null) "Имя не задано" else "Привет, $name!")
}

// Задание 2
@Composable
fun HelloPreviewContent(round: Boolean = LocalConfiguration.current.isScreenRound) = Box(
    Modifier.fillMaxSize().background(if (round) Color.Yellow else Color.White),
    contentAlignment = Alignment.Center) {
    Hello("Андрей")
}

@Preview(name = "portrait", showSystemUi = true,
    device = "spec:width=411dp,height=891dp,orientation=portrait")
@Preview(name = "landscape", showSystemUi = true,
    device = "spec:width=411dp,height=891dp,orientation=landscape")
@Preview(name = "round", showSystemUi = true, showBackground = true,
    backgroundColor = 0xFFFFFF00,
    device = "spec:width=200dp,height=200dp,isRound=true")
@Composable
fun HelloPreview() = PracticeTheme { HelloPreviewContent() }

@Composable
fun RoundPreviewDemo() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Box(Modifier.size(200.dp).clip(CircleShape)) {
            HelloPreviewContent(round = true)
        }
    }
}

// Задание 3
@Composable
fun TextGreen() {
    Text(
        text = stringResource(R.string.compose_description),
        modifier = Modifier.fillMaxWidth(),
        color = Color.Green, fontSize = 16.sp,
        fontStyle = FontStyle.Italic, textAlign = TextAlign.Center
    )
}

@Composable
fun TextOneLine() {
    Text(text = stringResource(R.string.compose_description),
        modifier = Modifier.fillMaxWidth(), maxLines = 1,
        overflow = TextOverflow.Ellipsis)
}

@Composable
fun TextIndented() {
    Text(text = stringResource(R.string.compose_description),
        modifier = Modifier.fillMaxWidth(),
        style = TextStyle(color = Color.Black, fontSize = 24.sp,
            background = Color.Green, textDecoration = TextDecoration.Underline,
            textIndent = TextIndent(firstLine = 48.sp)))
}

@Composable
fun TextStyles() = Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
    TextGreen(); TextOneLine(); TextIndented()
}

@Preview(name = "Текст с курсивом", showBackground = true)
@Composable fun TextGreenPreview() = PracticeTheme { TextGreen() }
@Preview(name = "Одна строка", showBackground = true)
@Composable fun TextOneLinePreview() = PracticeTheme { TextOneLine() }
@Preview(name = "Абзац", showBackground = true)
@Composable fun TextIndentedPreview() = PracticeTheme { TextIndented() }

// Задание 4
@Composable
fun SampleButton() {
    Button(onClick = {},
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(2.dp, Color.Gray),
        elevation = ButtonDefaults.elevation(defaultElevation = 4.dp),
        colors = ButtonDefaults.buttonColors(backgroundColor = Color.LightGray,
            contentColor = Color.Black)) {
        Text("Нажми на меня")
    }
}

@Preview(showBackground = true)
@Composable fun ButtonPreview() = PracticeTheme { SampleButton() }

// Задание 5
@Composable
fun InitialsBox() {
    Box(Modifier.fillMaxWidth().height(100.dp).background(Color.LightGray),
        contentAlignment = Alignment.Center) {
        Box(Modifier.padding(vertical = 16.dp).fillMaxHeight().aspectRatio(1f)
            .background(Color(0xFFFF5722), CircleShape),
            contentAlignment = Alignment.Center) {
            Text("КАВ", color = Color.Black)
        }
    }
}

@Preview(showBackground = true)
@Composable fun InitialsPreview() = PracticeTheme { InitialsBox() }


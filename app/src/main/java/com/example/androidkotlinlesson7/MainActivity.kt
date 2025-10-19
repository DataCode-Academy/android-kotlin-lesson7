package com.example.androidkotlinlesson7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.androidkotlinlesson7.ui.theme.AndroidKotlinLesson7Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var isDarkTheme by remember { mutableStateOf(false) }

            AndroidKotlinLesson7Theme(darkTheme = isDarkTheme) {
                ThemeShowcaseScreen(
                    isDarkTheme = isDarkTheme,
                    onThemeToggle = { isDarkTheme = !isDarkTheme }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ThemeShowcaseScreen(
    isDarkTheme: Boolean,
    onThemeToggle: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Lesson 7: Theming") },
                actions = {
                    TextButton(onClick = onThemeToggle) {
                        Text(
                            text = if (isDarkTheme) "☀️ Light" else "🌙 Dark",
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Typography Section
            TypographySection()

            HorizontalDivider()

            // Color Scheme Section
            ColorSchemeSection()

            HorizontalDivider()

            // Components Section
            ComponentsSection()
        }
    }
}

@Composable
fun TypographySection() {
    Text(
        text = "Typography Styles",
        style = MaterialTheme.typography.headlineMedium,
        color = MaterialTheme.colorScheme.primary
    )

    Spacer(modifier = Modifier.height(8.dp))

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Display Large",
                style = MaterialTheme.typography.displayLarge
            )
            Text(
                text = "Headline Large",
                style = MaterialTheme.typography.headlineLarge
            )
            Text(
                text = "Title Large",
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = "Body Large: This is the default body text style used for regular content.",
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = "Body Medium: Slightly smaller body text for secondary content.",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Label Small: Used for captions and small labels",
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}

@Composable
fun ColorSchemeSection() {
    Text(
        text = "Color Scheme",
        style = MaterialTheme.typography.headlineMedium,
        color = MaterialTheme.colorScheme.primary
    )

    Spacer(modifier = Modifier.height(8.dp))

    // Primary Colors
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ColorCard(
            modifier = Modifier.weight(1f),
            title = "Primary",
            backgroundColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary
        )
        ColorCard(
            modifier = Modifier.weight(1f),
            title = "Secondary",
            backgroundColor = MaterialTheme.colorScheme.secondary,
            contentColor = MaterialTheme.colorScheme.onSecondary
        )
    }

    // Secondary Colors
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ColorCard(
            modifier = Modifier.weight(1f),
            title = "Tertiary",
            backgroundColor = MaterialTheme.colorScheme.tertiary,
            contentColor = MaterialTheme.colorScheme.onTertiary
        )
        ColorCard(
            modifier = Modifier.weight(1f),
            title = "Error",
            backgroundColor = MaterialTheme.colorScheme.error,
            contentColor = MaterialTheme.colorScheme.onError
        )
    }

    // Surface Colors
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ColorCard(
            modifier = Modifier.weight(1f),
            title = "Surface",
            backgroundColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface
        )
        ColorCard(
            modifier = Modifier.weight(1f),
            title = "Background",
            backgroundColor = MaterialTheme.colorScheme.background,
            contentColor = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Composable
fun ColorCard(
    modifier: Modifier = Modifier,
    title: String,
    backgroundColor: androidx.compose.ui.graphics.Color,
    contentColor: androidx.compose.ui.graphics.Color
) {
    Card(
        modifier = modifier.height(100.dp),
        colors = CardDefaults.cardColors(
            containerColor = backgroundColor,
            contentColor = contentColor
        )
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun ComponentsSection() {
    Text(
        text = "Material Components",
        style = MaterialTheme.typography.headlineMedium,
        color = MaterialTheme.colorScheme.primary
    )

    Spacer(modifier = Modifier.height(8.dp))

    // Buttons
    Text(
        text = "Buttons",
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.secondary
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Button(onClick = { }) {
            Text("Filled")
        }
        FilledTonalButton(onClick = { }) {
            Text("Tonal")
        }
        OutlinedButton(onClick = { }) {
            Text("Outlined")
        }
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ElevatedButton(onClick = { }) {
            Text("Elevated")
        }
        TextButton(onClick = { }) {
            Text("Text Button")
        }
    }

    Spacer(modifier = Modifier.height(8.dp))

    // Cards
    Text(
        text = "Cards",
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.secondary
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Card(
            modifier = Modifier.weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("Filled Card")
            }
        }

        OutlinedCard(
            modifier = Modifier.weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("Outlined Card")
            }
        }
    }

    Spacer(modifier = Modifier.height(8.dp))

    // Switches and Checkboxes
    Text(
        text = "Selection Controls",
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.secondary
    )

    var switchState by remember { mutableStateOf(true) }
    var checkboxState by remember { mutableStateOf(true) }

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Switch")
            Spacer(modifier = Modifier.width(8.dp))
            Switch(
                checked = switchState,
                onCheckedChange = { switchState = it }
            )
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Checkbox")
            Spacer(modifier = Modifier.width(8.dp))
            Checkbox(
                checked = checkboxState,
                onCheckedChange = { checkboxState = it }
            )
        }
    }

    Spacer(modifier = Modifier.height(8.dp))

    // Chips
    Text(
        text = "Chips",
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.secondary
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        AssistChip(
            onClick = { },
            label = { Text("Assist") }
        )
        FilterChip(
            selected = true,
            onClick = { },
            label = { Text("Filter") }
        )
        SuggestionChip(
            onClick = { },
            label = { Text("Suggestion") }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ThemePreviewLight() {
    AndroidKotlinLesson7Theme(darkTheme = false) {
        ThemeShowcaseScreen(
            isDarkTheme = false,
            onThemeToggle = { }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ThemePreviewDark() {
    AndroidKotlinLesson7Theme(darkTheme = true) {
        ThemeShowcaseScreen(
            isDarkTheme = true,
            onThemeToggle = { }
        )
    }
}
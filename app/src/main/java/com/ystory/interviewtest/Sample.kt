package com.ystory.interviewtest

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// ----------------------
// UI State
// ----------------------
data class SampleUiState(
    val title: String,
    val description: String,
    val items: List<String>
)

// ----------------------
// Screen
// ----------------------
@Composable
fun SampleScreen(
    uiState: SampleUiState,
    onPrimaryClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Header(title = uiState.title)

        Spacer(modifier = Modifier.height(8.dp))

        ContentCard(
            description = uiState.description,
            items = uiState.items
        )

        Spacer(modifier = Modifier.weight(1f))

        PrimaryButton(
            text = "Primary Action",
            onClick = onPrimaryClick
        )
    }
}

// ----------------------
// Components
// ----------------------
@Composable
fun Header(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge
    )
}

@Composable
fun ContentCard(
    description: String,
    items: List<String>
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            items.forEach {
                Text(
                    text = "• $it",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit
) {
    Button(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick
    ) {
        Text(text = text)
    }
}

// ----------------------
// Preview
// ----------------------
@Preview(showBackground = true)
@Composable
fun SampleScreenPreview() {
    SampleScreen(
        uiState = SampleUiState(
            title = "Sample Title",
            description = "This is a sample description.",
            items = listOf("Item 1", "Item 2", "Item 3")
        )
    )
}

/*
 * 本来はThemeで色やTypographyを管理するが、
 * 制限時間の都合で簡略化している
 */

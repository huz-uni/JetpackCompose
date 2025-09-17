package com.huz.jetpackcompose.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.huz.jetpackcompose.data.model.DummyItem
import com.huz.jetpackcompose.ui.theme.JetpackComposeTheme

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel() // Hilt provides the ViewModel
) {
    val dummyItems by viewModel.dummyItems.collectAsState()
    // If using a UI state class: val uiState by viewModel.uiState.collectAsState()

    // if (uiState.isLoading) {
    //     Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
    //         CircularProgressIndicator()
    //     }
    // } else if (uiState.error != null) {
    //     Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
    //         Text(text = "Error: ${uiState.error}")
    //     }
    // } else {
        if (dummyItems.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                // Potentially show a loading indicator or empty state message initially
                // Text(text = "No items to display. Loading...")
                 CircularProgressIndicator() // Show a loader while the initial list is fetched
            }
        } else {
            LazyColumn(
                modifier = modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(dummyItems, key = { item -> item.id }) { item ->
                    DummyListItem(item = item)
                }
            }
        }
    // }
}

@Composable
fun DummyListItem(item: DummyItem, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = item.title,
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = item.description,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DummyListItemPreview() {
    JetpackComposeTheme {
        DummyListItem(item = DummyItem(1, "Sample Title", "This is a sample description for preview purposes."))
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview_Empty() {
    JetpackComposeTheme {
        // For preview, you might need a way to provide a preview ViewModel
        // or show a specific state directly.
        // Here, we simulate the empty state or an initial loading state.
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(text = "No items available or loading...")
        }
    }
}

// To effectively preview HomeScreen with data, you would typically need a Fake HomeViewModel
// or pass dummy data directly to a variant of HomeScreen for preview purposes.

package app.bird_images.presentation

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import app.bird_images.presentation.viewmodel.BirdViewModel
import coil.compose.SubcomposeAsyncImage
import coil.request.ImageRequest
import kotlinx.coroutines.launch

@Composable
fun BirdScreen(viewModel: BirdViewModel = hiltViewModel()) {

    val state by viewModel.state.collectAsState()
    val scope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFB3E5FC),
                        Color(0xFFE1F5FE)
                    )
                )
            )
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            ->
            Spacer(Modifier.height(28.dp))
            Text(
                "Bird Paradise",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                color = Color(0xFF0D3B66)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .weight(1f), contentAlignment = Alignment.Center
            ) {

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 360.dp)
                        .padding(8.dp),
                    shape = MaterialTheme.shapes.large,
                    elevation = CardDefaults.cardElevation(12.dp)
                ) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        when {
                            state.isLoading -> {
                                CircularProgressIndicator()
                            }

                            state.error != null -> {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("Error: ${state.error}")
                                    Spacer(Modifier.height(8.dp))
                                    Button(onClick = { viewModel.fetchBirdImage() }) { Text("Retry") }
                                }
                            }

                            state.imageUrl != null -> {
                                val imageUrl = state.imageUrl
                                Crossfade(
                                    targetState = imageUrl,
                                    animationSpec = tween(480)
                                ) { url ->
                                    var pressScale by remember { mutableStateOf(1f) }
                                    val scale by animateFloatAsState(targetValue = pressScale)
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        modifier = Modifier.fillMaxSize()
                                    ) {
                                        SubcomposeAsyncImage(
                                            model = ImageRequest.Builder(LocalContext.current)
                                                .data(url)
                                                .crossfade(true)
                                                .build(),
                                            contentDescription = "Bird",
                                            modifier = Modifier
                                                .padding(top = 48.dp)
                                                .size(300.dp)
                                                .scale(scale)
                                                .clip(CircleShape),
                                            contentScale = ContentScale.Crop,
                                            loading = {
                                                Box(
                                                    modifier = Modifier
                                                        .size(300.dp)
                                                        .background(
                                                            brush = Brush.linearGradient(
                                                                listOf(
                                                                    Color.LightGray,
                                                                    Color.White,
                                                                    Color.LightGray
                                                                )
                                                            ),
                                                            shape = CircleShape
                                                        )
                                                )
                                            }
                                        )

                                        Spacer(Modifier.height(16.dp))

                                        Text(
                                            text = "Tap refresh to see another birb",
                                            style = MaterialTheme.typography.bodyMedium,
                                            textAlign = TextAlign.Center,
                                            color = Color(0xFF0D3B66)
                                        )
                                    }

                                    LaunchedEffect(url) { pressScale = 1.02f }
                                }
                            }
                        }
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("New Bird", color = Color.DarkGray)
                FloatingActionButton(onClick = {
                    scope.launch { viewModel.fetchBirdImage() }
                }) {
                    Icon(Icons.Default.Refresh, contentDescription = "New Birb")
                }
            }
        }
    }

}
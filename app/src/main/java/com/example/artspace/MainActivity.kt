package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceTheme {
                PaintingLayout()
            }
        }
    }
}

@Composable
fun PaintingLayout(){

    var paintingId by remember { mutableIntStateOf(1) }

    val imageResource= when(paintingId) {
        1 -> R.drawable.art_1
        2 -> R.drawable.art_2
        3 -> R.drawable.art_3
        4 -> R.drawable.art_4
        5 -> R.drawable.art_5
        6 -> R.drawable.art_6
        7 -> R.drawable.art_7
        8 -> R.drawable.art_8
        9 -> R.drawable.art_9
        10 -> R.drawable.art_10
        else -> R.drawable.art_1
    }

    val paintingTitle = when(paintingId) {
        1 -> R.string.art_1_title
        2 -> R.string.art_2_title
        3 -> R.string.art_3_title
        4 -> R.string.art_4_title
        5 -> R.string.art_5_title
        6 -> R.string.art_6_title
        7 -> R.string.art_7_title
        8 -> R.string.art_8_title
        9 -> R.string.art_9_title
        10 -> R.string.art_10_title
        else -> R.string.art_1_title
    }

    val paintingAuthor = when(paintingId) {
        1 -> R.string.art_1_author
        2 -> R.string.art_2_author
        3 -> R.string.art_3_author
        4 -> R.string.art_4_author
        5 -> R.string.art_5_author
        6 -> R.string.art_6_author
        7 -> R.string.art_7_author
        8 -> R.string.art_8_author
        9 -> R.string.art_9_author
        10 -> R.string.art_10_author
        else -> R.string.art_1_author
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = imageResource),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            alignment = Alignment.Center,
            alpha = 0.5f
        )

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            PaintingHolder(imageResource)

            Surface(
                modifier = Modifier.padding(horizontal = 24.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.8f),
                shape = MaterialTheme.shapes.medium
            ) {
                PaintingInfoCard(
                    stringResource(paintingTitle), 
                    stringResource(paintingAuthor), 
                    paintingId
                )
            }

            MovementButtons(
                onNextClick = {
                    if (paintingId < 10) paintingId++ else paintingId = 1
                },
                onPreviousClick = {
                    if (paintingId > 1) paintingId-- else paintingId = 10
                }
            )
        }
    }
}

@Composable
fun PaintingHolder(imageResource : Int)
{
    // Añadimos una superficie elevada para que parezca un cuadro real con marco
    Surface(
        modifier = Modifier.padding(20.dp),
        shadowElevation = 8.dp,
        color = MaterialTheme.colorScheme.surface
    ) {
        Image(
            painter = painterResource(id = imageResource),
            contentDescription = null,
            modifier = Modifier.padding(16.dp)
        )
    }
}


@Composable
fun PaintingInfoCard(paintingTitle : String , paintingAuthor : String, paintingId : Int){
    Column(
        modifier = Modifier.padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = paintingTitle,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = paintingAuthor,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}


@Composable
fun MovementButtons(onNextClick : () -> Unit, onPreviousClick : () -> Unit){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Button(
            onClick = onPreviousClick,
            modifier = Modifier.weight(1f)
        ) {
            Text("Previous")
        }

        Button(
            onClick = onNextClick,
            modifier = Modifier.weight(1f)
        ) {
            Text("Next")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtLayoutPreview() {
    ArtSpaceTheme {
        PaintingLayout()
    }
}
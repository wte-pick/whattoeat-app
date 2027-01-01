package com.rubp.whattoeat.feature.other

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import whattoeat.shared.generated.resources.Res
import com.rubp.whattoeat.core.theme.WteTheme
import com.rubp.whattoeat.core.ui.components.WteTopBar
import whattoeat.shared.generated.resources.moba

@Composable
fun OtherScreen (
    onReturnToHome: () -> Unit
){
    val otherStrings = WteTheme.strings.other

    Scaffold(
        topBar = {
            WteTopBar(
                onClickReturn = onReturnToHome,
                title = otherStrings.title
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(top = 100.dp, start = 30.dp, end = 30.dp),
            verticalArrangement = Arrangement.spacedBy(50.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            var cnt by remember { mutableStateOf(0) }
            val text = when {
                cnt < 5 -> otherStrings.nothingHere
                cnt < 10 -> otherStrings.whyStillClicking
                cnt < 15 -> otherStrings.reallyNothing
                cnt < 25 -> otherStrings.reachedTheEnd
                else -> otherStrings.youWin
            }


            Text(
                text = text,
                style = MaterialTheme.typography.titleLarge
            )


            ElegantButton(
                text = otherStrings.mysteryButton
            ) {
                ++cnt
            }

            if(cnt >= 25){
                AsyncImage(
                    model = Res.drawable.moba,
                    contentDescription = "moba"
                )
            }
        }
    }
}

@Composable
private fun ElegantButton(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val gradient = Brush.horizontalGradient(
        colors = listOf(
            MaterialTheme.colorScheme.primary,
            MaterialTheme.colorScheme.secondary
        )
    )

    Surface(
        modifier = modifier
            .shadow(elevation = 8.dp, shape = RoundedCornerShape(8.dp)),
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.primary
    ) {
        Box(
            modifier = Modifier
                .width(160.dp)
                .height(60.dp)
                .background(brush = gradient),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                color = MaterialTheme.colorScheme.onPrimary,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

@Preview
@Composable
fun OtherScreenPreview(){
    OtherScreen{}
}

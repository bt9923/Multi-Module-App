package com.example.home.ui.view

import android.graphics.RenderEffect
import android.graphics.Shader
import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.home.R
import com.example.home.domain.model.Match
import com.example.home.domain.model.Team

@Composable
fun ResultCard(matchData: Match, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight()
            // Clip to shape to restrict the glass boundaries
            .clip(RoundedCornerShape(dimensionResource(R.dimen.padding_24)))
            // Apply real-time background blur (API 31+)
            .graphicsLayer {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                    renderEffect = RenderEffect.createBlurEffect(
                        0f, 0f, Shader.TileMode.MIRROR
                    ).asComposeRenderEffect()
                }
            }
            // Add a semi-transparent white tint to capture ambient light
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.15f),
                        Color.White.copy(alpha = 0.05f)
                    )
                )
            )
            // Draw a subtle highlighted border mimicking a glass edge
            .border(
                width = dimensionResource(R.dimen.padding_1),
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.3f),
                        Color.Transparent
                    )
                ),
                shape = RoundedCornerShape(dimensionResource(R.dimen.padding_24))
            )
            .padding(dimensionResource(R.dimen.padding_16))
    ) {
        Row(Modifier
            .fillMaxWidth()
        ) {
            Text(
                text = "Result",
                color = Color.White,
                fontStyle = FontStyle.Italic,
                fontSize = dimensionResource(R.dimen.text_medium_size).value.sp,
                modifier = Modifier
            )
            Spacer(modifier = Modifier.weight(1f))
            AsyncImage(
                model = matchData.competitionLogoUrl,
                placeholder = painterResource(R.drawable.ic_launcher_background),
                error = painterResource(R.drawable.ic_launcher_background),
                contentDescription = "League",
                modifier = Modifier
                    .width(dimensionResource(R.dimen.icon_size_small))
                    .wrapContentHeight()
            )
        }
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = dimensionResource(R.dimen.padding_24))
        ) {
            Team(Modifier.weight(1f), matchData.homeTeam)

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "${matchData.homeScore} - ${matchData.awayScore}",
                    color = Color.White,
                    fontStyle = FontStyle.Italic,
                    modifier = Modifier
                )
                Text(
                    text = "Finished",
                    color = Color.White,
                    fontStyle = FontStyle.Italic,
                    fontSize = dimensionResource(R.dimen.text_xshort_size).value.sp,
                    modifier = Modifier
                )
            }
            Team(Modifier.weight(1f), matchData.awayTeam)
        }
    }
}

@Composable
fun Team(modifier: Modifier, team: Team) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier
            .padding(dimensionResource(R.dimen.padding_16))
    ) {
        AsyncImage(
            model = team.logoUrl,
            placeholder = painterResource(R.drawable.ic_launcher_background),
            error = painterResource(R.drawable.ic_launcher_background),
            contentDescription = "Team",
            modifier = Modifier
                .size(dimensionResource(R.dimen.icon_size))
                .clip(RoundedCornerShape(dimensionResource(R.dimen.padding_8)))
        )
        Spacer(Modifier.size(dimensionResource(R.dimen.padding_8)))
        Text(
            text = team.name,
            color = Color.White,
            textAlign = TextAlign.Center,
            fontStyle = FontStyle.Normal,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            fontSize = dimensionResource(R.dimen.text_short_size).value.sp,
            modifier = Modifier
        )
    }
}

@Preview()
@Composable
fun PreviewResultCard() {
    ResultCard(Match(
        "",
        "",
        "",
        "",
        "",
        Team("Espartanos asosiacion de futbol", ""),
        Team("Bt FC", ""),
        0,1
    ))
}
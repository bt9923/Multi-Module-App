package com.example.home.ui.view

import android.graphics.RenderEffect
import android.graphics.Shader
import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.tooling.preview.Preview
import com.dotlottie.dlplayer.Mode
import com.example.home.R
import com.lottiefiles.dotlottie.core.compose.ui.DotLottieAnimation
import com.lottiefiles.dotlottie.core.util.DotLottieSource

@Composable
fun ErrorCard(errorMessage: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(dimensionResource(R.dimen.card_size))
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
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = dimensionResource(R.dimen.padding_24))
        ) {
            DotLottieAnimation(
                source = DotLottieSource.Url("https://lottie.host/be20c282-7dd7-4800-91c2-8d407a86afb0/RFv3RiVmHr.lottie"),
                autoplay = true,
                loop = true,
                speed = 1.5f,
                useFrameInterpolation = false,
                playMode = Mode.FORWARD,
                modifier = modifier.background(Color.Black).fillMaxSize()
            )
        }
    }
}


@Preview()
@Composable
fun PreviewErrorCard() {
    ErrorCard("Bt FC")
}
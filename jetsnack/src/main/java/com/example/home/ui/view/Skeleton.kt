package com.example.home.ui.view

import android.graphics.RenderEffect
import android.graphics.Shader
import android.os.Build
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntSize
import com.example.home.R

@Composable
fun Skeleton(modifier: Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .clip(RoundedCornerShape(dimensionResource(R.dimen.padding_24)))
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
        Column(verticalArrangement = Arrangement.Center) {
            Row {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.2f)
                        .height(dimensionResource(R.dimen.padding_24))
                        .clip(RoundedCornerShape(dimensionResource(R.dimen.padding_4)))
                        .shimmerEffect()
                )
                Spacer(Modifier.weight(1f))
                Box(
                    modifier = Modifier
                        .size(dimensionResource(R.dimen.icon_size))
                        .clip(RoundedCornerShape(dimensionResource(R.dimen.padding_4)))
                        .shimmerEffect()
                )
            }
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = dimensionResource(R.dimen.padding_24))
            ) {
                Box(
                    modifier = Modifier
                        .size(dimensionResource(R.dimen.icon_size))
                        .clip(RoundedCornerShape(dimensionResource(R.dimen.padding_4)))
                        .shimmerEffect()
                )
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(dimensionResource(R.dimen.padding_8))
                ) {
                    Box(
                        modifier = Modifier
                            .height(dimensionResource(R.dimen.padding_8))
                            .width(dimensionResource(R.dimen.icon_size))
                            .shimmerEffect()
                    )
                    Spacer(modifier = Modifier.size(dimensionResource(R.dimen.padding_8)))
                    Box(
                        modifier = Modifier
                            .height(dimensionResource(R.dimen.padding_4))
                            .width(dimensionResource(R.dimen.icon_size))
                            .shimmerEffect()
                    )
                }
                Box(
                    modifier = Modifier
                        .size(dimensionResource(R.dimen.icon_size))
                        .clip(RoundedCornerShape(dimensionResource(R.dimen.padding_4)))
                        .shimmerEffect()
                )
            }
        }
    }
}

fun Modifier.shimmerEffect(): Modifier = composed {
    var size by remember { mutableStateOf(IntSize.Zero) }
    val transition = rememberInfiniteTransition(label = "shimmerTransition")
    val startOffsetX by transition.animateFloat(
        initialValue = -2 * size.width.toFloat(),
        targetValue = 2 * size.width.toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing)
        ),
        label = "shimmerAnimation"
    )

    background(
        brush = Brush.linearGradient(
            colors = listOf(
                Color(0xFFB8B8B8),
                Color(0xFFD6D6D6),
                Color(0xFFB8B8B8)
            ),
            start = Offset(startOffsetX, 0f),
            end = Offset(startOffsetX + size.width.toFloat(), size.height.toFloat())
        )
    )
        .onGloballyPositioned { size = it.size }
}

@Preview
@Composable
fun PreviewSkeleton() {
    Skeleton(modifier = Modifier)
}
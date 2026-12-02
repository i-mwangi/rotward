@file:OptIn(ExperimentalMaterial3Api::class)
package com.hexscroll.app.ui.overlay

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hexscroll.app.designsystem.theme.*
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import coil.ImageLoader
import coil.compose.AsyncImage
import coil.decode.GifDecoder
import coil.decode.ImageDecoderDecoder
import coil.request.ImageRequest
import android.os.Build
import androidx.compose.ui.platform.LocalContext

@Composable
fun ChallengeOverlayContent(state: ChallengeOverlayState, onAnswerSelected: (Int) -> Unit, onHauntComplete: () -> Unit, modifier: Modifier = Modifier) {
    AnimatedContent(targetState = state, label = "overlayState", modifier = modifier) { s ->
        when (s) {
            is ChallengeOverlayState.Quiz -> QuizContent(state = s, onAnswerSelected = onAnswerSelected)
            is ChallengeOverlayState.Haunting -> HauntContent(state = s, onComplete = onHauntComplete)
        }
    }
}

private enum class AnswerResult { NONE, CORRECT, WRONG }

@Composable
private fun QuizContent(state: ChallengeOverlayState.Quiz, onAnswerSelected: (Int) -> Unit) {
    var selectedIndex by remember { mutableIntStateOf(-1) }
    var answerResult by remember { mutableStateOf(AnswerResult.NONE) }
    var timeLeft by remember { mutableIntStateOf(state.timeLimitSeconds) }
    var locked by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        while (timeLeft > 0 && !locked) { delay(1000); timeLeft-- }
        if (!locked) {
            locked = true; answerResult = AnswerResult.WRONG
            delay(700); onAnswerSelected(-1)
        }
    }

    // Timer bar color: white until 8s, then crimson
    val timerColor = if (timeLeft <= 8) ValorCrimson else ValorWhite

    Box(modifier = Modifier.fillMaxSize().background(ValorBlack)) {
        Column(modifier = Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                // Topic pill — crimson fill
                Surface(color = ValorCrimson, shape = CircleShape) {
                    Text(text = state.question.topic.displayName.uppercase(), style = MaterialTheme.typography.labelSmall, color = ValorWhite, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp))
                }
                Text(text = "${timeLeft}s", style = MaterialTheme.typography.labelLarge, color = timerColor, fontWeight = FontWeight.Bold)
            }

            // Timer progress bar
            val progress by animateFloatAsState(targetValue = timeLeft.toFloat() / state.timeLimitSeconds, animationSpec = tween(500), label = "timerBar")
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxWidth().height(3.dp).clip(CircleShape),
                color = timerColor,
                trackColor = ValorSurface,
            )

            Spacer(Modifier.height(4.dp))

            Text(text = state.question.prompt, style = MaterialTheme.typography.titleMedium, color = ValorWhite, lineHeight = 26.sp)

            Spacer(Modifier.height(4.dp))

            state.question.options.forEachIndexed { index, option ->
                val bgColor = when {
                    answerResult == AnswerResult.NONE -> ValorSurface
                    index == state.question.correctIndex -> ValorSuccess
                    index == selectedIndex -> ValorCrimson
                    else -> ValorSurface
                }
                val textColor = when {
                    answerResult != AnswerResult.NONE && (index == state.question.correctIndex || index == selectedIndex) -> ValorWhite
                    else -> if (answerResult == AnswerResult.NONE) ValorWhite else ValorMuted
                }
                Surface(
                    onClick = {
                        if (!locked) {
                            locked = true; selectedIndex = index
                            val correct = index == state.question.correctIndex
                            answerResult = if (correct) AnswerResult.CORRECT else AnswerResult.WRONG
                            GlobalScope.launch(Dispatchers.Main) { delay(700); onAnswerSelected(index) }
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    color = bgColor,
                    shape = CircleShape,
                ) {
                    Text(text = option, style = MaterialTheme.typography.bodyMedium, color = textColor, modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp), textAlign = TextAlign.Center)
                }
            }
        }
    }
}

@Composable
private fun HauntContent(state: ChallengeOverlayState.Haunting, onComplete: () -> Unit) {
    var countdown by remember { mutableIntStateOf(state.lockoutSeconds) }
    val context = LocalContext.current

    // Pulsing crimson alpha
    val transition = rememberInfiniteTransition(label = "crimsonPulse")
    val pulseAlpha by transition.animateFloat(
        initialValue = 0.30f, targetValue = 0.50f,
        animationSpec = infiniteRepeatable(tween(1200, easing = LinearEasing), RepeatMode.Reverse),
        label = "pulseAlpha",
    )

    LaunchedEffect(Unit) {
        playHauntSound(context, HauntAssets.randomSound())
        while (countdown > 0) { delay(1000); countdown-- }
        onComplete()
    }

    val imageLoader = remember(context) {
        ImageLoader.Builder(context).components {
            if (Build.VERSION.SDK_INT >= 28) add(ImageDecoderDecoder.Factory()) else add(GifDecoder.Factory())
        }.build()
    }
    val randomImage = remember { HauntAssets.randomImage() }

    Box(modifier = Modifier.fillMaxSize().background(ValorBlack)) {
        // Pulsing crimson glow behind image
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                color = ValorCrimson.copy(alpha = pulseAlpha),
                radius = size.width * 0.65f,
                center = Offset(size.width / 2f, size.height * 0.4f),
            )
        }

        Column(
            modifier = Modifier.fillMaxSize().padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            // Headline — ExtraBold white all-caps, no glitch
            Text(
                text = state.headline.uppercase(),
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                color = ValorWhite,
                fontFamily = Montserrat,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )

            Spacer(Modifier.height(24.dp))

            // Image at full width
            AsyncImage(
                model = ImageRequest.Builder(context).data("file:///android_asset/$randomImage").build(),
                imageLoader = imageLoader,
                contentDescription = null,
                modifier = Modifier.fillMaxWidth().height(200.dp),
            )

            Spacer(Modifier.height(20.dp))

            // Explanation with crimson left border
            if (state.correctAnswer != null) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Box(modifier = Modifier.width(3.dp).height(60.dp).background(ValorCrimson))
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("Correct answer: ${state.correctAnswer}", style = MaterialTheme.typography.labelMedium, color = ValorSuccess, fontWeight = FontWeight.Bold)
                        if (state.explanation != null) Text(state.explanation, style = MaterialTheme.typography.bodySmall, color = ValorWhite)
                    }
                }
                Spacer(Modifier.height(16.dp))
            }

            state.cooldownRemainingMillis?.let { ms ->
                val mins = (ms / 60000).toInt(); val secs = ((ms % 60000) / 1000).toInt()
                Text("Locked for %02d:%02d".format(mins, secs), style = MaterialTheme.typography.labelLarge, color = ValorCrimson, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(16.dp))
            }

            Text("${state.subtext} ($countdown)", style = MaterialTheme.typography.labelMedium, color = ValorMuted, textAlign = TextAlign.Center)
        }
    }
}

@file:OptIn(ExperimentalMaterial3Api::class)
package com.hexscroll.app.ui.topics

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hexscroll.app.core.model.LearningTopic
import com.hexscroll.app.designsystem.theme.*

@Composable
fun TopicPickerScreen(
    isOnboarding: Boolean,
    onConfirm: () -> Unit,
    onBack: () -> Unit,
    viewModel: TopicPickerViewModel = hiltViewModel(),
) {
    val selected by viewModel.selected.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    var showMaxSnackbar by remember { mutableStateOf(false) }
    LaunchedEffect(showMaxSnackbar) {
        if (showMaxSnackbar) { snackbarHostState.showSnackbar("Maximum ${LearningTopic.MAX_SELECTION} topics"); showMaxSnackbar = false }
    }
    Scaffold(
        containerColor = ValorBlack,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text(if (isOnboarding) "PICK TOPICS" else "EDIT TOPICS", fontWeight = FontWeight.ExtraBold, color = ValorWhite, letterSpacing = 2.sp) },
                navigationIcon = { if (!isOnboarding) IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = ValorWhite) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = ValorBlack),
            )
        },
        bottomBar = {
            Column(Modifier.background(ValorBlack).padding(16.dp)) {
                Text(
                    text = "Pick ${LearningTopic.MIN_SELECTION}–${LearningTopic.MAX_SELECTION} topics (${selected.size} selected)",
                    style = MaterialTheme.typography.labelMedium, color = ValorMuted, fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(bottom = 10.dp)
                )
                Button(
                    onClick = { viewModel.confirm(onConfirm) }, enabled = viewModel.isValid(), modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = ValorCrimson, contentColor = ValorWhite, disabledContainerColor = ValorSurface, disabledContentColor = ValorMuted),
                    shape = CircleShape,
                ) { Text("Confirm", fontWeight = FontWeight.Bold) }
            }
        },
    ) { padding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2), contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize().padding(padding),
        ) {
            items(viewModel.allTopics) { topic ->
                val isSelected = selected.contains(topic)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(ValorSurface)
                        .then(if (isSelected) Modifier.border(2.dp, ValorCrimson, RoundedCornerShape(14.dp)) else Modifier)
                        .clickable {
                            if (isSelected) viewModel.toggle(topic)
                            else if (viewModel.canAddMore()) viewModel.toggle(topic)
                            else showMaxSnackbar = true
                        }
                        .padding(14.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(topic.displayName, style = MaterialTheme.typography.titleSmall, color = ValorWhite, fontWeight = FontWeight.Bold)
                            if (isSelected) Icon(Icons.Default.Check, null, tint = ValorCrimson, modifier = Modifier.size(16.dp))
                        }
                        Text(topic.subtitle, style = MaterialTheme.typography.bodySmall, color = ValorMuted)
                    }
                }
            }
        }
    }
}

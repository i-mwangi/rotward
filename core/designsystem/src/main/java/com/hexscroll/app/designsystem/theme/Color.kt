package com.hexscroll.app.designsystem.theme
import androidx.compose.ui.graphics.Color

// ── VALOR core palette ───────────────────────────────────────────────────────
val ValorBlack          = Color(0xFF000000)
val ValorSurface        = Color(0xFF0D0D0D)
val ValorSurfaceVariant = Color(0xFF161616)
val ValorCrimson        = Color(0xFFE8001D)
val ValorWhite          = Color(0xFFFFFFFF)
val ValorMuted          = Color(0xFF999999)
val ValorSuccess        = Color(0xFF22C55E)
val ValorOutline        = Color(0xFF222222)

// ── Semantic aliases (used in Theme.kt and composables) ───────────────────────
val Background          = ValorBlack
val SurfaceCard         = ValorSurface
val SurfaceElevated     = ValorSurfaceVariant
val TextPrimary         = ValorWhite
val TextSecondary       = ValorMuted
val TextDisabled        = Color(0xFF555555)
val CrimsonAccent       = ValorCrimson
val EmeraldPass         = ValorSuccess
val AmberWarn           = Color(0xFFF59E0B)
val DeepCrimson         = Color(0xFF5C0010)
val EmeraldContainer    = Color(0xFF1A3D2B)
val OutlineSubtle       = ValorOutline

// ── Haunt screen tokens ──────────────────────────────────────────────────────
val HauntBackground     = ValorBlack
val HauntSurface        = ValorBlack
val PhosphorRed         = ValorCrimson
val PhosphorGreen       = ValorSuccess
val CyanGlitch          = Color(0xFF00E5FF)
val BoneWhite           = ValorWhite
val ObsidianCard        = ValorSurface
val OptionUnselected    = ValorSurface
val OptionSelected      = ValorSuccess
val OptionWrong         = ValorCrimson

// ── Per-app brand colors ─────────────────────────────────────────────────────
val InstagramReelsColor = Color(0xFFE1306C)
val YouTubeShortsColor  = Color(0xFFFFB300)
val TikTokColor         = Color(0xFF00F2EA)
val FacebookReelsColor  = Color(0xFF1877F2)

// ── Crimson glow accent ──────────────────────────────────────────────────────
val CrimsonGlow         = Color(0xFFE8001D)

// ── Light scheme tokens (kept for compatibility) ─────────────────────────────
val BackgroundLight     = Color(0xFFF9F9FF)
val SurfaceLight        = Color(0xFFF9F9FF)
val OnBackgroundLight   = Color(0xFF191C20)
val OnSurfaceLight      = Color(0xFF191C20)
val CrimsonAccentLight  = Color(0xFFC4003B)
val SurfaceContainerLight     = Color(0xFFEDEDF4)
val SurfaceContainerHighLight = Color(0xFFE7E8EE)
val OnSurfaceVariantLight     = Color(0xFF44474E)
val OutlineLight              = Color(0xFF74777F)

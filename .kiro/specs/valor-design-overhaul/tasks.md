# Implementation Plan

- [x] 1. Add VALOR color tokens to Color.kt and download Montserrat ExtraBold font
  - Add ValorBlack, ValorSurface, ValorSurfaceVariant, ValorCrimson, ValorWhite, ValorMuted, ValorSuccess, ValorOutline
  - Alias legacy tokens (Background, SurfaceCard, TextPrimary, TextSecondary) to Valor equivalents
  - Download montserrat_extrabold.ttf and register FontWeight.ExtraBold in Fonts.kt
  - _Requirements: 1.1, 1.2, 1.3, 1.4, 1.5, 1.6, 1.7, 2.1_


- [x] 2. Update Theme.kt and Type.kt with VALOR palette and bold typography
  - Set dynamicColor = false in HexScrollTheme so VALOR palette is always active
  - Update dark scheme: background = ValorBlack, surface = ValorSurface, primary = ValorCrimson
  - Update Type.kt: headlines and display use ExtraBold (800), body uses Medium (500)
  - _Requirements: 1.7, 2.1, 2.2, 2.3, 2.4_


- [x] 3. Redesign HomeScreen with VALOR aesthetics
  - Replace holographic gradient with subtle crimson radial bloom at top-centre 6% alpha
  - Increase donut stroke to 22.dp, reduce track alpha to 0.12f
  - Update mode cards: active = ValorCrimson fill, inactive = ValorSurface + ValorMuted
  - Replace daily limit sub-label with a crimson pill tag
  - Remove card borders, remove shadows, use ValorSurface for all card backgrounds
  - Update top bar: transparent, ExtraBold white title
  - Add all-caps BLOCKING MODE section label with 2.sp letter spacing
  - _Requirements: 3.1, 3.2, 3.3, 3.4, 3.5, 3.6_


- [x] 4. Redesign quiz overlay
  - Background = ValorBlack
  - Topic pill = ValorCrimson CircleShape
  - Timer bar: white at start, animates to ValorCrimson at 8s and below
  - Answer buttons: ValorSurface pill (CircleShape 50%), white text
  - On answer: correct button = ValorSuccess, wrong button = ValorCrimson
  - Remove feedback banner text — button fill is the feedback
  - _Requirements: 4.1, 4.2, 4.3, 4.4, 4.5, 4.6, 4.7_


- [x] 5. Redesign haunting screen with crimson pulse glow
  - Remove CrtScanlineOverlay, GlitchOffsetText, ScreenFlickerBox
  - Add pulsing crimson Canvas layer: drawCircle alpha animates 0.30f to 0.50f at 1200ms
  - Headline: Montserrat ExtraBold white all-caps 32sp, plain Text composable
  - Image: full width AsyncImage, no background box
  - Explanation: Row with 3.dp ValorCrimson vertical Box on left, white text on right
  - _Requirements: 5.1, 5.2, 5.3, 5.4, 5.5, 5.6, 5.7, 5.8_


- [x] 6. Update TopicPickerScreen with VALOR palette
  - Background = ValorBlack
  - Topic cards: ValorSurface, selected = ValorCrimson left border 3.dp accent line, no fill change
  - Selected checkmark: ValorCrimson
  - Confirm button: ValorCrimson fill, white text, CircleShape
  - Counter badge: white Montserrat SemiBold
  - _Requirements: 1.1, 1.2, 1.3_


- [x] 7. Build, verify, and commit
  - Run ./gradlew :core:designsystem:assembleDebug :mobile:assembleDebug
  - Verify build passes with zero errors
  - Commit: v1.5.0: VALOR design overhaul — black/crimson/white palette across all screens
  - _Requirements: all_

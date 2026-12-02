# Design Document

## Color Tokens
ValorBlack = #000000, ValorSurface = #0D0D0D, ValorSurfaceVariant = #161616
ValorCrimson = #E8001D, ValorWhite = #FFFFFF, ValorMuted = #999999
ValorSuccess = #22C55E, ValorOutline = #222222
Dynamic color disabled (dynamicColor = false in HexScrollTheme)

## Typography
Add montserrat_extrabold.ttf (weight 800). Use ExtraBold for displayLarge and all headlines.
Section labels use SemiBold all-caps with letterSpacing 2.sp.
Donut centre uses ExtraBold 36sp minimum.

## HomeScreen
Background: ValorBlack. Crimson bloom: radial gradient at top-centre, 6% alpha max.
Donut strokeWidth = 22.dp. Track alpha = 0.12f.
Mode cards: active = ValorCrimson fill + white. Inactive = ValorSurface + ValorMuted.
Limit pill: CircleShape, ValorCrimson fill, white text.
All cards: ValorSurface, 16.dp radius, no border, no shadow.
Top bar: transparent, ExtraBold white 20sp.

## Quiz Overlay
Background: ValorBlack.
Topic pill: ValorCrimson fill, white text, CircleShape.
Timer bar: white until 8s remaining, then ValorCrimson.
Answer buttons: ValorSurface pill shape, white text.
Correct = ValorSuccess fill. Wrong pick = ValorCrimson, correct pick = ValorSuccess.
Feedback banner removed — button colour IS the feedback.

## Haunting Screen
Background: ValorBlack. Remove CrtScanlineOverlay, GlitchOffsetText, ScreenFlickerBox.
Crimson pulse: Canvas drawCircle with pulsing alpha 0.30f-0.50f at 1200ms behind image.
Image: full width, no background box, crimson shows through transparent areas.
Headline: Montserrat ExtraBold white all-caps 32sp.
Explanation: 3.dp ValorCrimson vertical line on left, white text on right.

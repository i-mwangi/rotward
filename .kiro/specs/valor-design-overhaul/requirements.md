# Requirements Document

## Introduction
HexScroll's current UI uses dark grey surfaces, inconsistent spacing, and a flat crimson accent that lacks impact. This spec redesigns the entire app — every screen — drawing from the VALOR brand aesthetic: pure black backgrounds, crimson red used with full intensity on a minimal number of elements, pure white text, bold Montserrat typography, and pill-shaped interactive elements. The haunting screen receives a dramatic horror treatment: black background with crimson glow, the glitch effects replaced by a blood-red radial pulse behind the asset images.

## Glossary
- **VALOR palette**: Pure black (#000000 background), crimson red (#E8001D primary accent), pure white (#FFFFFF text), near-black surface (#0D0D0D cards)
- **Crimson glow**: A radial gradient bloom of crimson at low alpha used as a dramatic background effect
- **Pill element**: A fully rounded (50% border radius) button, tag, or chip — the primary interactive shape from VALOR
- **Bold headline**: Montserrat ExtraBold or Black weight used for all large text to match VALOR's commanding typography

## Requirement 1: Global Color System
**User Story:** As a user opening the app, I want every screen to feel like a premium, intentional product with a consistent black and red identity so the app feels as serious as its purpose.

### Acceptance Criteria
1. WHEN any screen renders, the background SHALL be pure black #000000
2. WHEN any card or surface renders, it SHALL use near-black #0D0D0D with no visible drop shadow
3. WHEN primary text renders, it SHALL be pure white #FFFFFF
4. WHEN secondary or hint text renders, it SHALL be #999999
5. WHEN the crimson accent is used, it SHALL be #E8001D — never pink, never soft red
6. WHEN success states render (correct answer, grace window), they SHALL use #22C55E against black
7. WHEN the app runs on Android 12 and above, dynamic color SHALL be disabled so the VALOR palette is always preserved

## Requirement 2: Typography
**User Story:** As a user, I want headings to feel bold and commanding like the VALOR brand so the app has visual authority.

### Acceptance Criteria
1. WHEN the app name or a headline renders, it SHALL use Montserrat ExtraBold at the display scale
2. WHEN section labels render (e.g. BLOCKING MODE, TODAY), they SHALL use Montserrat SemiBold in all-caps with 2sp letter spacing
3. WHEN body text renders, it SHALL use Montserrat Medium weight
4. WHEN the total usage time renders in the donut centre, it SHALL use Montserrat ExtraBold at 36sp minimum

## Requirement 3: HomeScreen redesign
**User Story:** As a user on the home screen, I want the layout to feel clean, bold, and premium like the VALOR app screen so I immediately feel in control.

### Acceptance Criteria
1. WHEN the home screen renders, the donut ring SHALL have a thicker stroke width (22dp) for more visual impact
2. WHEN blocking mode cards render, the active card SHALL be fully crimson filled with white text and icon, inactive cards SHALL be #0D0D0D with #999999 text
3. WHEN the daily limit sub-label renders, it SHALL appear as a crimson pill tag below the mode cards
4. WHEN the Learning Gate card renders, it SHALL have no visible border — just the #0D0D0D surface flush against the black background
5. WHEN the top bar renders, the app title SHALL be Montserrat ExtraBold white, left-aligned
6. WHEN the holographic background renders, it SHALL be removed — replaced by a very subtle crimson radial bloom at the top-centre at 6 percent alpha maximum

## Requirement 4: Quiz overlay redesign
**User Story:** As a user seeing the quiz overlay, I want it to feel intense and high-stakes so I understand this is a serious toll to pay.

### Acceptance Criteria
1. WHEN the quiz overlay renders, the background SHALL be pure black #000000
2. WHEN the topic pill renders, it SHALL be a crimson filled pill with white text
3. WHEN the timer bar depletes, it SHALL transition from white to crimson as time runs low (below 8 seconds)
4. WHEN answer options render, they SHALL be #0D0D0D pill-shaped buttons with white text
5. WHEN a correct answer is selected, the button SHALL fill solid #22C55E
6. WHEN a wrong answer is selected, the button SHALL fill solid crimson, correct answer fills #22C55E
7. WHEN the question prompt renders, it SHALL use Montserrat SemiBold white at 18sp

## Requirement 5: Haunting screen redesign
**User Story:** As a user who answered wrong, I want the haunting screen to feel genuinely scary and visually oppressive so the consequence feels real.

### Acceptance Criteria
1. WHEN the haunting screen renders, the background SHALL be pure black #000000
2. WHEN the haunting screen renders, a crimson radial glow SHALL pulse behind the image — Brush.radialGradient from #E8001D at 35 percent alpha at centre to transparent at edges, animated with an infinite pulse between 30 and 50 percent alpha
3. WHEN the headline text renders, it SHALL be Montserrat ExtraBold white in all-caps at 32sp — no glitch offset, no colour split
4. WHEN the haunt image renders, it SHALL be shown at full width with no background colour behind it so the crimson glow shows through the transparent areas of the image
5. WHEN the CRT scanlines render, they SHALL be removed — replaced by the crimson pulse glow only
6. WHEN the ScreenFlickerBox renders, it SHALL be replaced by an AnimatedVisibility fade-in of the crimson glow on entry
7. WHEN the countdown text renders, it SHALL be pure white Montserrat Medium
8. WHEN the correct answer explanation renders, it SHALL be white text with a crimson left border accent line

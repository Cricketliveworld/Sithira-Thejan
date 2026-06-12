package com.example.ui.theme

import androidx.compose.ui.graphics.Color

// High Density Theme Palette (Standard M3 Light-centered colorways)
val HighDensityBg = Color(0xFFFEF7FF)              // Main screen soft background container
val HighDensityHeaderBg = Color(0xFFF3EDF7)        // Header & footer area
val HighDensityCardBg = Color(0xFFFFFFFF)          // Crisp white cards
val HighDensityBorder = Color(0xFFCAC4D0)          // Thin, defined M3 border lines
val HighDensityOutline = Color(0xFF79747E)         // Secondary outlines

// Accents based on the spec
val HighDensityPrimary = Color(0xFF6750A4)         // Royal M3 Purple
val HighDensityPrimaryContainer = Color(0xFFEADDFF) // Standard M3 light purple container
val HighDensityOnPrimaryContainer = Color(0xFF21005D)

val HighDensityTeal = Color(0xFF006A6A)            // M3 Deep Teal for Govisetha
val HighDensityTealContainer = Color(0xFFCCE8E8)   // Govisetha bubble highlights

val HighDensityCoral = Color(0xFF9A2526)           // M3 Deep Coral/Red for other categories
val HighDensityCoralContainer = Color(0xFFFFDAD9)  // Coral bubble highlights

val TextPrimary = Color(0xFF1D1B20)                // Deep charcoal body text
val TextSecondary = Color(0xFF49454F)              // Medium charcoal body text
val AlertGold = Color(0xFFE6BF00)                  // Rich gold draw bonus
val AlertBlue = Color(0xFF005FAF)                  // Rich blue draw bonus

// Compat mappings to retain compilation consistency if referenced
val LiquidDarkBg = HighDensityBg
val LiquidSurface = HighDensityCardBg
val LiquidSurfaceVariant = HighDensityHeaderBg
val LiquidPrimary = HighDensityPrimary
val LiquidPrimarySoft = HighDensityPrimaryContainer
val LiquidSecondary = HighDensityTeal
val LiquidTertiary = HighDensityCoral
val AmbientGlow = HighDensityBg

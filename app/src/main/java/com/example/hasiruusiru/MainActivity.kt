package com.example.hasiruusiru

import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.hasiruusiru.ui.MapActivity
import com.example.hasiruusiru.ui.OxygenScoreActivity
import com.example.hasiruusiru.ui.SpeciesGuideActivity
import com.example.hasiruusiru.ui.common.UiKit
import com.example.hasiruusiru.ui.common.dp

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Layered dark-forest background with tree.jpg watermark
        val root = UiKit.buildDarkBackground(this)

        val scrollView = ScrollView(this).apply {
            isScrollbarFadingEnabled = true
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
        }

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dp(22), dp(72), dp(22), dp(48))
        }

        // ── Hero branding ──────────────────────────────────
        val heroSection = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { setMargins(0, 0, 0, dp(40)) }
        }

        val leafEmoji = TextView(this).apply {
            text = "🌿"
            textSize = 56f
            gravity = Gravity.CENTER
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { setMargins(0, 0, 0, dp(12)) }
        }

        val appTitle = TextView(this).apply {
            text = "Hasiru-Usiru"
            textSize = 44f
            setTextColor(UiKit.TEXT_ON_DARK)
            gravity = Gravity.CENTER
            typeface = Typeface.DEFAULT_BOLD
            setShadowLayer(16f, 0f, 6f, 0x99000000.toInt())
            letterSpacing = 0.04f
        }

        val tagline = TextView(this).apply {
            text = "Grow green · Track impact"
            textSize = 16f
            setTextColor(UiKit.TEXT_MUTED)
            gravity = Gravity.CENTER
            letterSpacing = 0.05f
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { setMargins(0, dp(10), 0, dp(24)) }
        }

        val divider = android.view.View(this).apply {
            background = android.graphics.drawable.GradientDrawable().apply {
                shape = android.graphics.drawable.GradientDrawable.RECTANGLE
                cornerRadius = dp(2).toFloat()
                setColor(UiKit.LEAF)
            }
            layoutParams = LinearLayout.LayoutParams(dp(56), dp(3)).apply {
                gravity = Gravity.CENTER_HORIZONTAL
            }
        }

        heroSection.addView(leafEmoji)
        heroSection.addView(appTitle)
        heroSection.addView(tagline)
        heroSection.addView(divider)

        // ── Section label ──────────────────────────────────
        val sectionLabel = TextView(this).apply {
            text = "FEATURES"
            textSize = 11f
            setTextColor(UiKit.TEXT_MUTED)
            letterSpacing = 0.18f
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { setMargins(dp(4), dp(32), 0, dp(14)) }
        }

        // ── Navigation cards ───────────────────────────────
        val card1 = featureCard(
            icon = "🗺️",
            title = "Green Map",
            description = "Tag trees and empty pits on the city map"
        ) { startActivity(Intent(this, MapActivity::class.java)) }

        val card2 = featureCard(
            icon = "💨",
            title = "Oxygen Score",
            description = "Measure your street's total oxygen output"
        ) { startActivity(Intent(this, OxygenScoreActivity::class.java)) }

        val card3 = featureCard(
            icon = "🌳",
            title = "Species Guide",
            description = "Discover native trees of Karnataka"
        ) { startActivity(Intent(this, SpeciesGuideActivity::class.java)) }

        // ── Footer ─────────────────────────────────────────
        val footer = TextView(this).apply {
            text = "Bengaluru Urban Forest Initiative"
            textSize = 12f
            setTextColor(0x66FFFFFF.toInt())
            gravity = Gravity.CENTER
            letterSpacing = 0.04f
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { setMargins(0, dp(32), 0, 0) }
        }

        content.addView(heroSection)
        content.addView(sectionLabel)
        content.addView(card1)
        content.addView(card2)
        content.addView(card3)
        content.addView(footer)

        scrollView.addView(content)
        root.addView(scrollView)
        setContentView(root)
    }

    private fun featureCard(
        icon: String,
        title: String,
        description: String,
        onClick: () -> Unit
    ): android.view.View {
        val card = UiKit.glassCard(this)
        card.layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply { setMargins(0, 0, 0, dp(14)) }

        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(18), dp(20), dp(18), dp(20))
        }

        // Icon circle
        val iconContainer = FrameLayout(this).apply {
            background = UiKit.accentBadge().also { it.cornerRadius = dp(16).toFloat() }
            layoutParams = LinearLayout.LayoutParams(dp(54), dp(54)).apply {
                setMargins(0, 0, dp(18), 0)
            }
        }
        val iconText = TextView(this).apply {
            text = icon
            textSize = 26f
            gravity = Gravity.CENTER
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
        }
        iconContainer.addView(iconText)

        // Text column
        val textCol = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
        }
        val titleText = TextView(this).apply {
            text = title
            textSize = 18f
            setTextColor(UiKit.TEXT_DARK)
            typeface = Typeface.DEFAULT_BOLD
        }
        val descText = TextView(this).apply {
            text = description
            textSize = 13f
            setTextColor(UiKit.FOREST_MID)
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { setMargins(0, dp(4), 0, 0) }
        }
        textCol.addView(titleText)
        textCol.addView(descText)

        // Arrow
        val arrow = TextView(this).apply {
            text = "›"
            textSize = 30f
            setTextColor(UiKit.FOREST_LIGHT)
            gravity = Gravity.CENTER_VERTICAL
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.MATCH_PARENT
            ).apply { setMargins(dp(12), 0, 0, 0) }
        }

        row.addView(iconContainer)
        row.addView(textCol)
        row.addView(arrow)
        card.addView(row)
        card.setOnClickListener { onClick() }
        return card
    }
}

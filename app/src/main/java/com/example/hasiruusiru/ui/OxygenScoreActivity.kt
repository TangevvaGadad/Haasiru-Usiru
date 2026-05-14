package com.example.hasiruusiru.ui

import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.hasiruusiru.HasiruUsiruApp
import com.example.hasiruusiru.ui.common.UiKit
import com.example.hasiruusiru.ui.common.dp
import kotlinx.coroutines.launch

class OxygenScoreActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = UiKit.buildDarkBackground(this)

        val scrollView = ScrollView(this).apply {
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
        }

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dp(22), dp(64), dp(22), dp(40))
        }

        // Screen header
        val header = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { setMargins(0, 0, 0, dp(36)) }
        }

        val headerIcon = TextView(this).apply {
            text = "💨"
            textSize = 48f
            gravity = Gravity.CENTER
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { setMargins(0, 0, 0, dp(10)) }
        }

        val screenTitle = TextView(this).apply {
            text = "Street Oxygen Score"
            textSize = 30f
            setTextColor(UiKit.TEXT_ON_DARK)
            gravity = Gravity.CENTER
            typeface = Typeface.DEFAULT_BOLD
            setShadowLayer(12f, 0f, 4f, 0x88000000.toInt())
        }

        val screenSubtitle = TextView(this).apply {
            text = "Combined output from all tagged trees"
            textSize = 14f
            setTextColor(UiKit.TEXT_MUTED)
            gravity = Gravity.CENTER
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { setMargins(0, dp(8), 0, 0) }
        }

        header.addView(headerIcon)
        header.addView(screenTitle)
        header.addView(screenSubtitle)

        // Score card — frosted glass circle-style card
        val scoreCard = UiKit.glassCard(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        }

        val scoreInner = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(24), dp(40), dp(24), dp(40))
        }

        val scoreLabel = TextView(this).apply {
            text = "TOTAL SCORE"
            textSize = 11f
            setTextColor(UiKit.FOREST_MID)
            gravity = Gravity.CENTER
            letterSpacing = 0.16f
            typeface = Typeface.DEFAULT_BOLD
        }

        // Large score circle background
        val scoreCircle = FrameLayout(this).apply {
            background = android.graphics.drawable.GradientDrawable().apply {
                shape = android.graphics.drawable.GradientDrawable.OVAL
                setColor(UiKit.FOREST_DARK)
                setStroke(dp(3), UiKit.LEAF)
            }
            layoutParams = LinearLayout.LayoutParams(dp(200), dp(200)).apply {
                gravity = Gravity.CENTER_HORIZONTAL
                setMargins(0, dp(20), 0, dp(20))
            }
        }

        val scoreValue = TextView(this).apply {
            text = "0.0"
            textSize = 58f
            setTextColor(UiKit.TEXT_ON_DARK)
            gravity = Gravity.CENTER
            typeface = Typeface.DEFAULT_BOLD
            setShadowLayer(10f, 0f, 3f, 0x66000000.toInt())
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
        }
        scoreCircle.addView(scoreValue)

        val formulaLabel = TextView(this).apply {
            text = "Formula: Tree girth × species factor"
            textSize = 14f
            setTextColor(UiKit.TEXT_DARK)
            gravity = Gravity.CENTER
        }

        scoreInner.addView(scoreLabel)
        scoreInner.addView(scoreCircle)
        scoreInner.addView(formulaLabel)
        scoreCard.addView(scoreInner)

        // Info strip below
        val infoCard = UiKit.glassCard(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { setMargins(0, dp(16), 0, 0) }
        }

        val infoRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(dp(20), dp(20), dp(20), dp(20))
        }

        listOf(
            "🌳" to "Tag trees\non the map",
            "📏" to "Measure girth\nin centimeters",
            "🧮" to "Score updates\nautomatically"
        ).forEachIndexed { idx, (icon, text) ->
            if (idx > 0) {
                val sep = android.view.View(this).apply {
                    setBackgroundColor(0x22000000)
                    layoutParams = LinearLayout.LayoutParams(dp(1), dp(40)).apply {
                        setMargins(0, 0, 0, 0)
                    }
                }
                infoRow.addView(sep)
            }
            val col = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
            }
            val ic = TextView(this).apply {
                this.text = icon
                textSize = 26f
                gravity = Gravity.CENTER
            }
            val lbl = TextView(this).apply {
                this.text = text
                textSize = 11f
                setTextColor(UiKit.FOREST_MID)
                gravity = Gravity.CENTER
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply { setMargins(0, dp(6), 0, 0) }
            }
            col.addView(ic)
            col.addView(lbl)
            infoRow.addView(col)
        }
        infoCard.addView(infoRow)

        content.addView(header)
        content.addView(scoreCard)
        content.addView(infoCard)

        scrollView.addView(content)
        root.addView(scrollView)
        setContentView(root)

        lifecycleScope.launch {
            (application as HasiruUsiruApp).repository.totalOxygenScore.collect { score ->
                scoreValue.text = "%.1f".format(score)
            }
        }
    }
}

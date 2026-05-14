package com.example.hasiruusiru.ui

import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.hasiruusiru.R
import com.example.hasiruusiru.ui.common.UiKit
import com.example.hasiruusiru.ui.common.dp

class SpeciesGuideActivity : AppCompatActivity() {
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
            setPadding(dp(20), dp(64), dp(20), dp(40))
        }

        // Header
        val header = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { setMargins(0, 0, 0, dp(28)) }
        }

        val headerIcon = TextView(this).apply {
            text = "🌿"
            textSize = 44f
            gravity = Gravity.CENTER
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { setMargins(0, 0, 0, dp(10)) }
        }

        val screenTitle = TextView(this).apply {
            text = "Native Species Guide"
            textSize = 30f
            setTextColor(UiKit.TEXT_ON_DARK)
            gravity = Gravity.CENTER
            typeface = Typeface.DEFAULT_BOLD
            setShadowLayer(12f, 0f, 4f, 0x88000000.toInt())
        }

        val screenSub = TextView(this).apply {
            text = "Trees native to Karnataka's urban landscape"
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
        header.addView(screenSub)
        content.addView(header)

        species.forEach { item ->
            content.addView(speciesCard(item))
        }

        scrollView.addView(content)
        root.addView(scrollView)
        setContentView(root)
    }

    private fun speciesCard(item: SpeciesInfo): View {
        val card = UiKit.glassCard(this)
        card.layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply { setMargins(0, 0, 0, dp(18)) }

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        // Image with gradient overlay frame
        val imageFrame = FrameLayout(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(200)
            )
        }

        val image = ImageView(this).apply {
            setImageResource(item.imageRes)
            scaleType = ImageView.ScaleType.CENTER_CROP
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
        }

        // Gradient overlay on image for text readability
        val imageOverlay = View(this).apply {
            background = android.graphics.drawable.GradientDrawable(
                android.graphics.drawable.GradientDrawable.Orientation.BOTTOM_TOP,
                intArrayOf(0xCC0D2B1A.toInt(), 0x330D2B1A.toInt(), 0x000D2B1A.toInt())
            )
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
        }

        // Species name overlaid on image bottom
        val imageTitle = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.BOTTOM or Gravity.START
            setPadding(dp(16), dp(12), dp(16), dp(14))
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
        }

        val nameText = TextView(this).apply {
            text = item.englishName
            textSize = 22f
            setTextColor(0xFFFFFFFF.toInt())
            typeface = Typeface.DEFAULT_BOLD
            setShadowLayer(8f, 0f, 2f, 0x88000000.toInt())
        }

        val kannadaName = TextView(this).apply {
            text = "  ${item.kannadaName}"
            textSize = 18f
            setTextColor(0xCCFFFFFF.toInt())
            setShadowLayer(6f, 0f, 2f, 0x88000000.toInt())
        }

        imageTitle.addView(nameText)
        imageTitle.addView(kannadaName)
        imageFrame.addView(image)
        imageFrame.addView(imageOverlay)
        imageFrame.addView(imageTitle)

        // Card body
        val body = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(16), dp(18), dp(18))
        }

        // Factor badge row
        val badgeRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { setMargins(0, 0, 0, dp(12)) }
        }

        val factorBadge = TextView(this).apply {
            text = "  O₂ Factor: ${item.factor}  "
            textSize = 12f
            setTextColor(0xFFFFFFFF.toInt())
            typeface = Typeface.DEFAULT_BOLD
            background = android.graphics.drawable.GradientDrawable().apply {
                shape = android.graphics.drawable.GradientDrawable.RECTANGLE
                cornerRadius = dp(20).toFloat()
                setColor(UiKit.FOREST_MID)
            }
            setPadding(dp(2), dp(6), dp(2), dp(6))
        }

        val spacer = View(this).apply {
            layoutParams = LinearLayout.LayoutParams(0, 0, 1f)
        }

        badgeRow.addView(factorBadge)
        badgeRow.addView(spacer)

        val descText = TextView(this).apply {
            text = item.kannadaDescription
            textSize = 15f
            setTextColor(UiKit.TEXT_DARK)
            lineHeight = (textSize * 1.6f).toInt()
        }

        body.addView(badgeRow)
        body.addView(descText)

        content.addView(imageFrame)
        content.addView(body)
        card.addView(content)
        return card
    }

    private val species = listOf(
        SpeciesInfo(
            "Neem", "ಬೆವು",
            "ಬೆವು ಒಂದು ಔಷಧೀಯ ಮರ. ಇದು ನೆರಳು ನೀಡುತ್ತದೆ, ಗಾಳಿಯ ಗುಣಮಟ್ಟ ಸುಧಾರಿಸುತ್ತದೆ ಮತ್ತು ನಗರ ಬಿಸಿಯನ್ನು ಕಡಿಮೆ ಮಾಡಲು ಸಹಾಯ ಮಾಡುತ್ತದೆ.",
            1.5, R.drawable.species_neem
        ),
        SpeciesInfo(
            "Honge", "ಹೊಂಗೆ",
            "ಹೊಂಗೆ ಕರ್ನಾಟಕದಲ್ಲಿ ಸಾಮಾನ್ಯವಾಗಿ ಕಂಡುಬರುವ ಸ್ಥಳೀಯ ಮರ. ಇದು ರಸ್ತೆ ಬದಿಯ ನೆಡುವಿಕೆಗೆ ಸೂಕ್ತವಾಗಿದ್ದು ಪಕ್ಷಿಗಳು ಮತ್ತು ಕೀಟಗಳಿಗೆ ಆಶ್ರಯ ನೀಡುತ್ತದೆ.",
            1.7, R.drawable.species_honge
        ),
        SpeciesInfo(
            "Peepal", "ಅರಳಿ",
            "ಅರಳಿ ದೊಡ್ಡ ನೆರಳು ನೀಡುವ ಮರ. ಇದು ಜೈವವೈವಿಧ್ಯ ಹೆಚ್ಚಿಸಲು ಸಹಾಯ ಮಾಡುತ್ತದೆ ಮತ್ತು ಸಮುದಾಯ ಸ್ಥಳಗಳಿಗೆ ಉತ್ತಮ ಆಯ್ಕೆ.",
            2.0, R.drawable.species_peepal
        )
    )
}

data class SpeciesInfo(
    val englishName: String,
    val kannadaName: String,
    val kannadaDescription: String,
    val factor: Double,
    val imageRes: Int
)

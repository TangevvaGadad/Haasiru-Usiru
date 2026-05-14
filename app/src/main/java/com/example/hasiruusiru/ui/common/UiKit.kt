package com.example.hasiruusiru.ui.common

import android.content.Context
import android.graphics.drawable.GradientDrawable
import android.util.TypedValue
import android.view.Gravity
import android.widget.FrameLayout
import android.widget.ImageView
import androidx.cardview.widget.CardView
import com.example.hasiruusiru.R

object UiKit {
    // Forest nature palette
    const val FOREST_DEEP   = 0xFF071A0E.toInt()
    const val FOREST_DARK   = 0xFF0D2B1A.toInt()
    const val FOREST        = 0xFF1A4731.toInt()
    const val FOREST_MID    = 0xFF2E7D52.toInt()
    const val FOREST_LIGHT  = 0xFF4CAF7D.toInt()
    const val LEAF          = 0xFF81C784.toInt()
    const val GOLD          = 0xFFF9A825.toInt()
    const val CREAM         = 0xFFF1EAD8.toInt()
    const val TEXT_ON_DARK  = 0xFFFFFFFF.toInt()
    const val TEXT_MUTED    = 0xFFA5D6A7.toInt()
    const val TEXT_DARK     = 0xFF0D2B1A.toInt()
    const val SURFACE_SOFT  = 0xFFE8F5E9.toInt()

    fun screenGradient(): GradientDrawable = GradientDrawable(
        GradientDrawable.Orientation.TOP_BOTTOM,
        intArrayOf(FOREST_DEEP, FOREST_DARK, FOREST)
    )

    fun lightScreenGradient(): GradientDrawable = GradientDrawable(
        GradientDrawable.Orientation.TOP_BOTTOM,
        intArrayOf(0xFFE8F5E9.toInt(), 0xFFB2DFDB.toInt())
    )

    fun roundedField(): GradientDrawable = GradientDrawable().apply {
        shape = GradientDrawable.RECTANGLE
        cornerRadius = 16f
        setColor(0xFFF0FAF2.toInt())
        setStroke(2, 0xFF4CAF7D.toInt())
    }

    fun styledCard(context: Context): CardView = CardView(context).apply {
        radius = context.dp(20).toFloat()
        cardElevation = context.dp(8).toFloat()
        setCardBackgroundColor(0xF8FFFFFF.toInt())
        useCompatPadding = true
    }

    fun glassCard(context: Context): CardView = CardView(context).apply {
        radius = context.dp(18).toFloat()
        cardElevation = context.dp(5).toFloat()
        setCardBackgroundColor(0xEEFFFFFF.toInt())
        useCompatPadding = true
    }

    fun accentBadge(): GradientDrawable = GradientDrawable().apply {
        shape = GradientDrawable.OVAL
        setColor(FOREST_MID)
    }

    /** Builds a FrameLayout with the dark forest gradient + tree.jpg watermark layers. */
    fun buildDarkBackground(context: Context): FrameLayout {
        val frame = FrameLayout(context)

        val gradient = android.view.View(context).apply {
            background = screenGradient()
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
        }

        val treeWatermark = ImageView(context).apply {
            setImageResource(R.drawable.tree)
            alpha = 0.18f
            scaleType = ImageView.ScaleType.FIT_CENTER
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            ).apply { gravity = Gravity.CENTER }
        }

        frame.addView(gradient)
        frame.addView(treeWatermark)
        return frame
    }

    /** Builds a FrameLayout with the light green gradient + small tree watermark in bottom-right. */
    fun buildLightBackground(context: Context): FrameLayout {
        val frame = FrameLayout(context)

        val gradient = android.view.View(context).apply {
            background = lightScreenGradient()
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
        }

        val treeWatermark = ImageView(context).apply {
            setImageResource(R.drawable.tree)
            alpha = 0.12f
            scaleType = ImageView.ScaleType.FIT_END
            layoutParams = FrameLayout.LayoutParams(
                context.dp(220),
                context.dp(220)
            ).apply { gravity = Gravity.BOTTOM or Gravity.END }
        }

        frame.addView(gradient)
        frame.addView(treeWatermark)
        return frame
    }
}

fun Context.dp(value: Int): Int = TypedValue.applyDimension(
    TypedValue.COMPLEX_UNIT_DIP,
    value.toFloat(),
    resources.displayMetrics
).toInt()

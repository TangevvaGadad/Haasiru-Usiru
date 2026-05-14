package com.example.hasiruusiru.ui.common

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Color
import android.widget.LinearLayout
import com.google.android.material.button.MaterialButton

class PrimaryButton(
    context: Context,
    label: String,
    onClick: () -> Unit
) : MaterialButton(context) {
    init {
        text = label
        textSize = 16f
        letterSpacing = 0.04f
        setTextColor(Color.WHITE)
        cornerRadius = context.dp(14)
        backgroundTintList = ColorStateList.valueOf(UiKit.FOREST_MID)
        rippleColor = ColorStateList.valueOf(0x44FFFFFF)
        strokeWidth = 0
        elevation = context.dp(4).toFloat()
        minimumHeight = context.dp(56)
        insetTop = 0
        insetBottom = 0
        setPadding(context.dp(20), context.dp(14), context.dp(20), context.dp(14))
        setOnClickListener { onClick() }
        layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply {
            setMargins(0, context.dp(8), 0, context.dp(8))
        }
    }
}

class SecondaryButton(
    context: Context,
    label: String,
    onClick: () -> Unit
) : MaterialButton(context) {
    init {
        text = label
        textSize = 15f
        letterSpacing = 0.03f
        setTextColor(UiKit.FOREST_MID)
        cornerRadius = context.dp(14)
        backgroundTintList = ColorStateList.valueOf(0xFFE8F5E9.toInt())
        rippleColor = ColorStateList.valueOf(0x224CAF7D)
        strokeWidth = context.dp(2)
        strokeColor = ColorStateList.valueOf(UiKit.FOREST_LIGHT)
        elevation = 0f
        minimumHeight = context.dp(52)
        insetTop = 0
        insetBottom = 0
        setPadding(context.dp(20), context.dp(12), context.dp(20), context.dp(12))
        setOnClickListener { onClick() }
        layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply {
            setMargins(0, context.dp(6), 0, context.dp(6))
        }
    }
}

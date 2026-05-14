package com.example.hasiruusiru.ui

import android.graphics.Typeface
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.hasiruusiru.HasiruUsiruApp
import com.example.hasiruusiru.data.TagType
import com.example.hasiruusiru.data.TreeHealth
import com.example.hasiruusiru.data.TreeTag
import com.example.hasiruusiru.ui.common.PrimaryButton
import com.example.hasiruusiru.ui.common.SecondaryButton
import com.example.hasiruusiru.ui.common.UiKit
import com.example.hasiruusiru.ui.common.dp
import com.example.hasiruusiru.utils.MockSpeciesIdentifier
import com.example.hasiruusiru.utils.OxygenCalculator
import kotlinx.coroutines.launch

class AddTreeActivity : AppCompatActivity() {
    private var photoUri: Uri? = null
    private lateinit var photoPreview: ImageView

    private val photoPicker = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        photoUri = uri
        photoPreview.setImageURI(uri)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val latitude = intent.getDoubleExtra(EXTRA_LATITUDE, 12.9716)
        val longitude = intent.getDoubleExtra(EXTRA_LONGITUDE, 77.5946)

        val root = UiKit.buildLightBackground(this)

        val scrollView = ScrollView(this).apply {
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
        }

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(24), dp(18), dp(32))
        }

        // ── Screen header ───────────────────────────────────
        val headerRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { setMargins(dp(4), dp(12), dp(4), dp(20)) }
        }

        val headerIcon = TextView(this).apply {
            text = "🌱"
            textSize = 36f
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { setMargins(0, 0, dp(12), 0) }
        }

        val headerTexts = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }
        val screenTitle = TextView(this).apply {
            text = "Add Green Tag"
            textSize = 28f
            setTextColor(UiKit.FOREST_DARK)
            typeface = Typeface.DEFAULT_BOLD
        }
        val locationLine = TextView(this).apply {
            text = "📍 %.5f, %.5f".format(latitude, longitude)
            textSize = 13f
            setTextColor(UiKit.FOREST_MID)
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { setMargins(0, dp(4), 0, 0) }
        }
        headerTexts.addView(screenTitle)
        headerTexts.addView(locationLine)
        headerRow.addView(headerIcon)
        headerRow.addView(headerTexts)

        // ── Form card ───────────────────────────────────────
        val formCard = UiKit.styledCard(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        }

        val form = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(20), dp(20), dp(20))
        }

        val typeSpinner = spinner(listOf("TREE", "EMPTY_PIT"))
        val speciesSpinner = spinner(listOf("Neem", "Honge", "Peepal"))
        val healthSpinner = spinner(listOf("HEALTHY", "WEAK", "DEAD"))

        val girthInput = EditText(this).apply {
            hint = "Enter girth in cm (e.g. 40)"
            setText("40")
            textSize = 17f
            setTextColor(UiKit.TEXT_DARK)
            setHintTextColor(0xFF90A4AE.toInt())
            setSingleLine(true)
            setPadding(dp(18), dp(16), dp(18), dp(16))
            background = UiKit.roundedField()
            inputType = android.text.InputType.TYPE_CLASS_NUMBER or
                android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL
        }

        photoPreview = ImageView(this).apply {
            background = android.graphics.drawable.GradientDrawable().apply {
                shape = android.graphics.drawable.GradientDrawable.RECTANGLE
                cornerRadius = dp(16).toFloat()
                setColor(UiKit.SURFACE_SOFT)
                setStroke(dp(2), 0xFF81C784.toInt())
            }
            scaleType = ImageView.ScaleType.CENTER_CROP
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(200)
            ).apply { setMargins(0, dp(6), 0, dp(6)) }
        }

        // Section divider helper
        fun sectionDivider(): android.view.View = android.view.View(this).apply {
            setBackgroundColor(0x1A2E7D52)
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(1)
            ).apply { setMargins(0, dp(16), 0, dp(16)) }
        }

        form.addView(fieldLabel("Tag Type"))
        form.addView(typeSpinner)
        form.addView(sectionDivider())
        form.addView(fieldLabel("Species"))
        form.addView(speciesSpinner)
        form.addView(SecondaryButton(this, "🔍  Mock Identify Species") {
            val species = MockSpeciesIdentifier.identify()
            speciesSpinner.setSelection(listOf("Neem", "Honge", "Peepal").indexOf(species))
            Toast.makeText(this, "Identified: $species", Toast.LENGTH_SHORT).show()
        })
        form.addView(sectionDivider())
        form.addView(fieldLabel("Health Status"))
        form.addView(healthSpinner)
        form.addView(sectionDivider())
        form.addView(fieldLabel("Tree Girth (cm)"))
        form.addView(girthInput)
        form.addView(sectionDivider())
        form.addView(fieldLabel("Tree Photo"))
        form.addView(photoPreview)
        form.addView(SecondaryButton(this, "📷  Choose Photo") {
            photoPicker.launch("image/*")
        })

        formCard.addView(form)

        // ── Save button (outside card) ──────────────────────
        val saveBtn = PrimaryButton(this, "💾  Save Tag") {
            saveTag(latitude, longitude, typeSpinner, speciesSpinner, healthSpinner, girthInput)
        }.also {
            it.layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { setMargins(0, dp(20), 0, 0) }
        }

        content.addView(headerRow)
        content.addView(formCard)
        content.addView(saveBtn)

        scrollView.addView(content)
        root.addView(scrollView)
        setContentView(root)
    }

    private fun saveTag(
        latitude: Double,
        longitude: Double,
        typeSpinner: Spinner,
        speciesSpinner: Spinner,
        healthSpinner: Spinner,
        girthInput: EditText
    ) {
        val tagType = TagType.valueOf(typeSpinner.selectedItem.toString())
        val species = if (tagType == TagType.TREE) speciesSpinner.selectedItem.toString() else null
        val girth = girthInput.text.toString().toDoubleOrNull() ?: 0.0
        if (tagType == TagType.TREE && girth <= 0.0) {
            Toast.makeText(this, "Enter tree girth greater than 0", Toast.LENGTH_SHORT).show()
            return
        }
        val health = if (tagType == TagType.TREE) {
            TreeHealth.valueOf(healthSpinner.selectedItem.toString())
        } else {
            TreeHealth.MISSING
        }
        val score = if (tagType == TagType.TREE) OxygenCalculator.calculate(girth, species) else 0.0

        val treeTag = TreeTag(
            latitude = latitude,
            longitude = longitude,
            type = tagType,
            species = species,
            girth = girth,
            health = health,
            oxygenScore = score,
            photoUri = photoUri?.toString()
        )

        lifecycleScope.launch {
            (application as HasiruUsiruApp).repository.save(treeTag)
            Toast.makeText(this@AddTreeActivity, "Saved! Oxygen score: %.1f".format(score), Toast.LENGTH_LONG).show()
            finish()
        }
    }

    private fun spinner(items: List<String>): Spinner = Spinner(this).apply {
        adapter = ArrayAdapter(
            this@AddTreeActivity,
            android.R.layout.simple_spinner_item,
            items
        ).also { it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }
        background = UiKit.roundedField()
        setPadding(dp(14), dp(10), dp(14), dp(10))
        minimumHeight = dp(56)
    }

    private fun fieldLabel(text: String): TextView = TextView(this).apply {
        this.text = text
        textSize = 13f
        setTextColor(UiKit.FOREST_MID)
        typeface = Typeface.DEFAULT_BOLD
        letterSpacing = 0.06f
        gravity = Gravity.START
        layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply { setMargins(dp(2), 0, 0, dp(6)) }
    }

    companion object {
        const val EXTRA_LATITUDE = "extra_latitude"
        const val EXTRA_LONGITUDE = "extra_longitude"
    }
}

package com.yusril.loginclone.ui.component

import android.content.Context
import android.text.InputType
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.AttributeSet
import android.util.TypedValue
import android.view.LayoutInflater
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import com.yusril.loginclone.R

class ComponentInput @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : LinearLayout(context, attrs, defStyleAttr) {

    private lateinit var tvLabel: TextView
    private lateinit var etInput: EditText
    private lateinit var imgIcon: ImageView
    private lateinit var imgSuffix: ImageView

    private var isPasswordVisible = false

    init {
        setupView(context)
        setupAttributes(context, attrs)
    }

    private fun setupView(context: Context) {
        orientation = VERTICAL

        LayoutInflater.from(context)
            .inflate(R.layout.view_component_input, this, true)

        tvLabel = findViewById(R.id.tvLabel)
        etInput = findViewById(R.id.etInput)
        imgIcon = findViewById(R.id.imgIcon)
        imgSuffix = findViewById(R.id.imgSuffix)
    }

    private fun setupAttributes(context: Context, attrs: AttributeSet?) {
        if (attrs == null) return

        val ta = context.obtainStyledAttributes(attrs, R.styleable.ComponentInput)

        // Label
        val label = ta.getString(R.styleable.ComponentInput_labelText)
        tvLabel.text = label

        // Hint
        val hint = ta.getString(R.styleable.ComponentInput_hintText)
        etInput.hint = hint

        // Icon
        val iconRes = ta.getResourceId(R.styleable.ComponentInput_iconSrc, 0)
        if (iconRes != 0) {
            imgIcon.setImageResource(iconRes)
        }

        // Password Mode
        val isPassword = ta.getBoolean(R.styleable.ComponentInput_isPassword, false)
        if (isPassword) {
            etInput.inputType =
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            
            // Default suffix icon for password
            imgSuffix.visibility = View.VISIBLE
            imgSuffix.setImageResource(R.drawable.icon_invisible)
            
            imgSuffix.setOnClickListener {
                togglePasswordVisibility()
            }
        } else {
            // Check for custom suffix icon
            val suffixRes = ta.getResourceId(R.styleable.ComponentInput_suffixIcon, 0)
            if (suffixRes != 0) {
                imgSuffix.visibility = View.VISIBLE
                imgSuffix.setImageResource(suffixRes)
            } else {
                imgSuffix.visibility = View.GONE
            }
        }

        // Font Size
        val fontSize = ta.getDimensionPixelSize(R.styleable.ComponentInput_fontSize, 0)
        if (fontSize > 0) {
            etInput.setTextSize(TypedValue.COMPLEX_UNIT_PX, fontSize.toFloat())
        }

        ta.recycle()
    }

    private fun togglePasswordVisibility() {
        if (isPasswordVisible) {
            etInput.transformationMethod = PasswordTransformationMethod.getInstance()
            imgSuffix.setImageResource(R.drawable.icon_visible)
        } else {
            etInput.transformationMethod = HideReturnsTransformationMethod.getInstance()
            imgSuffix.setImageResource(R.drawable.icon_invisible) // Or any "hide" icon
        }
        isPasswordVisible = !isPasswordVisible
        etInput.setSelection(etInput.text.length)
    }

    // Public function (biar bisa dipakai di Activity)
    fun getText(): String = etInput.text.toString()

    fun setText(value: String) {
        etInput.setText(value)
    }
}
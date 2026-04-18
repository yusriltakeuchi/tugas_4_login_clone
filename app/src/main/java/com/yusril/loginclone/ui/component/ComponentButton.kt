package com.yusril.loginclone.ui.component

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.Button
import android.widget.LinearLayout
import com.yusril.loginclone.R

class ComponentButton @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : LinearLayout(context, attrs, defStyleAttr) {

    private lateinit var button: Button

    init {
        setupView(context)
        setupAttributes(context, attrs)
    }

    private fun setupView(context: Context) {
        LayoutInflater.from(context)
            .inflate(R.layout.view_component_button, this, true)

        button = findViewById(R.id.btn)
    }

    private fun setupAttributes(context: Context, attrs: AttributeSet?) {
        val ta = context.obtainStyledAttributes(attrs, R.styleable.ComponentButton)

        // Text
        val text = ta.getString(R.styleable.ComponentButton_text)
        if (text != null) {
            button.text = text
        }

        // Background color
        if (ta.hasValue(R.styleable.ComponentButton_bgColor)) {
            val bgColor = ta.getColor(R.styleable.ComponentButton_bgColor, 0)
            button.background.setTint(bgColor)
        }

        ta.recycle()
    }

    // Expose click listener
    fun setOnClickListener(action: () -> Unit) {
        button.setOnClickListener { action() }
    }

    fun setLoading(isLoading: Boolean) {
        button.isEnabled = !isLoading
        button.text = if (isLoading) "Loading..." else button.text
    }
}
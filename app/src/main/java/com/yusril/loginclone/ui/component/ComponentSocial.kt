package com.yusril.loginclone.ui.component

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import com.yusril.loginclone.R


class ComponentSocial @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : LinearLayout(context, attrs, defStyleAttr) {

    private lateinit var textView: TextView
    private lateinit var iconView: ImageView
    private lateinit var root: LinearLayout

    init {
        setupView(context)
        setupAttributes(context, attrs)
    }

    private fun setupView(context: Context) {
        LayoutInflater.from(context)
            .inflate(R.layout.view_component_social, this, true)

        textView = findViewById(R.id.text)
        iconView = findViewById(R.id.icon)
        root = findViewById(R.id.root)
    }

    private fun setupAttributes(context: Context, attrs: AttributeSet?) {
        val ta = context.obtainStyledAttributes(attrs, R.styleable.ComponentSocial)

        // Text
        textView.text = ta.getString(R.styleable.ComponentSocial_text)

        // Icon
        val icon = ta.getResourceId(R.styleable.ComponentSocial_icon, 0)
        if (icon != 0) {
            iconView.setImageResource(icon)
        }

        // Background
        if (ta.hasValue(R.styleable.ComponentSocial_bgColor)) {
            val bgColor = ta.getColor(R.styleable.ComponentSocial_bgColor, 0)
            root.background.setTint(bgColor)
        }

        ta.recycle()
    }
}
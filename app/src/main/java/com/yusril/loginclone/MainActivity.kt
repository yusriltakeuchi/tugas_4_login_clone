package com.yusril.loginclone

import android.os.Bundle
import android.util.Log
import android.view.Gravity
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.yusril.loginclone.ui.component.ComponentButton
import com.yusril.loginclone.ui.component.ComponentInput
import com.yusril.loginclone.ui.component.ComponentSocial

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val email = findViewById<ComponentInput>(R.id.emailInput)
        val password = findViewById<ComponentInput>(R.id.passwordInput)
        val btnLogin = findViewById<ComponentButton>(R.id.btnLogin)
        val btnGoogle = findViewById<ComponentSocial>(R.id.btnGoogle)
        val btnApple = findViewById<ComponentSocial>(R.id.btnApple)

        btnLogin.setOnClickListener {
            val emailText = email.getText()
            val passwordText = password.getText()
            onLogin(emailText, passwordText)
        }
    }

    private fun showCustomToast(message: String, type: String) {
        val inflater = LayoutInflater.from(this)
        val layout = inflater.inflate(R.layout.custom_toast, null)

        val text = layout.findViewById<TextView>(R.id.toast_text)
        val icon = layout.findViewById<ImageView>(R.id.toast_icon)
        val root = layout.findViewById<android.view.View>(R.id.toast_layout_root)

        text.text = message

        if (type == "success") {
            root.background.setTint(ContextCompat.getColor(this, R.color.success))
            icon.setImageResource(android.R.drawable.ic_dialog_info)
        } else {
            root.background.setTint(ContextCompat.getColor(this, R.color.danger))
            icon.setImageResource(android.R.drawable.ic_dialog_alert)
        }

        with(Toast(applicationContext)) {
            setGravity(Gravity.BOTTOM or Gravity.CENTER_HORIZONTAL, 0, 100)
            duration = Toast.LENGTH_SHORT
            view = layout
            show()
        }
    }

    fun onLogin(email: String, password: String) {
        Log.d("MainActivity", "Login with email: $email and password: $password")
        if (email.isEmpty() || password.isEmpty()) {
            showCustomToast("Email and password are required", "danger")
            return
        }

        if (email == "411231045@mahasiswa.undira.ac.id" && password == "password123") {
            showCustomToast("Login successful!", "success")
            Log.d("MainActivity", "Login successful")
        } else {
            showCustomToast("Invalid email or password", "danger")
            Log.d("MainActivity", "Invalid email or password")
        }
    }
}
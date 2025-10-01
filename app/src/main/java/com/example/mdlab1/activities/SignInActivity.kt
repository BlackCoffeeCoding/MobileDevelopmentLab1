package com.example.mdlab1.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.mdlab1.databinding.ActivitySignInBinding
import android.util.Patterns

class SignInActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySignInBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignInBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSignIn.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val pass = binding.etPassword.text.toString()

            var ok = true

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                binding.tilEmail.error = "Неправильный email"
                ok = false
            } else binding.tilEmail.error = null

            if (pass.length < 4) {
                binding.tilPassword.error = "Пароль должен быть не менее 4 символов"
                ok = false
            } else binding.tilPassword.error = null

            if (!ok) return@setOnClickListener

            // Простая фиктивная авторизация: любой валидный ввод → Home
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }

        binding.tvSignUp.setOnClickListener {
            startActivity(Intent(this, SignUpActivity::class.java))
        }
    }
}
package com.example.mdlab1.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.mdlab1.databinding.ActivitySignUpBinding
import android.util.Patterns
import android.widget.Toast

class SignUpActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySignUpBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignUpBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSignUp.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val pass = binding.etPassword.text.toString()

            var ok = true
            if (name.isEmpty()) {
                binding.tilName.error = "Введите имя"
                ok = false
            } else binding.tilName.error = null

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                binding.tilEmail.error = "Неверный email"
                ok = false
            } else binding.tilEmail.error = null

            if (pass.length < 4) {
                binding.tilPassword.error = "Пароль короче 4 символов"
                ok = false
            } else binding.tilPassword.error = null

            if (!ok) return@setOnClickListener

            // Фиктивная регистрация — показать тост и перейти на Home
            Toast.makeText(this, "Регистрация успешна", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }
    }
}
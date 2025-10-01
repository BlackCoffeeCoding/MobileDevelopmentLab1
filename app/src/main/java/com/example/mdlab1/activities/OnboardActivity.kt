package com.example.mdlab1.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.example.mdlab1.adapters.OnboardAdapter
import com.example.mdlab1.databinding.ActivityOnboardBinding
import com.example.mdlab1.models.OnboardPage
import com.example.mdlab1.R

class OnboardActivity : AppCompatActivity() {
    private lateinit var binding: ActivityOnboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOnboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val pages = listOf(
            OnboardPage(R.drawable.ic_coffee, "Добро пожаловать", "Лучший кофе — прямо к вам домой"),
            OnboardPage(R.drawable.ic_coffee, "Свежая обжарка", "Ежедневная поставка свежего кофе"),
            OnboardPage(R.drawable.ic_coffee, "Удобная доставка", "Выберите способ доставки и наслаждайтесь")
        )
        val adapter = OnboardAdapter(pages)
        binding.viewPager.adapter = adapter
        binding.viewPager.registerOnPageChangeCallback(object: ViewPager2.OnPageChangeCallback(){})
        binding.btnNext.setOnClickListener {
            val next = binding.viewPager.currentItem + 1
            if (next < adapter.itemCount) binding.viewPager.currentItem = next
            else goToSignIn()
        }
        binding.tvSkip.setOnClickListener { goToSignIn() }
    }

    private fun goToSignIn() {
        startActivity(Intent(this, SignInActivity::class.java))
        finish()
    }
}
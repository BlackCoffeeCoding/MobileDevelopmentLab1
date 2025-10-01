package com.example.mdlab1.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mdlab1.adapters.CoffeeAdapter
import com.example.mdlab1.databinding.ActivityHomeBinding
import com.example.mdlab1.models.CoffeeItem
import com.example.mdlab1.R
import android.widget.Toast

class HomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val list = listOf(
            CoffeeItem(1, "Эспрессо", "Крепкий и насыщенный", "2.50€", R.drawable.ic_coffee),
            CoffeeItem(2, "Капучино", "Пенка + сливочный вкус", "3.50€", R.drawable.ic_coffee),
            CoffeeItem(3, "Латте", "Мягкий латте с молоком", "3.80€", R.drawable.ic_coffee),
            CoffeeItem(4, "Американо", "Лёгкий и бодрящий", "2.80€", R.drawable.ic_coffee)
        )

        val adapter = CoffeeAdapter(list) { item ->
            Toast.makeText(this, "Добавлено в корзину: ${item.name}", Toast.LENGTH_SHORT).show()
        }

        binding.rvCoffees.layoutManager = LinearLayoutManager(this)
        binding.rvCoffees.adapter = adapter
    }
}
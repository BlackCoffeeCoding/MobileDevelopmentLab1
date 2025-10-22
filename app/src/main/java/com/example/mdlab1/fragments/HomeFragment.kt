package com.example.mdlab1.fragments

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mdlab1.adapters.CoffeeAdapter
import com.example.mdlab1.models.CoffeeItem
import com.example.mdlab1.R
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.mdlab1.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val TAG = "HomeFragment"
    private var mainActivity: Context? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        mainActivity = context
        Log.d(TAG, "onAttach called")
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        Log.d(TAG, "onCreateView called")

        val coffees = listOf(
            CoffeeItem(1, "Эспрессо", "Крепкий и насыщенный", "2.50€", R.drawable.ic_coffee),
            CoffeeItem(2, "Капучино", "Пенка + сливочный вкус", "3.50€", R.drawable.ic_coffee),
            CoffeeItem(3, "Латте", "Мягкий латте с молоком", "3.80€", R.drawable.ic_coffee),
            CoffeeItem(4, "Американо", "Лёгкий и бодрящий", "2.80€", R.drawable.ic_coffee)
        )

        val adapter = CoffeeAdapter(coffees) { item ->
            Toast.makeText(requireContext(), "Добавлено в корзину: ${item.name}", Toast.LENGTH_SHORT).show()
        }

        binding.rvCoffees.layoutManager = LinearLayoutManager(requireContext())
        binding.rvCoffees.adapter = adapter

        return binding.root
    }

    override fun onResume() { super.onResume(); Log.d(TAG, "onResume called") }
    override fun onPause() { super.onPause(); Log.d(TAG, "onPause called") }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
        Log.d(TAG, "onDestroyView called")
    }
}
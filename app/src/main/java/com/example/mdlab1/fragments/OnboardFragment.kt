package com.example.mdlab1.fragments

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.mdlab1.adapters.OnboardAdapter
import com.example.mdlab1.models.OnboardPage
import com.example.mdlab1.R
import com.example.mdlab1.activities.MainActivity
import com.example.mdlab1.databinding.FragmentOnboardBinding

class OnboardFragment : Fragment() {

    private var _binding: FragmentOnboardBinding? = null
    private val binding get() = _binding!!
    private val TAG = "OnboardFragment"
    private var mainActivity: MainActivity? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context is MainActivity) mainActivity = context
        Log.d(TAG, "onAttach called")
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOnboardBinding.inflate(inflater, container, false)
        Log.d(TAG, "onCreateView called")

        val pages = listOf(
            OnboardPage(R.drawable.ic_coffee, "Добро пожаловать", "Лучший кофе — прямо к вам домой"),
            OnboardPage(R.drawable.ic_coffee, "Свежая обжарка", "Каждый день — свежие зёрна"),
            OnboardPage(R.drawable.ic_coffee, "Удобная доставка", "Быстро и ароматно ☕")
        )

        val adapter = OnboardAdapter(pages)
        binding.viewPager.adapter = adapter

        binding.btnNext.setOnClickListener {
            val next = binding.viewPager.currentItem + 1
            if (next < adapter.itemCount) binding.viewPager.currentItem = next
            else mainActivity?.navigateToSignIn()
        }

        binding.tvSkip.setOnClickListener { mainActivity?.navigateToSignIn() }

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
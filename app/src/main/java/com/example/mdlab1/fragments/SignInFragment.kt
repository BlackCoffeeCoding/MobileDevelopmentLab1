package com.example.mdlab1.fragments

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.mdlab1.activities.MainActivity
import com.example.mdlab1.databinding.FragmentSignInBinding

class SignInFragment : Fragment() {

    private var _binding: FragmentSignInBinding? = null
    private val binding get() = _binding!!
    private val TAG = "SignInFragment"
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
        _binding = FragmentSignInBinding.inflate(inflater, container, false)
        Log.d(TAG, "onCreateView called")

        val passedEmail = arguments?.getString("email")
        if (!passedEmail.isNullOrEmpty()) {
            binding.etEmail.setText(passedEmail)
        }

        binding.btnSignIn.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val pass = binding.etPassword.text.toString()

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                binding.tilEmail.error = "Неверный email"
                return@setOnClickListener
            } else binding.tilEmail.error = null

            if (pass.length < 4) {
                binding.tilPassword.error = "Пароль должен быть не менее 4 символов"
                return@setOnClickListener
            } else binding.tilPassword.error = null

            mainActivity?.navigateToHome()
        }

        binding.tvSignUp.setOnClickListener {
            mainActivity?.navigateToSignUp()
        }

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
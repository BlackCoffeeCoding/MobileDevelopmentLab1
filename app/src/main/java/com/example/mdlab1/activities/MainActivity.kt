package com.example.mdlab1.activities

import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.mdlab1.R
import com.example.mdlab1.fragments.HomeFragment
import com.example.mdlab1.fragments.OnboardFragment
import com.example.mdlab1.fragments.SignInFragment
import com.example.mdlab1.fragments.SignUpFragment

class MainActivity : AppCompatActivity() {
    private val TAG = "MainActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            navigateTo(OnboardFragment(), addToBackStack = false)
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                handleBackNavigation()
            }
        })
    }

    fun navigateTo(fragment: Fragment, addToBackStack: Boolean = true) {
        val transaction = supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
        if (addToBackStack) transaction.addToBackStack(fragment::class.java.simpleName)
        transaction.commit()
    }

    fun navigateToSignIn() = navigateTo(SignInFragment())
    fun navigateToSignUp() = navigateTo(SignUpFragment())
    fun navigateToHome() = navigateTo(HomeFragment())
    fun navigateToOnboard() = navigateTo(OnboardFragment(), addToBackStack = false)

    private fun handleBackNavigation() {
        val currentFragment =
            supportFragmentManager.findFragmentById(R.id.fragmentContainer)

        when (currentFragment) {
            is HomeFragment, is OnboardFragment -> {
                finish()
            }

            is SignUpFragment -> {
                supportFragmentManager.popBackStack()
            }

            is SignInFragment -> {
                supportFragmentManager.popBackStack()
                navigateToOnboard()
            }

            else -> finish()
        }
    }
}
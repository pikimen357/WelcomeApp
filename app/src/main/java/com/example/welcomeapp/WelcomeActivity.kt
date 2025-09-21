package com.example.welcomeapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.welcomeapp.databinding.ActivityWelcomeBinding

class WelcomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWelcomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityWelcomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Handle system bars
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Get username from intent (if passed from registration)
        val username = intent.getStringExtra("username")

        setupViews(username)
    }

    private fun setupViews(username: String?) {
        // Update welcome message if username is available
//        if (!username.isNullOrEmpty()) {
//            binding.tvWelcome.text = "Welcome, $username!"
//        }

        // Optional: Add a logout or back button
        binding.btnBack.setOnClickListener {
            // Go back to login/register screen
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }

    // Handle back button press
    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        // Prevent going back to login screen accidentally
        // You can customize this behavior
        super.onBackPressed()
    }
}
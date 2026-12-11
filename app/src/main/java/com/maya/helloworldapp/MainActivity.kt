package com.maya.helloworldapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.maya.helloworldapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var clickCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
    }

    private fun setupListeners() {
        binding.btnGreet.setOnClickListener {
            clickCount++
            val message = if (clickCount % 2 == 1) {
                "हेलो! आपका दिन शुभ हो!"
            } else {
                getString(R.string.hello_world)
            }
            binding.tvGreeting.text = message
            Toast.makeText(this, "अभिवादन बदल दिया गया है!", Toast.LENGTH_SHORT).show()
        }
    }
}
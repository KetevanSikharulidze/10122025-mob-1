package com.example.a10122025_mob_1

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import coil.load
import com.example.a10122025_mob_1.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    // 1. Declare the binding object
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 2. Initialize View Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 3. Set up the click listener for the button
        binding.clickButton.setOnClickListener {
            fetchJokeAndDisplay()
        }

        // Load an initial joke when the app starts
        fetchJokeAndDisplay()
    }

    /**
     * Fetches the joke data using Retrofit and Coroutines and updates the UI.
     */
    private fun fetchJokeAndDisplay() {
        // Use lifecycleScope.launch to ensure the coroutine is tied to the Activity's lifecycle
        lifecycleScope.launch {
            try {
                // Call the suspended API function
                val joke = RetrofitClient.apiService.getRandomJoke()

                // Update UI elements on the Main thread (which we are already on here)

                // Update Joke Text
                binding.textView.text = joke.value

                // Update Updated At time (using the jokeUpdatedAtTV ID from your XML)
                binding.jokeUpdatedAtTV.text = "Updated: ${joke.updatedAt.substringBefore(".")}"
                // .substringBefore(".") cleans up the timestamp slightly

                // Update Icon using Coil
                // Coil automatically handles loading the URL into the ImageView
                binding.jokeImageView.load(joke.iconUrl) {
                    crossfade(true) // Nice fading effect
                    placeholder(R.drawable.ic_launcher_foreground) // Optional: show a drawable while loading
                    error(R.drawable.ic_launcher_background) // Optional: show if loading fails
                }

            } catch (e: Exception) {
                // Display an error message if the network call fails
                Toast.makeText(
                    this@MainActivity,
                    "Failed to fetch joke: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
                e.printStackTrace()
            }
        }
    }
}
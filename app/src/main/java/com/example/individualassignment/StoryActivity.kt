package com.example.individualassignment

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class StoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_story)

        val tvStory = findViewById<TextView>(R.id.tv_story)
        val btnBack = findViewById<Button>(R.id.btn_back)

        tvStory.text = generateStory(intent)
        btnBack.setOnClickListener { finish() }
    }

    private fun generateStory(intent: Intent): String {
        val firstName = intent.getStringExtra("firstName") ?: ""
        val lastName = intent.getStringExtra("lastName") ?: ""
        val yearOfBirth = intent.getStringExtra("yearOfBirth") ?: ""
        val hometown = intent.getStringExtra("hometown") ?: ""
        val gender = intent.getStringExtra("gender") ?: ""
        val pronoun = if (gender == "Male") "he" else "she"
        val possessivePronoun = if (gender == "Male") "his" else "her"

        // Build comma-separated list of good manners
        val mannersList = mutableListOf<String>()
        if (intent.getBooleanExtra("respect", false)) mannersList.add("respecting everyone")
        if (intent.getBooleanExtra("help", false)) mannersList.add("helping others")
        if (intent.getBooleanExtra("honest", false)) mannersList.add("being honest")

        val mannersText = when (mannersList.size) {
            0 -> "always being kind"
            1 -> mannersList[0]
            2 -> "${mannersList[0]} and ${mannersList[1]}"
            else -> "${mannersList[0]}, ${mannersList[1]}, and ${mannersList[2]}"
        }

        // Three creative story templates, one chosen at random
        val templates = listOf(
            // Template 1: Origin story
            "$firstName $lastName was born in $yearOfBirth in $hometown. " +
                "Known for $mannersText, $pronoun grew up to inspire " +
                "$possessivePronoun entire community.",

            // Template 2: Journey story
            "In $yearOfBirth, $firstName entered the world in $hometown. " +
                "From a young age, $pronoun showed $possessivePronoun true character " +
                "through $mannersText. $firstName $lastName became a beloved " +
                "figure everywhere.",

            // Template 3: Legacy story
            "Meet $firstName $lastName, born in $hometown in $yearOfBirth. " +
                pronoun.replaceFirstChar { it.uppercase() } +
                " lived by simple yet powerful values: $mannersText. " +
                possessivePronoun.replaceFirstChar { it.uppercase() } +
                " story continues to inspire and touch hearts today."
        )

        return templates[Random.nextInt(templates.size)]
    }
}

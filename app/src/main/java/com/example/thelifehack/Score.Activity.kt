package com.example.thelifehack

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.jvm.java

class ScoreActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_score)

        val txtScore = findViewById<TextView>(R.id.txtScore)
        val txtMessage = findViewById<TextView>(R.id.txtMessage)
        val btnReview = findViewById<Button>(R.id.btnReview)

        val score = intent.getIntExtra("score",0)
        val total = intent.getIntExtra("total", 0)

        txtScore.text = "Score: $score / $total"

        txtMessage.text = when{
            score >= 3 -> "Master Hacker!"
            else -> "Stay Protected on the Internet"
        }

        btnReview.setOnClickListener {
            startActivity(Intent(this, ScoreActivity::class.java))
        }
    }
}

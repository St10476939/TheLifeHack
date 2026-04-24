package com.example.thelifehack

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class QuizActivity : AppCompatActivity() {
    private lateinit var questions: ArrayList<Questions>
    private var currentIndex = 0
    private var score = 0
    private var answered = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_quiz)

        val txtQuestion = findViewById<TextView>(R.id.txtQuestion)
        val txtResult = findViewById<TextView>(R.id.txtResult)
        val btnHack = findViewById<Button>(R.id.btnHack)
        val btnMyth = findViewById<Button>(R.id.btnMyth)
        val btnNext = findViewById<Button>(R.id.btnNext)

        questions = arrayListOf(
            Questions("Putting your phone in rice fixes water damage", false, "Rice does not fix internal damage."),
            Questions("Writing down notes while studying improves memory", true, "It helps memory and focus."),
            Questions("Drinking coffee dehydrates you", false, "Moderate coffee hydrates."),
            Questions("Eating pineapples every day boosts your immune system", true, "It contains vitamin C which supports immunity.")
        )

        fun loadQuestion() {
            val q = questions[currentIndex]
            txtQuestion.text = q.text
            txtResult.text = ""
            answered = false
        }

        fun checkAnswer(userAnswer: Boolean) {
            if (answered) return
            val correct = questions[currentIndex]
            // FIX 4: Compare against correct.answer, not the whole Question object
            if (userAnswer == correct.answer) {
                score++
                txtResult.text = "Correct!"
            } else {
                txtResult.text = "Wrong!"
            }
            answered = true
        }

        btnHack.setOnClickListener { checkAnswer(true) }
        btnMyth.setOnClickListener { checkAnswer(false) }

        btnNext.setOnClickListener {
            if (currentIndex < questions.size - 1) {
                currentIndex++
                loadQuestion()
            } else {
                val intent = Intent(this, ScoreActivity::class.java)
                intent.putExtra("score", score)
                intent.putExtra("total", questions.size)
                startActivity(intent)
            }
        }

        loadQuestion()
    }
}
package com.example.devmatch

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.devmatch.models.Score

class Question1Activity : AppCompatActivity() {
    private lateinit var score: Score

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_question1)

        score = Score()

        val radioGroup = findViewById<RadioGroup>(R.id.radioGroup1)
        val nextButton = findViewById<Button>(R.id.nextButton1)

        nextButton.setOnClickListener {
            val selectedId = radioGroup.checkedRadioButtonId
            if (selectedId == -1) {
                Toast.makeText(this, "Por favor, selecione uma opção", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val selectedRadio = findViewById<RadioButton>(selectedId)
            when (selectedRadio.id) {
                R.id.radioBackend -> {
                    score.backend += 3
                    score.fullstack += 1
                }
                R.id.radioFrontend -> {
                    score.frontend += 3
                    score.fullstack += 1
                }
                R.id.radioData -> {
                    score.data += 3
                }
                R.id.radioMobile -> {
                    score.mobile += 3
                    score.fullstack += 1
                }
                R.id.radioDevOps -> {
                    score.devops += 3
                    score.backend += 1
                }
            }

            val intent = Intent(this, Question2Activity::class.java)
            intent.putExtra("backend_score", score.backend)
            intent.putExtra("frontend_score", score.frontend)
            intent.putExtra("data_score", score.data)
            intent.putExtra("mobile_score", score.mobile)
            intent.putExtra("devops_score", score.devops)
            intent.putExtra("security_score", score.security)
            intent.putExtra("fullstack_score", score.fullstack)
            intent.putExtra("gamedev_score", score.gamedev)
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        }
    }
}

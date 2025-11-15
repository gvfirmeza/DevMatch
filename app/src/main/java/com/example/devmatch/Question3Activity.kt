package com.example.devmatch

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.devmatch.models.Score

class Question3Activity : AppCompatActivity() {
    private lateinit var score: Score

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_question3)

        score = Score(
            backend = intent.getIntExtra("backend_score", 0),
            frontend = intent.getIntExtra("frontend_score", 0),
            data = intent.getIntExtra("data_score", 0),
            mobile = intent.getIntExtra("mobile_score", 0),
            devops = intent.getIntExtra("devops_score", 0),
            security = intent.getIntExtra("security_score", 0),
            fullstack = intent.getIntExtra("fullstack_score", 0),
            gamedev = intent.getIntExtra("gamedev_score", 0)
        )

        val checkBoxDoc = findViewById<CheckBox>(R.id.checkBoxDoc)
        val checkBoxMeetings = findViewById<CheckBox>(R.id.checkBoxMeetings)
        val checkBoxDeploy = findViewById<CheckBox>(R.id.checkBoxDeploy)
        val checkBoxBugs = findViewById<CheckBox>(R.id.checkBoxBugs)
        val checkBoxPerformance = findViewById<CheckBox>(R.id.checkBoxPerformance)
        val resultButton = findViewById<Button>(R.id.resultButton)

        resultButton.setOnClickListener {
            if (!checkBoxDoc.isChecked && !checkBoxMeetings.isChecked && !checkBoxDeploy.isChecked
                && !checkBoxBugs.isChecked && !checkBoxPerformance.isChecked) {
                Toast.makeText(this, "Por favor, selecione pelo menos uma opção", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (checkBoxDoc.isChecked) {
                score.backend += 1
                score.data += 1
            }

            if (checkBoxMeetings.isChecked) {
                score.backend += 1
                score.frontend += 1
            }

            if (checkBoxDeploy.isChecked) {
                score.devops += 2
                score.backend += 1
            }

            if (checkBoxBugs.isChecked) {
                score.security += 2
                score.backend += 1
            }

            if (checkBoxPerformance.isChecked) {
                score.mobile += 1
                score.frontend += 1
                score.backend += 1
            }

            val intent = Intent(this, ResultActivity::class.java)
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
            finish()
        }
    }
}

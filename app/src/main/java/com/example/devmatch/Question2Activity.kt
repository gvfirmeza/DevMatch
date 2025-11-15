package com.example.devmatch

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.devmatch.models.Score

class Question2Activity : AppCompatActivity() {
    private lateinit var score: Score
    private var toolSelected = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_question2)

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

        val spinner = findViewById<Spinner>(R.id.toolSpinner)
        val nextButton = findViewById<Button>(R.id.nextButton2)

        val tools = resources.getStringArray(R.array.tools_array)
        val adapter = CustomSpinnerAdapter(this, R.layout.spinner_item, tools)
        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item)
        spinner.adapter = adapter

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                if (position > 0) {
                    toolSelected = true
                }
                (view as? TextView)?.setTextColor(resources.getColor(R.color.text_primary, null))
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        nextButton.setOnClickListener {
            if (!toolSelected) {
                Toast.makeText(this, "Por favor, selecione uma ferramenta", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            when (spinner.selectedItemPosition) {
                1 -> {
                    score.fullstack += 2
                    score.frontend += 1
                }
                2 -> {
                    score.mobile += 2
                    score.frontend += 1
                }
                3 -> {
                    score.data += 2
                }
                4 -> {
                    score.backend += 2
                    score.fullstack += 1
                }
                5 -> {
                    score.devops += 2
                    score.backend += 1
                }
                6 -> {
                    score.gamedev += 2
                }
                7 -> {
                    score.frontend += 2
                }
            }

            val intent = Intent(this, Question3Activity::class.java)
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

package com.example.devmatch

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.devmatch.models.Score

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val score = Score(
            backend = intent.getIntExtra("backend_score", 0),
            frontend = intent.getIntExtra("frontend_score", 0),
            data = intent.getIntExtra("data_score", 0),
            mobile = intent.getIntExtra("mobile_score", 0),
            devops = intent.getIntExtra("devops_score", 0),
            security = intent.getIntExtra("security_score", 0),
            fullstack = intent.getIntExtra("fullstack_score", 0),
            gamedev = intent.getIntExtra("gamedev_score", 0)
        )

        val profileName = score.getWinningProfile()
        val profileDescription = getProfileDescription(profileName)
        val profileIcon = getProfileIcon(profileName)

        val fragment = ResultFragment.newInstance(profileName, profileDescription, profileIcon)
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()

        // Configura botão de compartilhar
        val shareButton = findViewById<Button>(R.id.shareButton)
        shareButton.setOnClickListener {
            val shareIntent = Intent().apply {
                action = Intent.ACTION_SEND
                putExtra(Intent.EXTRA_TEXT, "Fiz o DevMatch e meu perfil é: $profileName! 🚀")
                type = "text/plain"
            }
            startActivity(Intent.createChooser(shareIntent, "Compartilhar resultado"))
        }

        // Configura botão de refazer
        val retakeButton = findViewById<Button>(R.id.retakeButton)
        retakeButton.setOnClickListener {
            val intent = Intent(this, WelcomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }

    private fun getProfileDescription(profileName: String): String {
        return when (profileName) {
            "Arquiteto de Soluções" -> getString(R.string.profile_architect_desc)
            "Mago do Frontend" -> getString(R.string.profile_frontend_desc)
            "Cientista de Dados" -> getString(R.string.profile_data_scientist_desc)
            "Ninja Mobile" -> getString(R.string.profile_mobile_desc)
            "DevOps Master" -> getString(R.string.profile_devops_desc)
            "Guardian da Segurança" -> getString(R.string.profile_security_desc)
            "Game Developer" -> getString(R.string.profile_gamedev_desc)
            else -> getString(R.string.profile_fullstack_desc)
        }
    }

    private fun getProfileIcon(profileName: String): Int {
        return when (profileName) {
            "Arquiteto de Soluções" -> R.drawable.ic_profile_architect
            "Mago do Frontend" -> R.drawable.ic_profile_frontend
            "Cientista de Dados" -> R.drawable.ic_profile_data_scientist
            "Ninja Mobile" -> R.drawable.ic_profile_mobile
            "DevOps Master" -> R.drawable.ic_profile_devops
            "Guardian da Segurança" -> R.drawable.ic_profile_security
            "Game Developer" -> R.drawable.ic_profile_gamedev
            else -> R.drawable.ic_profile_fullstack
        }
    }
}

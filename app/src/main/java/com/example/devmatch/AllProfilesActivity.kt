package com.example.devmatch

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AllProfilesActivity : AppCompatActivity() {
    private val profiles = listOf(
        Triple("Arquiteto de Soluções", "", R.drawable.ic_profile_architect),
        Triple("Mago do Frontend", "", R.drawable.ic_profile_frontend),
        Triple("Cientista de Dados", "", R.drawable.ic_profile_data_scientist),
        Triple("Ninja Mobile", "", R.drawable.ic_profile_mobile),
        Triple("DevOps Master", "", R.drawable.ic_profile_devops),
        Triple("Guardian da Segurança", "", R.drawable.ic_profile_security),
        Triple("Game Developer", "", R.drawable.ic_profile_gamedev),
        Triple("Dev Full Stack", "", R.drawable.ic_profile_fullstack)
    )
    
    private var currentIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_all_profiles)

        val profilesWithDesc = listOf(
            Triple("Arquiteto de Soluções", getString(R.string.profile_architect_desc), R.drawable.ic_profile_architect),
            Triple("Mago do Frontend", getString(R.string.profile_frontend_desc), R.drawable.ic_profile_frontend),
            Triple("Cientista de Dados", getString(R.string.profile_data_scientist_desc), R.drawable.ic_profile_data_scientist),
            Triple("Ninja Mobile", getString(R.string.profile_mobile_desc), R.drawable.ic_profile_mobile),
            Triple("DevOps Master", getString(R.string.profile_devops_desc), R.drawable.ic_profile_devops),
            Triple("Guardian da Segurança", getString(R.string.profile_security_desc), R.drawable.ic_profile_security),
            Triple("Game Developer", getString(R.string.profile_gamedev_desc), R.drawable.ic_profile_gamedev),
            Triple("Dev Full Stack", getString(R.string.profile_fullstack_desc), R.drawable.ic_profile_fullstack)
        )

        val prevButton = findViewById<Button>(R.id.prevProfileButton)
        val nextButton = findViewById<Button>(R.id.nextProfileButton)
        val counterText = findViewById<TextView>(R.id.profileCounterText)

        fun updateProfile() {
            val profile = profilesWithDesc[currentIndex]
            val fragment = ResultFragment.newInstance(profile.first, profile.second, profile.third)
            
            supportFragmentManager.beginTransaction()
                .replace(R.id.profileFragmentContainer, fragment)
                .commit()
            
            counterText.text = "${currentIndex + 1} de ${profilesWithDesc.size}"
            prevButton.isEnabled = currentIndex > 0
            nextButton.isEnabled = currentIndex < profilesWithDesc.size - 1
        }

        prevButton.setOnClickListener {
            if (currentIndex > 0) {
                currentIndex--
                updateProfile()
            }
        }

        nextButton.setOnClickListener {
            if (currentIndex < profilesWithDesc.size - 1) {
                currentIndex++
                updateProfile()
            }
        }

        updateProfile()
    }
}

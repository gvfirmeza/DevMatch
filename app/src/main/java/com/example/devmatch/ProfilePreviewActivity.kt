package com.example.devmatch

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class ProfilePreviewActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile_preview)

        val profileName = intent.getStringExtra("profile_name") ?: "Dev Full Stack"
        val profileDescription = intent.getStringExtra("profile_description") ?: ""
        val profileIcon = intent.getIntExtra("profile_icon", R.drawable.ic_profile_fullstack)

        val fragment = ResultFragment.newInstance(profileName, profileDescription, profileIcon)
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}

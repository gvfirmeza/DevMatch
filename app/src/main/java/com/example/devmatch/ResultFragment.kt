package com.example.devmatch

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment

class ResultFragment : Fragment() {
    private lateinit var profileName: String
    private lateinit var profileDescription: String
    private var profileIcon: Int = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_result, container, false)

        val profileIconView = view.findViewById<ImageView>(R.id.profileIconImageView)
        val profileNameView = view.findViewById<TextView>(R.id.profileNameTextView)
        val profileDescView = view.findViewById<TextView>(R.id.profileDescriptionTextView)

        arguments?.let {
            profileName = it.getString("profile_name", "")
            profileDescription = it.getString("profile_description", "")
            profileIcon = it.getInt("profile_icon", 0)

            profileIconView.setImageResource(profileIcon)
            profileNameView.text = profileName
            profileDescView.text = profileDescription
        }

        return view
    }

    companion object {
        fun newInstance(profileName: String, profileDescription: String, profileIcon: Int): ResultFragment {
            val fragment = ResultFragment()
            val args = Bundle()
            args.putString("profile_name", profileName)
            args.putString("profile_description", profileDescription)
            args.putInt("profile_icon", profileIcon)
            fragment.arguments = args
            return fragment
        }
    }
}

package com.example.devmatch

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import androidx.core.content.ContextCompat

class CustomSpinnerAdapter(
    context: Context,
    private val resource: Int,
    private val objects: Array<String>
) : ArrayAdapter<String>(context, resource, objects) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(resource, parent, false)
        val textView = view as TextView
        textView.text = objects[position]
        textView.setTextColor(ContextCompat.getColor(context, R.color.text_primary))
        return view
    }

    override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.spinner_dropdown_item, parent, false)
        val textView = view as TextView
        textView.text = objects[position]
        textView.setTextColor(ContextCompat.getColor(context, R.color.text_primary))
        return view
    }
}

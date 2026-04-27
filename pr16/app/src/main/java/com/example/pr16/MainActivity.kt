package com.example.pr16

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    public var PREFS_FILE = "Account"
    public var PREF_NAME = "Name"
    lateinit var settings: SharedPreferences
    lateinit var nameView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        settings = getSharedPreferences(PREFS_FILE, MODE_PRIVATE)
    }
    fun openSpinner(view: View) {
        val intent = Intent(this, spinner::class.java)
        startActivity(intent)
    }
    override fun onResume() {
        super.onResume()
        getName(findViewById(android.R.id.content))
    }
    fun getName(view: View) {
        nameView = findViewById(R.id.nameView)
        val name = settings.getString(PREF_NAME, "не определено")
        nameView.setText(name)
    }
}
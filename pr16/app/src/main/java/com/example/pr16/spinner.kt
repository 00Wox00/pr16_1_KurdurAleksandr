package com.example.pr16
import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class spinner : AppCompatActivity() {

    lateinit var spin: Spinner
    lateinit var adapter: ArrayAdapter<String>
    lateinit var settings: SharedPreferences
    public var PREFS_FILE = "Account"
    public var PREF_NAME = "Name"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_spinner)

        settings = getSharedPreferences(PREFS_FILE, MODE_PRIVATE)

        spin = findViewById<Spinner>(R.id.sp)
        ArrayAdapter.createFromResource(
            this,
            R.array.catNames,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spin.adapter = adapter
        }
        val savedName = settings.getString(PREF_NAME, "Треугольник")
        val pos = (spin.adapter as ArrayAdapter<String>).getPosition(savedName)
        spin.setSelection(pos)
        findViewById<Button>(R.id.btnSave).setOnClickListener {
            saveName(it)
        }
    }

    fun saveName(view: View) {
        val nameBox = findViewById<EditText>(R.id.nameBox)
        val name = spin.selectedItem.toString() + ": " + nameBox.getText().toString()
        AlertDialog.Builder(this)
            .setTitle("Сохранить?")
            .setMessage("Фигура и значение: $name")
            .setPositiveButton("Да") { _, _ ->
                val prefEditor = settings.edit()
                prefEditor.putString(PREF_NAME, name)
                prefEditor.apply()
                Toast.makeText(this, "Сохранено!", Toast.LENGTH_SHORT).show()
                finish()
            }
            .setNegativeButton("Отмена", null)
            .show()
    }
}
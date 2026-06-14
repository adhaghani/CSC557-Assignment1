package com.example.individualassignment

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etFirstName: EditText
    private lateinit var etLastName: EditText
    private lateinit var etYearOfBirth: EditText
    private lateinit var etHometown: EditText
    private lateinit var rgGender: RadioGroup
    private lateinit var rbMale: RadioButton
    private lateinit var rbFemale: RadioButton
    private lateinit var cbRespect: CheckBox
    private lateinit var cbHelp: CheckBox
    private lateinit var cbHonest: CheckBox
    private lateinit var btnReset: Button
    private lateinit var btnSubmit: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Bind views
        etFirstName = findViewById(R.id.et_first_name)
        etLastName = findViewById(R.id.et_last_name)
        etYearOfBirth = findViewById(R.id.et_year_of_birth)
        etHometown = findViewById(R.id.et_hometown)
        rgGender = findViewById(R.id.rg_gender)
        rbMale = findViewById(R.id.rb_male)
        rbFemale = findViewById(R.id.rb_female)
        cbRespect = findViewById(R.id.cb_respect)
        cbHelp = findViewById(R.id.cb_help)
        cbHonest = findViewById(R.id.cb_honest)
        btnReset = findViewById(R.id.btn_reset)
        btnSubmit = findViewById(R.id.btn_submit)

        btnReset.setOnClickListener { resetForm() }
        btnSubmit.setOnClickListener { onSubmit() }
    }

    private fun resetForm() {
        etFirstName.text.clear()
        etLastName.text.clear()
        etYearOfBirth.text.clear()
        etHometown.text.clear()
        rgGender.clearCheck()
        cbRespect.isChecked = false
        cbHelp.isChecked = false
        cbHonest.isChecked = false
        etFirstName.requestFocus()
    }

    private fun onSubmit() {
        val error = validateInputs()
        if (error != null) {
            Toast.makeText(this, error, Toast.LENGTH_SHORT).show()
        } else {
            startActivity(buildIntent())
        }
    }

    private fun validateInputs(): String? {
        val firstName = etFirstName.text.toString().trim()
        val lastName = etLastName.text.toString().trim()
        val yearOfBirth = etYearOfBirth.text.toString().trim()
        val hometown = etHometown.text.toString().trim()

        if (firstName.isEmpty() || lastName.isEmpty() ||
            yearOfBirth.isEmpty() || hometown.isEmpty()
        ) {
            return getString(R.string.error_empty_fields)
        }

        if (!yearOfBirth.matches(Regex("^\\d{4}$"))) {
            return getString(R.string.error_invalid_year)
        }

        val year = yearOfBirth.toInt()
        if (year < 1900 || year > 2026) {
            return getString(R.string.error_invalid_year)
        }

        if (rgGender.checkedRadioButtonId == -1) {
            return getString(R.string.error_no_gender)
        }

        return null
    }

    private fun buildIntent(): Intent {
        val intent = Intent(this, StoryActivity::class.java)
        intent.putExtra("firstName", etFirstName.text.toString().trim())
        intent.putExtra("lastName", etLastName.text.toString().trim())
        intent.putExtra("yearOfBirth", etYearOfBirth.text.toString().trim())
        intent.putExtra("hometown", etHometown.text.toString().trim())
        intent.putExtra("gender", if (rbMale.isChecked) "Male" else "Female")
        intent.putExtra("respect", cbRespect.isChecked)
        intent.putExtra("help", cbHelp.isChecked)
        intent.putExtra("honest", cbHonest.isChecked)
        return intent
    }
}

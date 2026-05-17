package com.chethan.raktavahini

import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.database.FirebaseDatabase

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val nameEdit =
            findViewById<TextInputEditText>(R.id.nameEdit)

        val phoneEdit =
            findViewById<TextInputEditText>(R.id.phoneEdit)

        val locationEdit =
            findViewById<TextInputEditText>(R.id.locationEdit)

        val radioGroup =
            findViewById<RadioGroup>(R.id.bloodGroupRadio)

        val saveBtn =
            findViewById<Button>(R.id.saveBtn)

        val database =
            FirebaseDatabase.getInstance()

        val donorRef =
            database.getReference("donors")

        saveBtn.setOnClickListener {

            val name =
                nameEdit.text.toString()

            val phone =
                phoneEdit.text.toString()

            val location =
                locationEdit.text.toString()

            val selectedId =
                radioGroup.checkedRadioButtonId

            val selectedRadio =
                findViewById<RadioButton>(selectedId)

            val bloodGroup =
                selectedRadio.text.toString()

            val donor =
                Donor(
                    name,
                    phone,
                    location,
                    bloodGroup
                )

            donorRef.push().setValue(donor)

                .addOnSuccessListener {

                    Toast.makeText(
                        this,
                        "Profile Saved",
                        Toast.LENGTH_LONG
                    ).show()
                }
        }
    }
}
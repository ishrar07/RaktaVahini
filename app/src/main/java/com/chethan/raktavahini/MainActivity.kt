package com.chethan.raktavahini

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        auth = FirebaseAuth.getInstance()

        val email =
            findViewById<TextInputEditText>(R.id.emailEdit)

        val password =
            findViewById<TextInputEditText>(R.id.passwordEdit)

        val loginBtn =
            findViewById<Button>(R.id.loginBtn)

        val registerBtn =
            findViewById<Button>(R.id.registerBtn)

        // REGISTER

        registerBtn.setOnClickListener {

            val userEmail =
                email.text.toString().trim()

            val userPassword =
                password.text.toString().trim()

            if (userEmail.isEmpty() || userPassword.isEmpty()) {

                Toast.makeText(
                    this,
                    "Enter all fields",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                auth.createUserWithEmailAndPassword(
                    userEmail,
                    userPassword
                )

                    .addOnCompleteListener {

                        if (it.isSuccessful) {

                            Toast.makeText(
                                this,
                                "Account Created Successfully",
                                Toast.LENGTH_LONG
                            ).show()

                        } else {

                            Toast.makeText(
                                this,
                                it.exception?.message,
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
            }
        }

        // LOGIN

        loginBtn.setOnClickListener {

            val userEmail =
                email.text.toString().trim()

            val userPassword =
                password.text.toString().trim()

            auth.signInWithEmailAndPassword(
                userEmail,
                userPassword
            )

                .addOnCompleteListener {

                    if (it.isSuccessful) {

                        Toast.makeText(
                            this,
                            "Login Successful",
                            Toast.LENGTH_LONG
                        ).show()

                        startActivity(
                            Intent(
                                this,
                                HomeActivity::class.java
                            )
                        )

                        finish()

                    } else {

                        Toast.makeText(
                            this,
                            "Login Failed",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
        }
    }
}
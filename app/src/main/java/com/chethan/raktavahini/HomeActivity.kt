package com.chethan.raktavahini

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.firebase.auth.FirebaseAuth

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val auth = FirebaseAuth.getInstance()

        // USER EMAIL

        val userEmail =
            findViewById<TextView>(R.id.userEmail)

        userEmail.text =
            auth.currentUser?.email

        // TOP EMERGENCY BUTTON

        val findDonorBtn =
            findViewById<Button>(R.id.findDonorBtn)

        // SERVICE CARDS

        val findDonorCard =
            findViewById<CardView>(R.id.findDonorCard)

        val requestBloodCard =
            findViewById<CardView>(R.id.requestBloodCard)

        val profileCard =
            findViewById<CardView>(R.id.profileCard)

        val logoutCard =
            findViewById<CardView>(R.id.logoutCard)

        // OPEN DONOR LIST

        findDonorBtn.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    DonorListActivity::class.java
                )
            )
        }

        // FIND DONOR CARD

        findDonorCard.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    DonorListActivity::class.java
                )
            )
        }

        // REQUEST BLOOD CARD

        requestBloodCard.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    DonorListActivity::class.java
                )
            )
        }

        // PROFILE CARD

        profileCard.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    ProfileActivity::class.java
                )
            )
        }

        // LOGOUT

        logoutCard.setOnClickListener {

            auth.signOut()

            startActivity(
                Intent(
                    this,
                    MainActivity::class.java
                )
            )

            finish()
        }
    }
}
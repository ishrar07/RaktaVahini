package com.chethan.raktavahini

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class DonorListActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var donorList: ArrayList<Donor>
    private lateinit var allDonors: ArrayList<Donor>

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_donor_list)

        recyclerView =
            findViewById(R.id.recyclerView)

        val spinner =
            findViewById<Spinner>(R.id.bloodFilterSpinner)

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        donorList = arrayListOf()
        allDonors = arrayListOf()

        val adapter =
            DonorAdapter(donorList)

        recyclerView.adapter = adapter

        // BLOOD GROUP FILTER OPTIONS

        val bloodGroups = arrayOf(
            "All",
            "A+",
            "A-",
            "B+",
            "B-",
            "O+",
            "O-",
            "AB+",
            "AB-"
        )

        val spinnerAdapter =
            ArrayAdapter(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                bloodGroups
            )

        spinner.adapter = spinnerAdapter

        // FIREBASE

        val ref =
            FirebaseDatabase.getInstance()
                .getReference("donors")

        ref.addValueEventListener(
            object : ValueEventListener {

                override fun onDataChange(snapshot: DataSnapshot) {

                    donorList.clear()
                    allDonors.clear()

                    for (data in snapshot.children) {

                        val donor =
                            data.getValue(Donor::class.java)

                        if (donor != null) {

                            donorList.add(donor)
                            allDonors.add(donor)
                        }
                    }

                    adapter.notifyDataSetChanged()
                }

                override fun onCancelled(error: DatabaseError) {

                }
            }
        )

        // FILTER LOGIC

        spinner.setOnItemSelectedListener(
            object : android.widget.AdapterView.OnItemSelectedListener {

                override fun onItemSelected(
                    parent: android.widget.AdapterView<*>?,
                    view: android.view.View?,
                    position: Int,
                    id: Long
                ) {

                    val selectedGroup =
                        bloodGroups[position]

                    donorList.clear()

                    if (selectedGroup == "All") {

                        donorList.addAll(allDonors)

                    } else {

                        for (donor in allDonors) {

                            if (donor.bloodGroup == selectedGroup) {

                                donorList.add(donor)
                            }
                        }
                    }

                    adapter.notifyDataSetChanged()
                }

                override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {

                }
            }
        )
    }
}
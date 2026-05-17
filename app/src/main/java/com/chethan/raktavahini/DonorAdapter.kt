package com.chethan.raktavahini

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DonorAdapter(
    private val donorList: List<Donor>
) : RecyclerView.Adapter<DonorAdapter.DonorViewHolder>() {

    class DonorViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val name =
            itemView.findViewById<TextView>(R.id.nameText)

        val blood =
            itemView.findViewById<TextView>(R.id.bloodText)

        val phone =
            itemView.findViewById<TextView>(R.id.phoneText)

        val location =
            itemView.findViewById<TextView>(R.id.locationText)

        val callBtn =
            itemView.findViewById<Button>(R.id.callBtn)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): DonorViewHolder {

        val view =
            LayoutInflater.from(parent.context)
                .inflate(
                    R.layout.item_donor,
                    parent,
                    false
                )

        return DonorViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: DonorViewHolder,
        position: Int
    ) {

        val donor = donorList[position]

        holder.name.text = donor.name
        holder.blood.text = donor.bloodGroup
        holder.phone.text = donor.phone
        holder.location.text = donor.location

        // CALL BUTTON

        holder.callBtn.setOnClickListener {

            val intent =
                Intent(
                    Intent.ACTION_DIAL,
                    Uri.parse("tel:${donor.phone}")
                )

            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {

        return donorList.size
    }
}
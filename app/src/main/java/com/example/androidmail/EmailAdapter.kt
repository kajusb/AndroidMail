package com.example.androidmail
import Email
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class EmailAdapter(private val emails: List<Email>) : RecyclerView.Adapter<EmailAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val context = parent.context
        val inflater = LayoutInflater.from(context)
        val contactView = inflater.inflate(R.layout.email_item, parent, false)
        return ViewHolder(contactView)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val email = emails.get(position)
        holder.senderTv.text = email.sender
        holder.titleTv.text = email.title
        holder.summaryTv.text = email.summary
    }

    override fun getItemCount(): Int {
        return emails.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val senderTv: TextView
        val titleTv: TextView
        val summaryTv: TextView

        init {
            senderTv = itemView.findViewById(R.id.senderTv)
            titleTv = itemView.findViewById(R.id.titleTv)
            summaryTv = itemView.findViewById(R.id.summaryTv)
        }
    }
}
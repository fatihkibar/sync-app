package com.sync.notify

import android.text.format.DateFormat
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class NotifAdapter(private val items: List<NotifItem>):
 RecyclerView.Adapter<NotifAdapter.VH>() {

 class VH(view: View): RecyclerView.ViewHolder(view) {
 val title: TextView = view.findViewById(R.id.txtTitle)
 val text: TextView = view.findViewById(R.id.txtText)
 val time: TextView = view.findViewById(R.id.txtTime)
 }

 override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
 val v = LayoutInflater.from(parent.context)
.inflate(R.layout.item_notif, parent, false)
 return VH(v)
 }

 override fun onBindViewHolder(holder: VH, position: Int) {
 val item = items[position]
 holder.title.text = item.title
 holder.text.text = item.text
 holder.time.text = DateFormat.format("dd.MM.yyyy HH:mm:ss", item.time).toString()
 }

 override fun getItemCount(): Int = items.size
}

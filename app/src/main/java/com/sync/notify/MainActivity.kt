package com.sync.notify

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity: AppCompatActivity() {

 private lateinit var recycler: RecyclerView
 private lateinit var status: TextView

 override fun onCreate(savedInstanceState: Bundle?) {
 super.onCreate(savedInstanceState)
 setContentView(R.layout.activity_main)

 recycler = findViewById(R.id.recycler)
 status = findViewById(R.id.txtStatus)

 recycler.layoutManager = LinearLayoutManager(this)

 findViewById<Button>(R.id.btnPermission).setOnClickListener {
 startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
 }

 findViewById<Button>(R.id.btnClear).setOnClickListener {
 NotificationStore.clear(this)
 refresh()
 }
 }

 override fun onResume() {
 super.onResume()
 refresh()
 }

 private fun refresh() {
 val enabled = isNotificationAccessEnabled()
 status.text = if (enabled)
 "Durum: Bildirim erişimi AÇIK"
 else
 "Durum: Bildirim erişimi KAPALI - butona bas"
 recycler.adapter = NotifAdapter(NotificationStore.getAll(this))
 }

 private fun isNotificationAccessEnabled(): Boolean {
 val flat = Settings.Secure.getString(
 contentResolver,
 "enabled_notification_listeners"
 ) ?: return false
 return flat.contains(packageName)
 }
}

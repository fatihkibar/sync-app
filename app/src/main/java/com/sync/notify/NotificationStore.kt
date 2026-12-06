package com.sync.notify

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

data class NotifItem(
 val title: String,
 val text: String,
 val pkg: String,
 val time: Long
)

object NotificationStore {
 private const val PREF = "notif_store"
 private const val KEY = "items"
 private const val MAX = 500

 fun add(context: Context, title: String, text: String, pkg: String, time: Long) {
 val prefs = context.getSharedPreferences(PREF, Context.MODE_PRIVATE)
 val arr = JSONArray(prefs.getString(KEY, "[]"))
 val obj = JSONObject()
 obj.put("title", title)
 obj.put("text", text)
 obj.put("pkg", pkg)
 obj.put("time", time)
 arr.put(obj)

 val trimmed = JSONArray()
 val start = if (arr.length() > MAX) arr.length() - MAX else 0
 for (i in start until arr.length()) {
 trimmed.put(arr.get(i))
 }
 prefs.edit().putString(KEY, trimmed.toString()).apply()
 }

 fun getAll(context: Context): List<NotifItem> {
 val prefs = context.getSharedPreferences(PREF, Context.MODE_PRIVATE)
 val arr = JSONArray(prefs.getString(KEY, "[]"))
 val list = mutableListOf<NotifItem>()
 for (i in arr.length() - 1 downTo 0) {
 val o = arr.getJSONObject(i)
 list.add(
 NotifItem(
 o.optString("title"),
 o.optString("text"),
 o.optString("pkg"),
 o.optLong("time")
 )
 )
 }
 return list
 }

 fun clear(context: Context) {
 context.getSharedPreferences(PREF, Context.MODE_PRIVATE).edit().clear().apply()
 }
}

package com.sync.notify

import android.app.Notification
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification

class NotificationListener: NotificationListenerService() {

 override fun onNotificationPosted(sbn: StatusBarNotification) {
 val extras = sbn.notification.extras
 val title = extras.getString(Notification.EXTRA_TITLE) ?: ""
 val text = extras.getCharSequence(Notification.EXTRA_TEXT)?.toString() ?: ""
 val pkg = sbn.packageName
 val time = sbn.postTime

 if (text.isNotEmpty() || title.isNotEmpty()) {
 NotificationStore.add(applicationContext, title, text, pkg, time)
 }
 }
}

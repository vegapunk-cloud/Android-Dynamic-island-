
package com.example.universaldynamicisland

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.util.Log

class NotificationListener : NotificationListenerService() {

    override fun onNotificationPosted(
        sbn: StatusBarNotification
    ) {
        val packageName = sbn.packageName

        Log.d(
            "DynamicIsland",
            "Notification received from: $packageName"
        )
    }

    override fun onNotificationRemoved(
        sbn: StatusBarNotification
    ) {
        Log.d(
            "DynamicIsland",
            "Notification removed from: ${sbn.packageName}"
        )
    }
}


package com.example.universaldynamicisland

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import android.os.Build

data class BatteryWarning(
    val threshold: Int,
    val currentPercentage: Int
)

class BatteryMonitor(private val context: Context) {

    private var lastWarning: Int? = null
    private var listener: ((BatteryWarning) -> Unit)? = null
    private var registered = false

    private val receiver = object : BroadcastReceiver() {
        override fun onReceive(
            context: Context,
            intent: Intent
        ) {
            checkBattery(intent)
        }
    }

    fun start(onWarning: (BatteryWarning) -> Unit) {
        listener = onWarning

        if (registered) return

        val filter = IntentFilter(
            Intent.ACTION_BATTERY_CHANGED
        )

        val stickyIntent =
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(
                    receiver,
                    filter,
                    Context.RECEIVER_NOT_EXPORTED
                )
            } else {
                context.registerReceiver(receiver, filter)
            }

        registered = true

        stickyIntent?.let {
            checkBattery(it)
        }
    }

    private fun checkBattery(intent: Intent) {
        val level = intent.getIntExtra(
            BatteryManager.EXTRA_LEVEL, -1
        )

        val scale = intent.getIntExtra(
            BatteryManager.EXTRA_SCALE, -1
        )

        if (level < 0 || scale <= 0) return

        val percentage = level * 100 / scale

        val plugged = intent.getIntExtra(
            BatteryManager.EXTRA_PLUGGED, 0
        ) != 0

        if (plugged || percentage > 20) {
            lastWarning = null
            return
        }

        val threshold = when {
            percentage <= 5 -> 5
            percentage <= 15 -> 15
            else -> 20
        }

        if (lastWarning != threshold) {
            lastWarning = threshold

            listener?.invoke(
                BatteryWarning(
                    threshold,
                    percentage
                )
            )
        }
    }

    fun stop() {
        if (registered) {
            context.unregisterReceiver(receiver)
            registered = false
        }

        listener = null
    }
}

package app.lawnchair.glance.data

import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import android.text.format.DateFormat
import app.lawnchair.glance.model.GlanceSnapshot
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DeviceStatusRepository(private val context: Context) {

    fun readSnapshot(): GlanceSnapshot {
        val now = Date()
        val locale = Locale.getDefault()
        val timePattern = if (DateFormat.is24HourFormat(context)) "HH:mm" else "h:mm"
        val time = SimpleDateFormat(timePattern, locale).format(now)
        val date = SimpleDateFormat("EEEE, d MMMM", locale).format(now)
            .replaceFirstChar { if (it.isLowerCase()) it.titlecase(locale) else it.toString() }

        val batteryIntent = context.registerReceiver(
            null,
            IntentFilter(Intent.ACTION_BATTERY_CHANGED),
        )
        val level = batteryIntent?.getIntExtra(BatteryManager.EXTRA_LEVEL, -1) ?: -1
        val scale = batteryIntent?.getIntExtra(BatteryManager.EXTRA_SCALE, -1) ?: -1
        val status = batteryIntent?.getIntExtra(BatteryManager.EXTRA_STATUS, -1) ?: -1
        val percent = if (level >= 0 && scale > 0) {
            ((level * 100f) / scale).toInt().coerceIn(0, 100)
        } else {
            null
        }
        val charging = status == BatteryManager.BATTERY_STATUS_CHARGING ||
            status == BatteryManager.BATTERY_STATUS_FULL

        return GlanceSnapshot(
            dateLabel = date,
            timeLabel = time,
            batteryPercent = percent,
            isCharging = charging,
        )
    }
}

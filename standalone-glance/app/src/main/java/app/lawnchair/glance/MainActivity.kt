package app.lawnchair.glance

import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import app.lawnchair.glance.data.DeviceStatusRepository
import app.lawnchair.glance.model.GlanceSnapshot
import app.lawnchair.glance.ui.GlanceCardView

class MainActivity : Activity() {
    private lateinit var repository: DeviceStatusRepository
    private lateinit var timeText: TextView
    private lateinit var dateText: TextView
    private lateinit var batteryCard: GlanceCardView
    private var receiverRegistered = false

    private val systemChanges = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            renderSnapshot(repository.readSnapshot())
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        repository = DeviceStatusRepository(this)
        buildScreen()
        renderSnapshot(repository.readSnapshot())
    }

    override fun onStart() {
        super.onStart()
        registerSystemReceiver()
        renderSnapshot(repository.readSnapshot())
    }

    override fun onStop() {
        if (receiverRegistered) {
            unregisterReceiver(systemChanges)
            receiverRegistered = false
        }
        super.onStop()
    }

    private fun buildScreen() {
        val scroll = ScrollView(this).apply {
            setFillViewport(true)
            setBackgroundColor(0xFF101318.toInt())
        }
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24.dp, 28.dp, 24.dp, 28.dp)
        }

        val appLabel = TextView(this).apply {
            text = "LAWNCHAIR"
            textSize = 12f
            letterSpacing = 0.16f
            setTextColor(0xFF9AA8BA.toInt())
        }
        val heading = TextView(this).apply {
            text = "Glance"
            textSize = 30f
            setTextColor(0xFFF1F3F4.toInt())
            setPadding(0, 8.dp, 0, 4.dp)
        }
        val intro = TextView(this).apply {
            text = "Your day, at a glance."
            textSize = 14f
            setTextColor(0xFFB8C0CC.toInt())
            setPadding(0, 0, 0, 24.dp)
        }

        timeText = TextView(this).apply {
            textSize = 56f
            setTextColor(0xFFF7F9FC.toInt())
            includeFontPadding = false
        }
        dateText = TextView(this).apply {
            textSize = 16f
            setTextColor(0xFFB8C0CC.toInt())
            setPadding(0, 8.dp, 0, 24.dp)
        }

        val dateCard = GlanceCardView(this).apply {
            bind("Today", "Your date and time are read directly from Android.")
        }
        batteryCard = GlanceCardView(this).apply {
            bind("Battery", "Reading device status…")
        }

        val section = TextView(this).apply {
            text = "DEVICE STATUS"
            textSize = 11f
            letterSpacing = 0.12f
            setTextColor(0xFF9AA8BA.toInt())
            setPadding(2.dp, 26.dp, 0, 12.dp)
        }

        val note = TextView(this).apply {
            text = "Standalone app • No launcher integration • No Smartspacer"
            textSize = 12f
            setTextColor(0xFF778394.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 28.dp, 0, 8.dp)
        }

        root.addView(appLabel, matchWrap())
        root.addView(heading, matchWrap())
        root.addView(intro, matchWrap())
        root.addView(timeText, matchWrap())
        root.addView(dateText, matchWrap())
        root.addView(dateCard, matchWrap().withMargins(bottom = 12.dp))
        root.addView(section, matchWrap())
        root.addView(batteryCard, matchWrap())
        root.addView(note, matchWrap())

        scroll.addView(root)
        setContentView(scroll)
    }

    private fun renderSnapshot(snapshot: GlanceSnapshot) {
        if (!::timeText.isInitialized) return
        timeText.text = snapshot.timeLabel
        dateText.text = snapshot.dateLabel
        val battery = snapshot.batteryPercent?.let { "$it%" } ?: "Unavailable"
        val state = when {
            snapshot.isCharging -> "Charging"
            snapshot.batteryPercent == 100 -> "Fully charged"
            snapshot.batteryPercent != null -> "On battery"
            else -> "Battery status unavailable"
        }
        batteryCard.bind("Battery · $battery", state)
    }

    private fun registerSystemReceiver() {
        if (receiverRegistered) return
        val filter = IntentFilter().apply {
            addAction(Intent.ACTION_TIME_TICK)
            addAction(Intent.ACTION_TIME_CHANGED)
            addAction(Intent.ACTION_TIMEZONE_CHANGED)
            addAction(Intent.ACTION_DATE_CHANGED)
            addAction(Intent.ACTION_BATTERY_CHANGED)
        }
        if (Build.VERSION.SDK_INT >= 33) {
            registerReceiver(systemChanges, filter, Context.RECEIVER_NOT_EXPORTED)
        } else {
            @Suppress("DEPRECATION")
            registerReceiver(systemChanges, filter)
        }
        receiverRegistered = true
    }

    private fun matchWrap() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT,
    )

    private fun LinearLayout.LayoutParams.withMargins(bottom: Int): LinearLayout.LayoutParams =
        apply { bottomMargin = bottom }

    private val Int.dp: Int
        get() = (this * resources.displayMetrics.density).toInt()
}

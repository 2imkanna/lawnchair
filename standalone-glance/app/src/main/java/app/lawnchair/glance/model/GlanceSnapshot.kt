package app.lawnchair.glance.model

data class GlanceSnapshot(
    val dateLabel: String,
    val timeLabel: String,
    val batteryPercent: Int?,
    val isCharging: Boolean,
) {
    companion object {
        fun empty() = GlanceSnapshot(
            dateLabel = "",
            timeLabel = "",
            batteryPercent = null,
            isCharging = false,
        )
    }
}

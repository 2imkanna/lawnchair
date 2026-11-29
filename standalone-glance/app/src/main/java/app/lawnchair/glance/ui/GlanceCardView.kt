package app.lawnchair.glance.ui

import android.content.Context
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView

class GlanceCardView(context: Context) : LinearLayout(context) {
    private val titleView = TextView(context)
    private val detailView = TextView(context)

    init {
        orientation = VERTICAL
        setPadding(20.dp, 18.dp, 20.dp, 18.dp)
        background = GradientDrawable().apply {
            setColor(0xFF202630.toInt())
            cornerRadius = 24.dp.toFloat()
            setStroke(1.dp, 0xFF394352.toInt())
        }

        titleView.apply {
            textSize = 18f
            setTextColor(0xFFF1F3F4.toInt())
            typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
        }
        detailView.apply {
            textSize = 14f
            setTextColor(0xFFB8C0CC.toInt())
            setPadding(0, 8.dp, 0, 0)
        }

        addView(titleView, LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT,
        ))
        addView(detailView, LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT,
        ))
    }

    fun bind(title: String, detail: String) {
        titleView.text = title
        detailView.text = detail
    }

    private val Int.dp: Int
        get() = (this * resources.displayMetrics.density).toInt()
}

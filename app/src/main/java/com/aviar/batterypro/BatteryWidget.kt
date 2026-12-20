package com.aviar.batterypro

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.graphics.Color
import android.os.BatteryManager
import android.widget.RemoteViews

class BatteryWidget : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        val intent = context.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        val level = intent?.let {
            val l = it.getIntExtra(BatteryManager.EXTRA_LEVEL, -1)
            val s = it.getIntExtra(BatteryManager.EXTRA_SCALE, 100)
            if (s > 0) l * 100 / s else -1
        } ?: -1

        val color = when {
            level <= 20 -> Color.parseColor("#ff4b2b")
            level <= 50 -> Color.parseColor("#f9d423")
            else -> Color.parseColor("#00ff88")
        }

        for (id in ids) {
            val views = RemoteViews(context.packageName, R.layout.battery_widget)
            views.setTextViewText(R.id.widget_text, "$level%")
            views.setTextColor(R.id.widget_text, color)
            manager.updateAppWidget(id, views)
        }
    }
}

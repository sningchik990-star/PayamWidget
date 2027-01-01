
package com.hamrahkar.payamwidget

import android.appwidget.AppWidgetProvider
import android.appwidget.AppWidgetManager
import android.content.Context
import android.widget.RemoteViews

class PayamWidgetProvider : AppWidgetProvider() {

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        for (widgetId in appWidgetIds) {

            val views = RemoteViews(
                context.packageName,
                R.layout.payam_widget
            )

            views.setTextViewText(
                R.id.messageCount,
                "۳"
            )

            appWidgetManager.updateAppWidget(
                widgetId,
                views
            )
        }
    }
}

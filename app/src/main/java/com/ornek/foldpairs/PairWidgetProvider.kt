package com.ornek.foldpairs

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews

class PairWidgetProvider : AppWidgetProvider() {

    override fun onUpdate(ctx: Context, mgr: AppWidgetManager, ids: IntArray) {
        for (widgetId in ids) {
            val views = RemoteViews(ctx.packageName, R.layout.widget_pairs)

            PAIRS.forEachIndexed { i, (appA, appB) ->
                val intent = Intent(ctx, SplitLauncherActivity::class.java).apply {
                    putExtra("a", appA)
                    putExtra("b", appB)
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_NO_ANIMATION)
                }
                val pi = PendingIntent.getActivity(
                    ctx, i, intent,
                    PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
                )
                views.setOnClickPendingIntent(TILE_IDS[i], pi)
            }
            mgr.updateAppWidget(widgetId, views)
        }
    }

    companion object {
        val PAIRS = listOf(
            "com.google.android.youtube" to "com.whatsapp",
            "com.google.android.gm" to "com.samsung.android.calendar",
            "com.google.android.apps.maps" to "com.spotify.music",
            "com.samsung.android.app.notes" to "com.android.chrome"
        )
        val TILE_IDS = intArrayOf(R.id.tile1, R.id.tile2, R.id.tile3, R.id.tile4)
    }
}

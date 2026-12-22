
package com.schoolglass;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.widget.RemoteViews;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class SchoolWidget extends AppWidgetProvider {

    @Override
    public void onUpdate(
        Context context,
        AppWidgetManager manager,
        int[] appWidgetIds
    ) {
        for (int id : appWidgetIds) {
            updateWidget(context, manager, id);
        }
    }

    private void updateWidget(
        Context context,
        AppWidgetManager manager,
        int id
    ) {
        RemoteViews views = new RemoteViews(
            context.getPackageName(),
            R.layout.school_widget
        );

        Date now = new Date();

        String time = new SimpleDateFormat(
            "HH:mm", Locale.getDefault()
        ).format(now);

        String date = new SimpleDateFormat(
            "EEEE, d MMMM", Locale.getDefault()
        ).format(now);

        views.setTextViewText(R.id.clock, time);
        views.setTextViewText(R.id.date, date);

        manager.updateAppWidget(id, views);
    }
}


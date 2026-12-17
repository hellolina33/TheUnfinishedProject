package app.safa.unfinished;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;

/** Home screen widget: the next prayer and its time. Updated by the alarms, no polling. */
public class PrayerWidget extends AppWidgetProvider {
  @Override
  public void onUpdate(Context c, AppWidgetManager m, int[] ids) { draw(c, m, ids); Scheduler.planNext(c); }

  static void refreshAll(Context c) {
    AppWidgetManager m = AppWidgetManager.getInstance(c);
    int[] ids = m.getAppWidgetIds(new ComponentName(c, PrayerWidget.class));
    if (ids.length > 0) draw(c, m, ids);
  }

  private static void draw(Context c, AppWidgetManager m, int[] ids) {
    Plan p = Plan.load(c);
    RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.widget_prayer);
    int i = p == null ? -1 : p.nextAfter(System.currentTimeMillis());
    if (i < 0) {
      v.setTextViewText(R.id.w_label, "safa.");
      v.setTextViewText(R.id.w_name, p == null ? "safa." : "—");
      v.setTextViewText(R.id.w_time, "");
      v.setTextViewText(R.id.w_city, p == null ? c.getString(R.string.widget_setup) : p.str("stale", "Open safa. to update prayer times."));
    } else {
      v.setTextViewText(R.id.w_label, p.str("next", "Next prayer"));
      v.setTextViewText(R.id.w_name, p.names[p.idx[i]]);
      v.setTextViewText(R.id.w_time, AlarmReceiver.time(p, p.at[i], c));
      v.setTextViewText(R.id.w_city, p.city);
    }
    Intent it = new Intent(c, SafaLauncher.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
    v.setOnClickPendingIntent(R.id.w_root, PendingIntent.getActivity(c, 4, it, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE));
    m.updateAppWidget(ids, v);
  }
}

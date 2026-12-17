package app.safa.unfinished;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

/** One alarm at a time: the next prayer reminder. A second, inexact one refreshes the widget. */
final class Scheduler {
  static final String ACTION_PRAYER = "app.safa.unfinished.PRAYER", ACTION_WIDGET = "app.safa.unfinished.WIDGET";

  static void planNext(Context c) {
    AlarmManager am = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
    Plan p = Plan.load(c);
    PendingIntent prayer = pi(c, ACTION_PRAYER, 1, -1), widget = pi(c, ACTION_WIDGET, 2, -1);
    am.cancel(prayer); am.cancel(widget);
    if (p == null) return;
    long now = System.currentTimeMillis();

    // Widget: refresh just after the next prayer time.
    int w = p.nextAfter(now);
    if (w >= 0) am.set(AlarmManager.RTC, p.at[w] + 30000, widget);

    if (!p.on) return;
    long lead = p.before * 60000L;
    for (int i = 0; i < p.at.length; i++) {
      if (p.modes[p.idx[i]] == 0) continue;
      long when = p.at[i] - lead;
      if (when <= now + 1000) continue;
      PendingIntent x = pi(c, ACTION_PRAYER, 1, i);
      if (Build.VERSION.SDK_INT >= 31 && !am.canScheduleExactAlarms()) am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, when, x);
      else am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, when, x);
      return;
    }
  }

  static PendingIntent pi(Context c, String action, int code, int i) {
    Intent it = new Intent(c, AlarmReceiver.class).setAction(action).putExtra("i", i);
    return PendingIntent.getBroadcast(c, code, it, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
  }
}

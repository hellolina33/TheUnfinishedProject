package app.safa.unfinished;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.media.AudioAttributes;
import android.media.RingtoneManager;
import android.os.Build;
import java.text.DateFormat;
import java.util.Date;
import java.util.TimeZone;

/** Shows the prayer reminder, then plans the next one. Also handles boot, clock and time zone changes. */
public class AlarmReceiver extends BroadcastReceiver {
  static final String CH_SOUND = "prayer_sound", CH_VIBRATE = "prayer_vibrate", CH_INFO = "updates";

  @Override
  public void onReceive(Context c, Intent in) {
    String a = in.getAction() == null ? "" : in.getAction();
    if (Scheduler.ACTION_PRAYER.equals(a)) notifyPrayer(c, in.getIntExtra("i", -1));
    Scheduler.planNext(c);
    PrayerWidget.refreshAll(c);
    staleCheck(c);
  }

  static String time(Plan p, long ms, Context c) {
    DateFormat f = android.text.format.DateFormat.getTimeFormat(c);
    if (p.tz != null && !p.tz.isEmpty()) f.setTimeZone(TimeZone.getTimeZone(p.tz));
    return f.format(new Date(ms));
  }

  private static void channels(Context c, Plan p) {
    if (Build.VERSION.SDK_INT < 26) return;
    NotificationManager nm = c.getSystemService(NotificationManager.class);
    NotificationChannel s = new NotificationChannel(CH_SOUND, p.str("ch1", "Prayer times (sound)"), NotificationManager.IMPORTANCE_HIGH);
    s.setSound(RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION), new AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_NOTIFICATION).build());
    s.enableVibration(true); s.setLightColor(Color.rgb(232, 93, 42));
    NotificationChannel v = new NotificationChannel(CH_VIBRATE, p.str("ch2", "Prayer times (vibration only)"), NotificationManager.IMPORTANCE_HIGH);
    v.setSound(null, null); v.enableVibration(true); v.setVibrationPattern(new long[] { 0, 300, 200, 300 });
    NotificationChannel i = new NotificationChannel(CH_INFO, p.str("ch3", "Reminders to update"), NotificationManager.IMPORTANCE_LOW);
    nm.createNotificationChannel(s); nm.createNotificationChannel(v); nm.createNotificationChannel(i);
  }

  private static PendingIntent open(Context c) {
    Intent it = new Intent(c, SafaLauncher.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
    return PendingIntent.getActivity(c, 3, it, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
  }

  private static void notifyPrayer(Context c, int i) {
    Plan p = Plan.load(c);
    if (p == null || !p.on || i < 0 || i >= p.at.length) return;
    int k = p.idx[i], mode = p.modes[k];
    if (mode == 0) return;
    // Late by more than 20 minutes (phone was off): skip rather than ring at the wrong time.
    if (System.currentTimeMillis() - (p.at[i] - p.before * 60000L) > 20 * 60000L) return;
    channels(c, p);
    String name = p.names[k];
    String title = p.before > 0 ? p.str("soon", "{p} in {n} min").replace("{p}", name).replace("{n}", String.valueOf(p.before)) : p.str("now", "Time for {p}").replace("{p}", name);
    String text = name + " · " + time(p, p.at[i], c) + (p.city.isEmpty() ? "" : " · " + p.city);
    Notification.Builder b = Build.VERSION.SDK_INT >= 26 ? new Notification.Builder(c, mode == 2 ? CH_VIBRATE : CH_SOUND) : new Notification.Builder(c);
    b.setSmallIcon(R.drawable.ic_stat_safa).setContentTitle(title).setContentText(text).setAutoCancel(true)
        .setContentIntent(open(c)).setCategory(Notification.CATEGORY_REMINDER).setColor(Color.rgb(232, 93, 42))
        .setWhen(p.at[i]).setShowWhen(true);
    if (Build.VERSION.SDK_INT < 26) b.setDefaults(mode == 2 ? Notification.DEFAULT_VIBRATE : Notification.DEFAULT_ALL).setPriority(Notification.PRIORITY_HIGH);
    try { c.getSystemService(NotificationManager.class).notify(100 + k, b.build()); } catch (SecurityException ex) { /* permission refused */ }
  }

  /** Less than 3 days left in the plan: one quiet notice a day asking to open safa. */
  private static void staleCheck(Context c) {
    Plan p = Plan.load(c);
    if (p == null || !p.on || p.at.length == 0) return;
    long left = p.at[p.at.length - 1] - System.currentTimeMillis();
    if (left > 3 * 86400000L) return;
    android.content.SharedPreferences sp = c.getSharedPreferences(Plan.PREFS, Context.MODE_PRIVATE);
    long last = sp.getLong("staleAt", 0);
    if (System.currentTimeMillis() - last < 86400000L) return;
    sp.edit().putLong("staleAt", System.currentTimeMillis()).apply();
    channels(c, p);
    Notification.Builder b = Build.VERSION.SDK_INT >= 26 ? new Notification.Builder(c, CH_INFO) : new Notification.Builder(c);
    b.setSmallIcon(R.drawable.ic_stat_safa).setContentTitle("safa.").setContentText(p.str("stale", "Open safa. to update prayer times.")).setAutoCancel(true).setContentIntent(open(c));
    try { c.getSystemService(NotificationManager.class).notify(99, b.build()); } catch (SecurityException ex) { /* refused */ }
  }
}

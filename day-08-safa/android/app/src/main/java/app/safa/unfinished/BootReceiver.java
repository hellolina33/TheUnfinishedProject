package app.safa.unfinished;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/** After a reboot, an app update, or a clock or time zone change: plan the next alarm again. */
public class BootReceiver extends BroadcastReceiver {
  @Override
  public void onReceive(Context c, Intent in) {
    Scheduler.planNext(c);
    PrayerWidget.refreshAll(c);
  }
}

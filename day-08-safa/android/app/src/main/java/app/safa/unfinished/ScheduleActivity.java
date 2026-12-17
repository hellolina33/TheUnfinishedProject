package app.safa.unfinished;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import android.widget.Toast;
import java.nio.charset.StandardCharsets;

/** Receives safa://schedule?d=... from the web app, stores the plan, plans the next alarm, then closes. */
public class ScheduleActivity extends Activity {
  private static final int REQ = 7;

  @Override
  protected void onCreate(Bundle b) {
    super.onCreate(b);
    Uri u = getIntent() != null ? getIntent().getData() : null;
    String d = u != null ? u.getQueryParameter("d") : null;
    if (d == null) { finish(); return; }
    try {
      String json = new String(Base64.decode(d, Base64.URL_SAFE | Base64.NO_WRAP | Base64.NO_PADDING), StandardCharsets.UTF_8);
      Plan.save(this, json);
    } catch (Exception ex) {
      Toast.makeText(this, "safa.: plan not readable", Toast.LENGTH_SHORT).show();
      finish(); return;
    }
    Plan p = Plan.load(this);
    if (p != null && p.on && Build.VERSION.SDK_INT >= 33
        && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
      requestPermissions(new String[] { Manifest.permission.POST_NOTIFICATIONS }, REQ);
      return;
    }
    done();
  }

  @Override
  public void onRequestPermissionsResult(int code, String[] perms, int[] res) { done(); }

  private void done() {
    Scheduler.planNext(this);
    PrayerWidget.refreshAll(this);
    Plan p = Plan.load(this);
    if (p != null) Toast.makeText(this, p.on ? p.str("saved", "safa.: prayer reminders on") : p.str("savedOff", "safa.: prayer reminders off"), Toast.LENGTH_SHORT).show();
    finish();
    // Back to the app the user came from (the web app), without a new screen.
    overridePendingTransition(0, 0);
  }
}

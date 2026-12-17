package app.safa.unfinished;

import android.net.Uri;
import com.google.androidbrowserhelper.trusted.LauncherActivity;

/** Opens the web app and tells it this is the APK, and until when prayer alarms are planned. */
public class SafaLauncher extends LauncherActivity {
  @Override
  protected Uri getLaunchingUrl() {
    Uri u = super.getLaunchingUrl();
    long until = Plan.lastEventMs(this);
    String frag = u.getEncodedFragment();
    Uri.Builder b = u.buildUpon().fragment(null)
        .appendQueryParameter("apk", "1")
        .appendQueryParameter("av", String.valueOf(BuildConfig.VERSION_CODE))
        .appendQueryParameter("until", String.valueOf(until))
        .appendQueryParameter("tk", Plan.token(this));
    if (frag != null) b.encodedFragment(frag);
    return b.build();
  }
}

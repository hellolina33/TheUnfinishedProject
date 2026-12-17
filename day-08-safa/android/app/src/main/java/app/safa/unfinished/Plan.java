package app.safa.unfinished;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;

/** The 30-day prayer plan the web app hands over: instants, names, modes and strings. */
final class Plan {
  static final String PREFS = "safa", KEY = "plan";
  final boolean on;
  final String tz, city;
  final int before;
  final String[] names = new String[5];
  final int[] modes = new int[5]; // 0 off, 1 sound, 2 vibration
  final long[] at;                // ms
  final int[] idx;                // 0..4
  final JSONObject s;

  private Plan(JSONObject o) throws Exception {
    on = o.optInt("on", 0) == 1;
    tz = o.optString("tz", null);
    city = o.optString("city", "");
    before = Math.max(0, Math.min(60, o.optInt("b", 0)));
    JSONArray n = o.getJSONArray("n"), m = o.getJSONArray("m"), e = o.getJSONArray("e");
    for (int i = 0; i < 5; i++) { names[i] = n.optString(i, ""); modes[i] = m.optInt(i, 1); }
    at = new long[e.length()]; idx = new int[e.length()];
    for (int i = 0; i < e.length(); i++) { JSONArray x = e.getJSONArray(i); at[i] = x.getLong(0) * 60000L; idx[i] = x.getInt(1); }
    s = o.optJSONObject("s") != null ? o.getJSONObject("s") : new JSONObject();
  }

  String str(String k, String fallback) { return s.optString(k, fallback); }

  /** A random secret shared only with the web app (through the launch URL), so no other site can change the plan. */
  static String token(Context c) {
    SharedPreferences p = c.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    String t = p.getString("tk", null);
    if (t == null) {
      byte[] b = new byte[16]; new java.security.SecureRandom().nextBytes(b);
      StringBuilder sb = new StringBuilder(); for (byte x : b) sb.append(String.format("%02x", x));
      t = sb.toString(); p.edit().putString("tk", t).apply();
    }
    return t;
  }

  static void save(Context c, String json) throws Exception {
    JSONObject o = new JSONObject(json);
    if (!token(c).equals(o.optString("tk", ""))) throw new SecurityException("token");
    new Plan(o); // validate first
    c.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putString(KEY, json).apply();
  }

  static Plan load(Context c) {
    SharedPreferences p = c.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    String j = p.getString(KEY, null);
    if (j == null) return null;
    try { return new Plan(new JSONObject(j)); } catch (Exception ex) { return null; }
  }

  static long lastEventMs(Context c) {
    Plan p = load(c);
    return p == null || p.at.length == 0 ? 0 : p.at[p.at.length - 1];
  }

  /** Index of the first prayer at or after t, or -1. */
  int nextAfter(long t) {
    for (int i = 0; i < at.length; i++) if (at[i] >= t) return i;
    return -1;
  }
}

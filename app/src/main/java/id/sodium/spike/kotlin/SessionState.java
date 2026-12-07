// BUKAN hasil decompile — file baru, ditulis untuk perbaikan audit.
// FIX S5: state sesi minimal yang bertahan bila proses dibunuh OS
// (layanan aktif, URL terakhir per layanan, layar yang sedang dibuka).
// Yang disimpan di sini HANYA state sesi: daftar layanan, pin, dan
// posisi tombol sudah tersimpan di jalurnya masing-masing, dan state
// WebView penuh (scroll/riwayat/form) sengaja TIDAK disimpan.

package id.sodium.spike.kotlin;

import android.content.Context;
import android.net.Uri;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

public final class SessionState {
    // FIX S2: PREFS_NAME (plaintext "sodium_kotlin_spike") dihapus — semua
    // akses pref lewat SecurePrefs.get() (EncryptedSharedPreferences).
    private static final String KEY_SESSION_SCREEN = "session_screen";
    private static final String KEY_SESSION_URLS = "session_urls";

    private SessionState() {
    }

    /** Nama layar untuk disimpan (dipakai saveScreen). */
    public static String screenName(Screen screen) {
        if (screen instanceof Screen.Add) {
            return "Add";
        }
        if (screen instanceof Screen.Manage) {
            return "Manage";
        }
        if (screen instanceof Screen.Diagnostics) {
            return "Diagnostics";
        }
        if (screen instanceof Screen.Settings) {
            return "Settings";
        }
        return "Main";
    }

    public static void saveScreen(Context context, Screen screen) {
        SecurePrefs.get(context).edit().putString(KEY_SESSION_SCREEN, screenName(screen)).apply();
    }

    /** Layar terakhir yang tersimpan; Main bila belum ada / tidak dikenal. */
    public static Screen restoreScreen(Context context) {
        String name = SecurePrefs.get(context).getString(KEY_SESSION_SCREEN, null);
        if ("Add".equals(name)) {
            return Screen.Add.INSTANCE;
        }
        if ("Manage".equals(name)) {
            return Screen.Manage.INSTANCE;
        }
        if ("Diagnostics".equals(name)) {
            return Screen.Diagnostics.INSTANCE;
        }
        if ("Settings".equals(name)) {
            return Screen.Settings.INSTANCE;
        }
        return Screen.Main.INSTANCE;
    }

    /** Simpan URL terakhir tiap layanan (id -> url) sebagai satu JSON. */
    public static void saveSessionUrls(Context context, Map<String, String> urls) {
        JSONObject obj = new JSONObject();
        try {
            for (Map.Entry<String, String> e : urls.entrySet()) {
                obj.put(e.getKey(), e.getValue());
            }
        } catch (Exception unused) {
            // Gagal membangun JSON sesi: jangan tulis apa-apa — sesi lama
            // (bila ada) tetap dipakai, bukan ditimpa sampah.
            return;
        }
        SecurePrefs.get(context).edit().putString(KEY_SESSION_URLS, obj.toString()).apply();
    }

    /** Muat URL terakhir tiap layanan; map kosong bila belum ada / rusak. */
    public static Map<String, String> loadSessionUrls(Context context) {
        Map<String, String> out = new LinkedHashMap<>();
        String raw = SecurePrefs.get(context).getString(KEY_SESSION_URLS, null);
        if (raw == null) {
            return out;
        }
        try {
            JSONObject obj = new JSONObject(raw);
            Iterator<String> keys = obj.keys();
            while (keys.hasNext()) {
                String key = keys.next();
                String url = obj.optString(key, null);
                if (url != null) {
                    out.put(key, url);
                }
            }
        } catch (Exception unused) {
            // JSON sesi rusak: kembalikan map kosong — layanan tetap
            // dibuka dari URL awalnya, bukan crash.
            out.clear();
        }
        return out;
    }

    /** True bila kedua URL punya host yang sama — dipakai untuk
     * memutuskan apakah URL sesi tersimpan boleh dipakai sebagai URL
     * awal (lihat WebViewPoolManager.show). Host berbeda (mis. URL
     * layanan diubah di Kelola) berarti URL sesi sudah kedaluwarsa dan
     * URL awal layanan yang dipakai. */
    public static boolean sameHost(String a, String b) {
        if (a == null || b == null) {
            return false;
        }
        String hostA = Uri.parse(a).getHost();
        String hostB = Uri.parse(b).getHost();
        return hostA != null && hostA.equals(hostB);
    }
}

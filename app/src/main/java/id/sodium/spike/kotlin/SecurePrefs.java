// FIX S2: semua data persisten (daftar layanan, pengaturan tombol, state
// sesi) dulu tersimpan plaintext di SharedPreferences "sodium_kotlin_spike".
// File ini adalah satu-satunya pintu masuk ke SharedPreferences aplikasi:
// ia mengembalikan EncryptedSharedPreferences (androidx.security,
// AES256_SIV untuk nama key + AES256_GCM untuk nilai, kunci MasterKey
// AES256_GCM di AndroidKeyStore) dan memigrasikan isi plaintext lama ke
// dalamnya satu kali, lalu menghapus file plaintext.
//
// BATAS YANG DIKETAHUI (didokumentasikan, bukan disembunyikan):
// - Cookie/storage WebView TIDAK bisa dienkripsi dari sisi aplikasi —
//   cookie tetap mengikuti keamanan sandbox Android + aturan backup S1
//   (app_webview/ dikecualikan dari backup).
// - Kunci MasterKey hidup di AndroidKeyStore dan TIDAK ikut backup. Bila
//   file pref terenkripsi dipulihkan ke perangkat lain (atau setelah
//   install ulang), isinya tidak bisa didekripsi: get() mendeteksi itu,
//   menghapus file yang tidak bisa dipakai, dan mulai dari pref kosong
//   (bukan crash). Karena itu file pref terenkripsi juga dikecualikan
//   dari backup (lihat backup_rules.xml) — tidak ada harapan palsu.
// - Bila Keystore sama sekali tidak bisa dipakai (perangkat rusak /
//   terkunci), get() jatuh kembali ke plaintext dengan log keras (Log.e)
//   agar aplikasi tetap jalan — ini jalan terakhir, bukan perilaku normal.

package id.sodium.spike.kotlin;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;
import java.io.File;
import java.util.Map;

public final class SecurePrefs {
    private static final String TAG = "SecurePrefs";

    /** Nama file plaintext lama (pra-S2). Dipakai hanya untuk migrasi. */
    public static final String PLAIN_PREFS_NAME = "sodium_kotlin_spike";
    /** Nama file pref terenkripsi (S2). */
    public static final String ENCRYPTED_PREFS_NAME = "sodium_kotlin_spike_encrypted";
    /** Penanda di DALAM pref terenkripsi bahwa migrasi sudah selesai. */
    private static final String KEY_MIGRATED = "secure_prefs_migrated_v1";

    private SecurePrefs() {
    }

    /** Mengembalikan SharedPreferences terenkripsi aplikasi. */
    public static SharedPreferences get(Context context) {
        try {
            return createEncrypted(context);
        } catch (Exception e) {
            // File terenkripsi tidak bisa didekripsi (kunci lama hilang
            // setelah restore/install ulang) atau Keystore bermasalah:
            // hapus file yang tidak bisa dipakai lalu coba sekali lagi
            // dari kosong. Jangan biarkan aplikasi crash di onCreate.
            Log.e(TAG, "Pref terenkripsi tidak bisa dibuka — dihapus dan dibuat ulang dari kosong", e);
            deleteEncryptedFile(context);
            try {
                return createEncrypted(context);
            } catch (Exception e2) {
                // Jalan terakhir: plaintext + log keras. Lebih baik
                // aplikasi jalan tanpa enkripsi daripada crash total.
                Log.e(TAG, "Enkripsi tidak bisa dipakai sama sekali — jatuh ke plaintext", e2);
                return context.getSharedPreferences(PLAIN_PREFS_NAME, Context.MODE_PRIVATE);
            }
        }
    }

    private static SharedPreferences createEncrypted(Context context) throws Exception {
        MasterKey masterKey = new MasterKey.Builder(context)
                .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
                .build();
        SharedPreferences prefs = EncryptedSharedPreferences.create(
                context,
                ENCRYPTED_PREFS_NAME,
                masterKey,
                EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
        // Probe: baca sekali untuk memastikan isi file memang bisa
        // didekripsi dengan kunci saat ini. Tanpa probe, kegagalan baru
        // muncul belakangan di getString() pemanggil dan lebih sulit dilacak.
        prefs.getAll();
        return prefs;
    }

    private static void deleteEncryptedFile(Context context) {
        try {
            context.deleteSharedPreferences(ENCRYPTED_PREFS_NAME);
        } catch (Exception ignored) {
            // deleteSharedPreferences gagal (mis. file tidak ada) — abaikan.
        }
        // Hapus juga file .bak bila ada (penghapusan manual, best-effort).
        try {
            File prefsDir = new File(context.getFilesDir().getParentFile(), "shared_prefs");
            new File(prefsDir, ENCRYPTED_PREFS_NAME + ".xml").delete();
            new File(prefsDir, ENCRYPTED_PREFS_NAME + ".xml.bak").delete();
        } catch (Exception ignored) {
        }
    }

    /** Menyalin isi plaintext lama ke pref terenkripsi (sekali saja),
     * lalu menghapus file plaintext. Aman dipanggil tiap start: tidak
     * melakukan apa pun bila tidak ada yang perlu dimigrasi, dan tidak
     * menghapus plaintext bila penyalinan gagal. */
    public static void migrateIfNeeded(Context context) {
        SharedPreferences plain = context.getSharedPreferences(PLAIN_PREFS_NAME, Context.MODE_PRIVATE);
        Map<String, ?> all = plain.getAll();
        if (all.isEmpty()) {
            return;
        }
        SharedPreferences encrypted = get(context);
        if (!(encrypted instanceof EncryptedSharedPreferences)) {
            // get() jatuh ke plaintext (enkripsi tidak bisa dipakai) —
            // JANGAN salin lalu hapus: itu sama saja menghapus data pengguna.
            Log.w(TAG, "Migrasi dilewati: pref terenkripsi tidak tersedia, plaintext dipertahankan");
            return;
        }
        if (encrypted.contains(KEY_MIGRATED)) {
            return;
        }
        SharedPreferences.Editor editor = encrypted.edit();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                editor.putString(key, (String) value);
            } else if (value instanceof Integer) {
                editor.putInt(key, (Integer) value);
            } else if (value instanceof Long) {
                editor.putLong(key, (Long) value);
            } else if (value instanceof Float) {
                editor.putFloat(key, (Float) value);
            } else if (value instanceof Boolean) {
                editor.putBoolean(key, (Boolean) value);
            } else if (value instanceof java.util.Set) {
                @SuppressWarnings("unchecked")
                java.util.Set<String> set = (java.util.Set<String>) value;
                editor.putStringSet(key, set);
            } else {
                Log.w(TAG, "Migrasi: kunci '" + key + "' bertipe tak dikenal, dilewati");
            }
        }
        editor.putBoolean(KEY_MIGRATED, true);
        if (!editor.commit()) {
            // Penyalinan gagal — JANGAN hapus plaintext.
            Log.e(TAG, "Migrasi pref ke enkripsi gagal (commit false) — plaintext dipertahankan");
            return;
        }
        // Baru hapus plaintext setelah salinan terenkripsi dipastikan tersimpan.
        context.deleteSharedPreferences(PLAIN_PREFS_NAME);
        Log.i(TAG, "Migrasi pref plaintext -> terenkripsi selesai (" + all.size() + " kunci)");
    }
}

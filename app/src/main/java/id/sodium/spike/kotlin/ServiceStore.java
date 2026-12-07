// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import android.content.SharedPreferences;
import androidx.autofill.HintConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Services.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\nJ\u001c\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lid/sodium/spike/kotlin/ServiceStore;", "", "<init>", "()V", "KEY_SERVICES", "", "load", "", "Lid/sodium/spike/kotlin/ServiceDef;", "prefs", "Landroid/content/SharedPreferences;", "save", "", "list", "legacyDefaults", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ServiceStore {
    public static final int $stable = 0;
    public static final ServiceStore INSTANCE = new ServiceStore();
    private static final String KEY_SERVICES = "user_services_v1";

    private ServiceStore() {
    }

    // FIX K1: kunci cadangan — salinan JSON terakhir yang masih valid.
    // Ditulis oleh save() SEBELUM menimpa KEY_SERVICES, dalam satu edit
    // yang sama; dibaca oleh load() bila data utama rusak.
    private static final String KEY_SERVICES_BACKUP = "user_services_v1_backup";

    /** Hasil load() yang membedakan tiga keadaan — FIX K1.
     * Dulu load() mengembalikan null untuk "belum ada data" MAUPUN "data
     * rusak", sehingga onCreate menimpa data rusak dengan default. */
    public static final class LoadResult {
        public enum Status {
            /** Data terbaca (penuh, atau parsial — lihat skippedEntries). */
            OK,
            /** Key belum ada: instalasi baru, belum pernah menyimpan. */
            NO_DATA,
            /** Key ada tapi tidak bisa dipakai, dan tidak ada cadangan valid. */
            CORRUPT
        }

        public final Status status;
        /** Daftar layanan; tidak pernah null (kosong bila CORRUPT/NO_DATA). */
        public final List<ServiceDef> services;
        /** Jumlah entri rusak yang dilewati saat parse parsial. */
        public final int skippedEntries;
        /** Jumlah entri yang ID-nya bentrok dan diberi ID baru (FIX S3). */
        public final int renamedEntries;
        /** Jumlah Halaman Uji (uji-a/uji-b) yang dibuang saat load (FIX R8). */
        public final int removedTestPages;
        /** True bila services berasal dari cadangan, bukan data utama. */
        public final boolean restoredFromBackup;

        private LoadResult(Status status, List<ServiceDef> services, int skippedEntries, int renamedEntries, boolean restoredFromBackup, int removedTestPages) {
            this.status = status;
            this.services = services;
            this.skippedEntries = skippedEntries;
            this.renamedEntries = renamedEntries;
            this.restoredFromBackup = restoredFromBackup;
            this.removedTestPages = removedTestPages;
        }

        static LoadResult ok(List<ServiceDef> services, int skippedEntries, boolean restoredFromBackup) {
            return new LoadResult(Status.OK, services, skippedEntries, 0, restoredFromBackup, 0);
        }

        static LoadResult ok(List<ServiceDef> services, int skippedEntries, boolean restoredFromBackup, int renamedEntries) {
            return new LoadResult(Status.OK, services, skippedEntries, renamedEntries, restoredFromBackup, 0);
        }

        static LoadResult ok(List<ServiceDef> services, int skippedEntries, boolean restoredFromBackup, int renamedEntries, int removedTestPages) {
            return new LoadResult(Status.OK, services, skippedEntries, renamedEntries, restoredFromBackup, removedTestPages);
        }

        static LoadResult noData() {
            return new LoadResult(Status.NO_DATA, CollectionsKt.emptyList(), 0, 0, false, 0);
        }

        static LoadResult corrupt() {
            return new LoadResult(Status.CORRUPT, CollectionsKt.emptyList(), 0, 0, false, 0);
        }
    }

    /** Hasil parse satu string JSON: daftar + jumlah entri yang dilewati
     * + jumlah entri yang ID-nya bentrok dan diberi ID baru (FIX S3)
     * + jumlah Halaman Uji yang dibuang (FIX R8). */
    private static final class ParseOutcome {
        final boolean ok;
        final List<ServiceDef> services;
        final int skipped;
        final int renamed;
        final int removedTestPages;

        ParseOutcome(boolean ok, List<ServiceDef> services, int skipped, int renamed, int removedTestPages) {
            this.ok = ok;
            this.services = services;
            this.skipped = skipped;
            this.renamed = renamed;
            this.removedTestPages = removedTestPages;
        }
    }

    public final LoadResult load(SharedPreferences prefs) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        String raw = prefs.getString(KEY_SERVICES, null);
        if (raw == null) {
            return LoadResult.noData();
        }
        ParseOutcome main = parseServices(raw);
        if (main.ok && (!main.services.isEmpty() || main.skipped == 0)) {
            // Data utama bisa dipakai: penuh, atau parsial (entri rusak
            // dilewati, yang valid dipertahankan). "[]" yang sah — pengguna
            // yang menghapus semua layanan — juga lolos di sini.
            return LoadResult.ok(main.services, main.skipped, false, main.renamed, main.removedTestPages);
        }
        // Data utama rusak (bukan array JSON, atau semua entrinya rusak):
        // coba cadangan terakhir yang valid. Byte utama TIDAK disentuh —
        // pemulihan tidak pernah menimpa prefs di sini.
        String backupRaw = prefs.getString(KEY_SERVICES_BACKUP, null);
        if (backupRaw != null) {
            ParseOutcome backup = parseServices(backupRaw);
            if (backup.ok && !backup.services.isEmpty()) {
                return LoadResult.ok(backup.services, 0, true, backup.renamed, backup.removedTestPages);
            }
        }
        return LoadResult.corrupt();
    }

    // FIX K1: parse per-entri — satu entri rusak tidak lagi menggugurkan
    // seluruh daftar. Dulu getString("id"/"name"/"url") yang melempar di
    // luar try/catch dalam membuat load() mengembalikan null.
    // Ambiguitas JADX di kode lama ("Multi-variable type inference
    // failed", struktur list/list2 yang mengembalikan null) tidak bisa
    // dipulihkan ke niat Kotlin aslinya; yang dipertahankan adalah
    // perilaku yang bisa dibuktikan dari file ini: field wajib id/name/url
    // harus ada, field lain toleran via opt*.
    private static ParseOutcome parseServices(String raw) {
        ArrayList<ServiceDef> services = new ArrayList<>();
        Set<String> seenIds = new HashSet<>();
        int skipped = 0;
        int renamed = 0;
        int removedTestPages = 0;
        try {
            JSONArray array = new JSONArray(raw);
            for (int i = 0; i < array.length(); i++) {
                try {
                    JSONObject obj = array.getJSONObject(i);
                    String id = obj.getString("id");
                    Intrinsics.checkNotNullExpressionValue(id, "getString(...)");
                    String name = obj.getString(HintConstants.AUTOFILL_HINT_NAME);
                    Intrinsics.checkNotNullExpressionValue(name, "getString(...)");
                    String shortName = obj.optString("shortName", name);
                    Intrinsics.checkNotNullExpressionValue(shortName, "optString(...)");
                    String accountLabel = obj.optString("accountLabel", "Utama");
                    Intrinsics.checkNotNullExpressionValue(accountLabel, "optString(...)");
                    String url = obj.getString("url");
                    Intrinsics.checkNotNullExpressionValue(url, "getString(...)");
                    boolean desktopUa = obj.optBoolean("desktopUa", false);
                    String monogram = obj.optString("monogram", "?");
                    Intrinsics.checkNotNullExpressionValue(monogram, "optString(...)");
                    long tileColor = obj.optLong("tileColor", 4292666866L);
                    String iconMode = obj.optString("iconMode", IconModes.LETTERS);
                    Intrinsics.checkNotNullExpressionValue(iconMode, "optString(...)");
                    String iconText = obj.optString("iconText", "");
                    Intrinsics.checkNotNullExpressionValue(iconText, "optString(...)");
                    String iconImage = obj.optString("iconImage", "");
                    if (iconImage.length() == 0) {
                        iconImage = null;
                    } else if (!ServiceIconStore.isSafeIconName(iconImage)) {
                        // FIX R3: nama file ikon tidak aman (traversal via
                        // prefs) — buang ikonnya, layanannya tetap dipertahankan.
                        iconImage = null;
                    }
                    ServiceDef def = new ServiceDef(id, name, shortName, accountLabel, url, desktopUa, monogram, tileColor, iconMode, iconText, iconImage, obj.optLong("iconColor", 4280097558L), RangesKt.coerceIn(obj.optInt("iconHue", 0), 0, 359), obj.optBoolean("enabled", true));
                    // FIX R8: Halaman Uji A/B dihapus atas keputusan pengguna —
                    // entri tersimpan dengan ID uji-a/uji-b dibuang saat load
                    // (bukan data pengguna). Dihitung supaya pengguna tahu.
                    if ("uji-a".equals(def.getId()) || "uji-b".equals(def.getId())) {
                        removedTestPages++;
                        continue;
                    }
                    // FIX S3: tegakkan ID unik saat load. Restore berisi ID
                    // ganda tidak boleh masuk katalog apa adanya — duplikat
                    // kedua dan seterusnya diberi ID baru (sufiks -2, -3,
                    // ...) supaya byId/edit/hapus selalu mengenai layanan
                    // yang dimaksud. ID pertama yang ditemui dipertahankan.
                    if (!seenIds.add(def.getId())) {
                        String newId = ServiceTemplates.INSTANCE.uniqueId(def.getId(), seenIds);
                        def = def.copy(newId, def.getName(), def.getShortName(), def.getAccountLabel(), def.getUrl(), def.getDesktopUa(), def.getMonogram(), def.getTileColor(), def.getIconMode(), def.getIconText(), def.getIconImage(), def.getIconColor(), def.getIconHue(), def.getEnabled());
                        seenIds.add(newId);
                        renamed++;
                    }
                    services.add(def);
                } catch (Throwable unused) {
                    // Satu entri rusak: lewati saja, jangan gugurkan daftar.
                    skipped++;
                }
            }
            return new ParseOutcome(true, services, skipped, renamed, removedTestPages);
        } catch (Throwable unused2) {
            // Bukan array JSON sama sekali (string terpotong, dsb).
            return new ParseOutcome(false, services, skipped, renamed, removedTestPages);
        }
    }

    /** True bila string masih berupa array JSON (dipakai save() untuk
     * memutuskan apakah isi lama layak dicadangkan). */
    private static boolean isValidServicesJson(String raw) {
        try {
            new JSONArray(raw);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final void save(SharedPreferences prefs, List<ServiceDef> list) throws JSONException {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(list, "list");
        writeServices(prefs, list, false);
    }

    /** FIX S4: seperti save(), tapi sinkron (commit) dan mengembalikan
     * false bila tulis gagal — dipakai untuk simpan kritis (mis. setelah
     * hapus layanan). apply() pada save() tidak memberi tahu bila tulis
     * gagal, sehingga kegagalan tidak bisa dideteksi pemanggil. */
    public final boolean saveSync(SharedPreferences prefs, List<ServiceDef> list) throws JSONException {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(list, "list");
        return writeServices(prefs, list, true);
    }

    /** Membangun JSON + menulis KEY_SERVICES beserta cadangan K1 dalam
     * satu edit. Bila sync, memakai commit() dan mengembalikan hasilnya;
     * bila tidak, memakai apply() dan selalu mengembalikan true. */
    private static boolean writeServices(SharedPreferences prefs, List<ServiceDef> list, boolean sync) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (ServiceDef serviceDef : list) {
            JSONObject jSONObjectPut = new JSONObject().put("id", serviceDef.getId()).put(HintConstants.AUTOFILL_HINT_NAME, serviceDef.getName()).put("shortName", serviceDef.getShortName()).put("accountLabel", serviceDef.getAccountLabel()).put("url", serviceDef.getUrl()).put("desktopUa", serviceDef.getDesktopUa()).put("monogram", serviceDef.getMonogram()).put("tileColor", serviceDef.getTileColor()).put("iconMode", serviceDef.getIconMode()).put("iconText", serviceDef.getIconText());
            String iconImage = serviceDef.getIconImage();
            if (iconImage == null) {
                iconImage = "";
            }
            jSONArray.put(jSONObjectPut.put("iconImage", iconImage).put("iconColor", serviceDef.getIconColor()).put("iconHue", RangesKt.coerceIn(serviceDef.getIconHue(), 0, 359)).put("enabled", serviceDef.getEnabled()));
        }
        String newRaw = jSONArray.toString();
        // FIX K1: cadangkan isi lama yang masih valid SEBELUM menimpa,
        // dalam SATU edit yang sama dengan tulis utama — apply()/commit()
        // menulis ulang file XML prefs secara atomik (tulis + rename), jadi
        // tidak ada jendela di mana cadangan sudah baru tapi data utama
        // masih lama, atau sebaliknya. Isi lama yang sudah rusak total tidak
        // dicadangkan, supaya tidak menimpa cadangan bagus dengan sampah.
        SharedPreferences.Editor editor = prefs.edit();
        String oldRaw = prefs.getString(KEY_SERVICES, null);
        if (oldRaw != null && isValidServicesJson(oldRaw)) {
            editor.putString(KEY_SERVICES_BACKUP, oldRaw);
        }
        editor.putString(KEY_SERVICES, newRaw);
        if (sync) {
            return editor.commit();
        }
        editor.apply();
        return true;
    }

    public final List<ServiceDef> legacyDefaults() {
        // FIX R8: Halaman Uji A/B dihapus atas keputusan pengguna — fresh
        // install/migrasi hanya mendapat WhatsApp Web.
        return CollectionsKt.listOf(new ServiceDef[]{new ServiceDef("whatsapp", "WhatsApp Web", "WhatsApp", "Utama", "https://web.whatsapp.com/", true, "W", 4291686107L, null, null, null, 0L, 0, false, 16128, null)});
    }
}

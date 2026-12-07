// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Services.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lid/sodium/spike/kotlin/ButtonSettingsStore;", "", "<init>", "()V", "load", "Lid/sodium/spike/kotlin/ButtonSettings;", "prefs", "Landroid/content/SharedPreferences;", "save", "", "s", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ButtonSettingsStore {
    public static final int $stable = 0;
    public static final ButtonSettingsStore INSTANCE = new ButtonSettingsStore();

    private ButtonSettingsStore() {
    }

    // RECOVERY-FIX: runCatching (kotlin.Result, value class) tidak bisa dipakai dari Java;
    // ditulis ulang sebagai try/catch biasa (nilai default RIGHT bila gagal parse).
    private static final ButtonPosition load$pos(SharedPreferences sharedPreferences, String str, float f) {
        String string = sharedPreferences.getString(str + "_edge", "RIGHT");
        ButtonEdge buttonEdge;
        try {
            Intrinsics.checkNotNull(string);
            buttonEdge = ButtonEdge.valueOf(string);
        } catch (Throwable th) {
            buttonEdge = ButtonEdge.RIGHT;
        }
        return new ButtonPosition(buttonEdge, RangesKt.coerceIn(sharedPreferences.getFloat(str + "_y", f), 0.0f, 1.0f));
    }

    public final ButtonSettings load(SharedPreferences prefs) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Integer numValueOf = Integer.valueOf(prefs.getInt("btn_size_dp", 48));
        // FIX S13: opsi 44dp dihapus — minimum 48dp (standar Material).
        // Nilai 44 yang sudah tersimpan jatuh ke default 48 lewat fallback
        // di bawah; menaikkan minimum lebih jujur daripada mempertahankan
        // visual 44dp dengan area sentuh tak terlihat 48dp.
        if (!CollectionsKt.listOf(new Integer[]{48, 56}).contains(Integer.valueOf(numValueOf.intValue()))) {
            numValueOf = null;
        }
        return new ButtonSettings(numValueOf != null ? numValueOf.intValue() : 48, prefs.getBoolean("btn_dim_enabled", true), RangesKt.coerceIn(prefs.getInt("btn_idle_opacity", 45), 25, 100), prefs.getBoolean("btn_half_hide", false), prefs.getBoolean("btn_double_tap", true), load$pos(prefs, "btn_pos_portrait", 0.72f), load$pos(prefs, "btn_pos_landscape", 0.55f));
    }

    private static final void save$putPos(SharedPreferences.Editor editor, String str, ButtonPosition buttonPosition) {
        editor.putString(str + "_edge", buttonPosition.getEdge().name()).putFloat(str + "_y", RangesKt.coerceIn(buttonPosition.getYFraction(), 0.0f, 1.0f));
    }

    public final void save(SharedPreferences prefs, ButtonSettings s) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(s, "s");
        writeSettings(prefs, s, false);
    }

    /** FIX S11: seperti save(), tapi sinkron (commit) dan mengembalikan
     * false bila tulis gagal — dipakai handler simpan pengaturan supaya
     * konfirmasi sukses hanya tampil bila pengaturan benar-benar tersimpan. */
    public final boolean saveSync(SharedPreferences prefs, ButtonSettings s) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(s, "s");
        return writeSettings(prefs, s, true);
    }

    /** Menulis semua field ButtonSettings dalam satu edit. Bila sync,
     * memakai commit() dan mengembalikan hasilnya; bila tidak, memakai
     * apply() dan selalu mengembalikan true. */
    private static boolean writeSettings(SharedPreferences prefs, ButtonSettings s, boolean sync) {
        SharedPreferences.Editor editorEdit = prefs.edit();
        editorEdit.putInt("btn_size_dp", s.getSizeDp()).putBoolean("btn_dim_enabled", s.getDimEnabled()).putInt("btn_idle_opacity", RangesKt.coerceIn(s.getIdleOpacityPercent(), 25, 100)).putBoolean("btn_half_hide", s.getHalfHideEnabled()).putBoolean("btn_double_tap", s.getDoubleTapEnabled());
        Intrinsics.checkNotNull(editorEdit);
        save$putPos(editorEdit, "btn_pos_portrait", s.getPortrait());
        save$putPos(editorEdit, "btn_pos_landscape", s.getLandscape());
        if (sync) {
            return editorEdit.commit();
        }
        editorEdit.apply();
        return true;
    }
}

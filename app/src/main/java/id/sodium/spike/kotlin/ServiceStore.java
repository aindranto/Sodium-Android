// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import android.content.SharedPreferences;
import androidx.autofill.HintConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r23v0 */
    public final List<ServiceDef> load(SharedPreferences prefs) {
        List<ServiceDef> list;
        String str = "";
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        List<ServiceDef> list2 = null;
        String string = prefs.getString(KEY_SERVICES, null);
        if (string == null) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(string);
            boolean z = false;
            IntRange intRangeUntil = RangesKt.until(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            for (Iterator<Integer> it = intRangeUntil.iterator(); it.hasNext(); it = it) {
                JSONObject jSONObject = jSONArray.getJSONObject(((IntIterator) it).nextInt());
                String string2 = jSONObject.getString("id");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = jSONObject.getString(HintConstants.AUTOFILL_HINT_NAME);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String strOptString = jSONObject.optString("shortName", jSONObject.getString(HintConstants.AUTOFILL_HINT_NAME));
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String strOptString2 = jSONObject.optString("accountLabel", "Utama");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                String string4 = jSONObject.getString("url");
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                boolean zOptBoolean = jSONObject.optBoolean("desktopUa", z);
                list = list2;
                try {
                    String strOptString3 = jSONObject.optString("monogram", "?");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    ArrayList arrayList2 = arrayList;
                    long jOptLong = jSONObject.optLong("tileColor", 4292666866L);
                    String strOptString4 = jSONObject.optString("iconMode", IconModes.LETTERS);
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    String strOptString5 = jSONObject.optString("iconText", str);
                    Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                    // RECOVERY-FIX: jadx gagal menentukan tipe ("?? OptString") dan
                    // mengisi "OptString = list" (List) — maksud aslinya: string kosong -> null.
                    String iconImageOpt = jSONObject.optString("iconImage", str);
                    if (iconImageOpt.length() == 0) {
                        iconImageOpt = null;
                    }
                    ServiceDef serviceDef = new ServiceDef(string2, string3, strOptString, strOptString2, string4, zOptBoolean, strOptString3, jOptLong, strOptString4, strOptString5, iconImageOpt, jSONObject.optLong("iconColor", 4280097558L), RangesKt.coerceIn(jSONObject.optInt("iconHue", 0), 0, 359), jSONObject.optBoolean("enabled", true));
                    arrayList = arrayList2;
                    arrayList.add(serviceDef);
                    list2 = list;
                    z = false;
                } catch (Throwable unused) {
                    return list;
                }
            }
            list = list2;
            return arrayList;
        } catch (Throwable unused2) {
            return list2;
        }
    }

    public final void save(SharedPreferences prefs, List<ServiceDef> list) throws JSONException {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(list, "list");
        JSONArray jSONArray = new JSONArray();
        for (ServiceDef serviceDef : list) {
            JSONObject jSONObjectPut = new JSONObject().put("id", serviceDef.getId()).put(HintConstants.AUTOFILL_HINT_NAME, serviceDef.getName()).put("shortName", serviceDef.getShortName()).put("accountLabel", serviceDef.getAccountLabel()).put("url", serviceDef.getUrl()).put("desktopUa", serviceDef.getDesktopUa()).put("monogram", serviceDef.getMonogram()).put("tileColor", serviceDef.getTileColor()).put("iconMode", serviceDef.getIconMode()).put("iconText", serviceDef.getIconText());
            String iconImage = serviceDef.getIconImage();
            if (iconImage == null) {
                iconImage = "";
            }
            jSONArray.put(jSONObjectPut.put("iconImage", iconImage).put("iconColor", serviceDef.getIconColor()).put("iconHue", RangesKt.coerceIn(serviceDef.getIconHue(), 0, 359)).put("enabled", serviceDef.getEnabled()));
        }
        prefs.edit().putString(KEY_SERVICES, jSONArray.toString()).apply();
    }

    public final List<ServiceDef> legacyDefaults() {
        return CollectionsKt.listOf(new ServiceDef[]{new ServiceDef("whatsapp", "WhatsApp Web", "WhatsApp", "Utama", "https://web.whatsapp.com/", true, "W", 4291686107L, null, null, null, 0L, 0, false, 16128, null), new ServiceDef("uji-a", "Halaman Uji A", "Uji A", "example.org", "https://example.org/", false, "A", 4292666866L, null, null, null, 0L, 0, false, 16128, null), new ServiceDef("uji-b", "Halaman Uji B", "Uji B", "example.com", "https://example.com/", false, "B", 4294173647L, null, null, null, 0L, 0, false, 16128, null)});
    }
}

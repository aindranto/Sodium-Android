// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import androidx.autofill.HintConstants;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Services.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rJ\u001c\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0012J\u000e\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lid/sodium/spike/kotlin/ServiceTemplates;", "", "<init>", "()V", "all", "", "Lid/sodium/spike/kotlin/ServiceTemplate;", "getAll", "()Ljava/util/List;", "customPalette", "", "tileColorFor", HintConstants.AUTOFILL_HINT_NAME, "", "monogramFor", "uniqueId", "base", "existing", "", "normalizeUrl", "raw", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ServiceTemplates {
    public static final ServiceTemplates INSTANCE = new ServiceTemplates();
    private static final List<ServiceTemplate> all = CollectionsKt.listOf(new ServiceTemplate[]{new ServiceTemplate("whatsapp", "WhatsApp", "https://web.whatsapp.com/", true, "W", 4291686107L), new ServiceTemplate("telegram", "Telegram", "https://web.telegram.org/", true, "Tg", 4291815671L), new ServiceTemplate("instagram", "Instagram", "https://www.instagram.com/", false, "IG", 4294565092L), new ServiceTemplate("tiktok", "TikTok", "https://www.tiktok.com/", false, "Tk", 4292993505L), new ServiceTemplate("x", "X", "https://x.com/", false, "X", 4292532954L), new ServiceTemplate("facebook", "Facebook", "https://www.facebook.com/", false, "F", 4292075765L), new ServiceTemplate("youtube", "YouTube", "https://www.youtube.com/", false, "Y", 4294498263L), new ServiceTemplate("gmail", "Gmail", "https://mail.google.com/", true, "G", 4294764757L)});
    private static final List<Long> customPalette = CollectionsKt.listOf(new Long[]{4291686107L, 4291815671L, 4294565092L, 4292666866L, 4294173647L, 4293189618L, 4292407274L, 4294764757L});
    public static final int $stable = 8;

    private ServiceTemplates() {
    }

    public final List<ServiceTemplate> getAll() {
        return all;
    }

    public final long tileColorFor(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        List<Long> list = customPalette;
        return list.get((name.hashCode() & Integer.MAX_VALUE) % list.size()).longValue();
    }

    public final String monogramFor(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        List<String> listSplit = new Regex("\\s+").split(StringsKt.trim((CharSequence) name).toString(), 0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return "?";
        }
        if (arrayList2.size() >= 2) {
            String upperCase = (StringsKt.take((String) arrayList2.get(0), 1) + StringsKt.take((String) arrayList2.get(1), 1)).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return upperCase;
        }
        String upperCase2 = StringsKt.take((String) arrayList2.get(0), 1).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        return upperCase2;
    }

    public final String uniqueId(String base, Collection<String> existing) {
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(existing, "existing");
        String lowerCase = base.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String strTrim = StringsKt.trim(new Regex("[^a-z0-9]+").replace(lowerCase, "-"), '-');
        if (strTrim.length() == 0) {
            strTrim = "layanan";
        }
        String str = strTrim;
        if (!existing.contains(str)) {
            return str;
        }
        int i = 2;
        while (existing.contains(str + "-" + i)) {
            i++;
        }
        return str + "-" + i;
    }

    // FIX R2: normalizeUrl case-insensitive + upgrade http ke https.
    // Dulu: startsWith case-sensitive, "http://" dibiarkan apa adanya, dan
    // "HTTP://example.com" menjadi "https://HTTP://example.com" yang rusak.
    // Sekarang: satu skema http:// atau https:// (kapitalisasi apa pun) di-strip,
    // lalu selalu dikembalikan "https://" + sisanya.
    public final String normalizeUrl(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String string = StringsKt.trim((CharSequence) raw).toString();
        if (string.length() == 0) {
            return "";
        }
        String lower = string.toLowerCase(Locale.ROOT);
        if (lower.startsWith("http://") || lower.startsWith("https://")) {
            return "https://" + string.substring(string.indexOf("://") + 3);
        }
        return "https://" + string;
    }

    // FIX R2: validasi URL form tambah/edit (dipakai S12).
    // Mengembalikan null bila valid, atau pesan error Bahasa Indonesia bila tidak.
    public final String validateUrl(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String trimmed = StringsKt.trim((CharSequence) raw).toString();
        if (trimmed.length() == 0) {
            return "Alamat tidak boleh kosong";
        }
        if (trimmed.contains(" ")) {
            return "Alamat tidak valid";
        }
        String normalized = normalizeUrl(trimmed);
        String afterScheme = normalized.substring("https://".length());
        if (afterScheme.length() == 0) {
            return "Alamat tidak memiliki host yang valid";
        }
        if (afterScheme.contains("://")) {
            return "Alamat tidak valid";
        }
        try {
            URL url = new URL(normalized);
            String host = url.getHost();
            if (host == null || host.length() == 0) {
                return "Alamat tidak memiliki host yang valid";
            }
            return null;
        } catch (MalformedURLException e) {
            return "Alamat tidak valid";
        }
    }
}

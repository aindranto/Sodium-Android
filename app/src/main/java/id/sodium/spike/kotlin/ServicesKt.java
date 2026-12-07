// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Services.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0005\u001a\u00020\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"displayIconText", "", "Lid/sodium/spike/kotlin/ServiceDef;", "getDisplayIconText", "(Lid/sodium/spike/kotlin/ServiceDef;)Ljava/lang/String;", "usesIconImage", "", "getUsesIconImage", "(Lid/sodium/spike/kotlin/ServiceDef;)Z", "app"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ServicesKt {
    public static final String getDisplayIconText(ServiceDef serviceDef) {
        Intrinsics.checkNotNullParameter(serviceDef, "<this>");
        String string = StringsKt.trim((CharSequence) serviceDef.getIconText()).toString();
        if (string.length() == 0) {
            string = serviceDef.getMonogram();
        }
        return string;
    }

    public static final boolean getUsesIconImage(ServiceDef serviceDef) {
        String iconImage;
        Intrinsics.checkNotNullParameter(serviceDef, "<this>");
        return (Intrinsics.areEqual(serviceDef.getIconMode(), IconModes.LETTERS) || (iconImage = serviceDef.getIconImage()) == null || StringsKt.isBlank(iconImage)) ? false : true;
    }
}

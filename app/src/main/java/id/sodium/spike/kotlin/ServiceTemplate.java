// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Services.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lid/sodium/spike/kotlin/ServiceTemplate;", "", "baseId", "", HintConstants.AUTOFILL_HINT_NAME, "url", "desktopUa", "", "monogram", "tileColor", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;J)V", "getBaseId", "()Ljava/lang/String;", "getName", "getUrl", "getDesktopUa", "()Z", "getMonogram", "getTileColor", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ServiceTemplate {
    public static final int $stable = 0;
    private final String baseId;
    private final boolean desktopUa;
    private final String monogram;
    private final String name;
    private final long tileColor;
    private final String url;

    public static /* synthetic */ ServiceTemplate copy$default(ServiceTemplate serviceTemplate, String str, String str2, String str3, boolean z, String str4, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = serviceTemplate.baseId;
        }
        if ((i & 2) != 0) {
            str2 = serviceTemplate.name;
        }
        if ((i & 4) != 0) {
            str3 = serviceTemplate.url;
        }
        if ((i & 8) != 0) {
            z = serviceTemplate.desktopUa;
        }
        if ((i & 16) != 0) {
            str4 = serviceTemplate.monogram;
        }
        if ((i & 32) != 0) {
            j = serviceTemplate.tileColor;
        }
        long j2 = j;
        String str5 = str4;
        String str6 = str3;
        return serviceTemplate.copy(str, str2, str6, z, str5, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBaseId() {
        return this.baseId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getDesktopUa() {
        return this.desktopUa;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMonogram() {
        return this.monogram;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getTileColor() {
        return this.tileColor;
    }

    public final ServiceTemplate copy(String baseId, String name, String url, boolean desktopUa, String monogram, long tileColor) {
        Intrinsics.checkNotNullParameter(baseId, "baseId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(monogram, "monogram");
        return new ServiceTemplate(baseId, name, url, desktopUa, monogram, tileColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceTemplate)) {
            return false;
        }
        ServiceTemplate serviceTemplate = (ServiceTemplate) other;
        return Intrinsics.areEqual(this.baseId, serviceTemplate.baseId) && Intrinsics.areEqual(this.name, serviceTemplate.name) && Intrinsics.areEqual(this.url, serviceTemplate.url) && this.desktopUa == serviceTemplate.desktopUa && Intrinsics.areEqual(this.monogram, serviceTemplate.monogram) && this.tileColor == serviceTemplate.tileColor;
    }

    public int hashCode() {
        return (((((((((this.baseId.hashCode() * 31) + this.name.hashCode()) * 31) + this.url.hashCode()) * 31) + Boolean.hashCode(this.desktopUa)) * 31) + this.monogram.hashCode()) * 31) + Long.hashCode(this.tileColor);
    }

    public String toString() {
        return "ServiceTemplate(baseId=" + this.baseId + ", name=" + this.name + ", url=" + this.url + ", desktopUa=" + this.desktopUa + ", monogram=" + this.monogram + ", tileColor=" + this.tileColor + ")";
    }

    public ServiceTemplate(String baseId, String name, String url, boolean z, String monogram, long j) {
        Intrinsics.checkNotNullParameter(baseId, "baseId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(monogram, "monogram");
        this.baseId = baseId;
        this.name = name;
        this.url = url;
        this.desktopUa = z;
        this.monogram = monogram;
        this.tileColor = j;
    }












}

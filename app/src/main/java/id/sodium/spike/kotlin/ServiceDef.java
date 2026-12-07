// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Services.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b)\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\fHÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00103\u001a\u00020\fHÆ\u0003J\t\u00104\u001a\u00020\u0012HÆ\u0003J\t\u00105\u001a\u00020\tHÆ\u0003J\u0097\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\tHÆ\u0001J\u0013\u00107\u001a\u00020\t2\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\u0012HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0011\u0010\u0010\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0013\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001d¨\u0006;"}, d2 = {"Lid/sodium/spike/kotlin/ServiceDef;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "shortName", "accountLabel", "url", "desktopUa", "", "monogram", "tileColor", "", "iconMode", "iconText", "iconImage", "iconColor", "iconHue", "", "enabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JIZ)V", "getId", "()Ljava/lang/String;", "getName", "getShortName", "getAccountLabel", "getUrl", "getDesktopUa", "()Z", "getMonogram", "getTileColor", "()J", "getIconMode", "getIconText", "getIconImage", "getIconColor", "getIconHue", "()I", "getEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ServiceDef {
    public static final int $stable = 0;
    private final String accountLabel;
    private final boolean desktopUa;
    private final boolean enabled;
    private final long iconColor;
    private final int iconHue;
    private final String iconImage;
    private final String iconMode;
    private final String iconText;
    private final String id;
    private final String monogram;
    private final String name;
    private final String shortName;
    private final long tileColor;
    private final String url;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getIconText() {
        return this.iconText;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getIconImage() {
        return this.iconImage;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final long getIconColor() {
        return this.iconColor;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getIconHue() {
        return this.iconHue;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getShortName() {
        return this.shortName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccountLabel() {
        return this.accountLabel;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getDesktopUa() {
        return this.desktopUa;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMonogram() {
        return this.monogram;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getTileColor() {
        return this.tileColor;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getIconMode() {
        return this.iconMode;
    }

    public final ServiceDef copy(String id2, String name, String shortName, String accountLabel, String url, boolean desktopUa, String monogram, long tileColor, String iconMode, String iconText, String iconImage, long iconColor, int iconHue, boolean enabled) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(shortName, "shortName");
        Intrinsics.checkNotNullParameter(accountLabel, "accountLabel");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(monogram, "monogram");
        Intrinsics.checkNotNullParameter(iconMode, "iconMode");
        Intrinsics.checkNotNullParameter(iconText, "iconText");
        return new ServiceDef(id2, name, shortName, accountLabel, url, desktopUa, monogram, tileColor, iconMode, iconText, iconImage, iconColor, iconHue, enabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceDef)) {
            return false;
        }
        ServiceDef serviceDef = (ServiceDef) other;
        return Intrinsics.areEqual(this.id, serviceDef.id) && Intrinsics.areEqual(this.name, serviceDef.name) && Intrinsics.areEqual(this.shortName, serviceDef.shortName) && Intrinsics.areEqual(this.accountLabel, serviceDef.accountLabel) && Intrinsics.areEqual(this.url, serviceDef.url) && this.desktopUa == serviceDef.desktopUa && Intrinsics.areEqual(this.monogram, serviceDef.monogram) && this.tileColor == serviceDef.tileColor && Intrinsics.areEqual(this.iconMode, serviceDef.iconMode) && Intrinsics.areEqual(this.iconText, serviceDef.iconText) && Intrinsics.areEqual(this.iconImage, serviceDef.iconImage) && this.iconColor == serviceDef.iconColor && this.iconHue == serviceDef.iconHue && this.enabled == serviceDef.enabled;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.shortName.hashCode()) * 31) + this.accountLabel.hashCode()) * 31) + this.url.hashCode()) * 31) + Boolean.hashCode(this.desktopUa)) * 31) + this.monogram.hashCode()) * 31) + Long.hashCode(this.tileColor)) * 31) + this.iconMode.hashCode()) * 31) + this.iconText.hashCode()) * 31;
        String str = this.iconImage;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.iconColor)) * 31) + Integer.hashCode(this.iconHue)) * 31) + Boolean.hashCode(this.enabled);
    }

    public String toString() {
        return "ServiceDef(id=" + this.id + ", name=" + this.name + ", shortName=" + this.shortName + ", accountLabel=" + this.accountLabel + ", url=" + this.url + ", desktopUa=" + this.desktopUa + ", monogram=" + this.monogram + ", tileColor=" + this.tileColor + ", iconMode=" + this.iconMode + ", iconText=" + this.iconText + ", iconImage=" + this.iconImage + ", iconColor=" + this.iconColor + ", iconHue=" + this.iconHue + ", enabled=" + this.enabled + ")";
    }

    public ServiceDef(String id2, String name, String shortName, String accountLabel, String url, boolean z, String monogram, long j, String iconMode, String iconText, String str, long j2, int i, boolean z2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(shortName, "shortName");
        Intrinsics.checkNotNullParameter(accountLabel, "accountLabel");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(monogram, "monogram");
        Intrinsics.checkNotNullParameter(iconMode, "iconMode");
        Intrinsics.checkNotNullParameter(iconText, "iconText");
        this.id = id2;
        this.name = name;
        this.shortName = shortName;
        this.accountLabel = accountLabel;
        this.url = url;
        this.desktopUa = z;
        this.monogram = monogram;
        this.tileColor = j;
        this.iconMode = iconMode;
        this.iconText = iconText;
        this.iconImage = str;
        this.iconColor = j2;
        this.iconHue = i;
        this.enabled = z2;
    }

















    public /* synthetic */ ServiceDef(String str, String str2, String str3, String str4, String str5, boolean z, String str6, long j, String str7, String str8, String str9, long j2, int i, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, z, str6, j, (i2 & 256) != 0 ? IconModes.LETTERS : str7, (i2 & 512) != 0 ? "" : str8, (i2 & 1024) != 0 ? null : str9, (i2 & 2048) != 0 ? 4280097558L : j2, (i2 & 4096) != 0 ? 0 : i, (i2 & 8192) != 0 ? true : z2);
    }












}

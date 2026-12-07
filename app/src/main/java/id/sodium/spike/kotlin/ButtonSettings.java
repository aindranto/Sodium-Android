// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* JADX INFO: compiled from: Services.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010 \u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006%"}, d2 = {"Lid/sodium/spike/kotlin/ButtonSettings;", "", "sizeDp", "", "dimEnabled", "", "idleOpacityPercent", "halfHideEnabled", "doubleTapEnabled", "portrait", "Lid/sodium/spike/kotlin/ButtonPosition;", "landscape", "<init>", "(IZIZZLid/sodium/spike/kotlin/ButtonPosition;Lid/sodium/spike/kotlin/ButtonPosition;)V", "getSizeDp", "()I", "getDimEnabled", "()Z", "getIdleOpacityPercent", "getHalfHideEnabled", "getDoubleTapEnabled", "getPortrait", "()Lid/sodium/spike/kotlin/ButtonPosition;", "getLandscape", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ButtonSettings {
    public static final int $stable = 0;
    private final boolean dimEnabled;
    private final boolean doubleTapEnabled;
    private final boolean halfHideEnabled;
    private final int idleOpacityPercent;
    private final ButtonPosition landscape;
    private final ButtonPosition portrait;
    private final int sizeDp;

    public ButtonSettings() {
        this(0, false, 0, false, false, null, null, WorkQueueKt.MASK, null);
    }

    public static /* synthetic */ ButtonSettings copy$default(ButtonSettings buttonSettings, int i, boolean z, int i2, boolean z2, boolean z3, ButtonPosition buttonPosition, ButtonPosition buttonPosition2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = buttonSettings.sizeDp;
        }
        if ((i3 & 2) != 0) {
            z = buttonSettings.dimEnabled;
        }
        if ((i3 & 4) != 0) {
            i2 = buttonSettings.idleOpacityPercent;
        }
        if ((i3 & 8) != 0) {
            z2 = buttonSettings.halfHideEnabled;
        }
        if ((i3 & 16) != 0) {
            z3 = buttonSettings.doubleTapEnabled;
        }
        if ((i3 & 32) != 0) {
            buttonPosition = buttonSettings.portrait;
        }
        if ((i3 & 64) != 0) {
            buttonPosition2 = buttonSettings.landscape;
        }
        ButtonPosition buttonPosition3 = buttonPosition;
        ButtonPosition buttonPosition4 = buttonPosition2;
        boolean z4 = z3;
        int i4 = i2;
        return buttonSettings.copy(i, z, i4, z2, z4, buttonPosition3, buttonPosition4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSizeDp() {
        return this.sizeDp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getDimEnabled() {
        return this.dimEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIdleOpacityPercent() {
        return this.idleOpacityPercent;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getHalfHideEnabled() {
        return this.halfHideEnabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getDoubleTapEnabled() {
        return this.doubleTapEnabled;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ButtonPosition getPortrait() {
        return this.portrait;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ButtonPosition getLandscape() {
        return this.landscape;
    }

    public final ButtonSettings copy(int sizeDp, boolean dimEnabled, int idleOpacityPercent, boolean halfHideEnabled, boolean doubleTapEnabled, ButtonPosition portrait, ButtonPosition landscape) {
        Intrinsics.checkNotNullParameter(portrait, "portrait");
        Intrinsics.checkNotNullParameter(landscape, "landscape");
        return new ButtonSettings(sizeDp, dimEnabled, idleOpacityPercent, halfHideEnabled, doubleTapEnabled, portrait, landscape);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ButtonSettings)) {
            return false;
        }
        ButtonSettings buttonSettings = (ButtonSettings) other;
        return this.sizeDp == buttonSettings.sizeDp && this.dimEnabled == buttonSettings.dimEnabled && this.idleOpacityPercent == buttonSettings.idleOpacityPercent && this.halfHideEnabled == buttonSettings.halfHideEnabled && this.doubleTapEnabled == buttonSettings.doubleTapEnabled && Intrinsics.areEqual(this.portrait, buttonSettings.portrait) && Intrinsics.areEqual(this.landscape, buttonSettings.landscape);
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.sizeDp) * 31) + Boolean.hashCode(this.dimEnabled)) * 31) + Integer.hashCode(this.idleOpacityPercent)) * 31) + Boolean.hashCode(this.halfHideEnabled)) * 31) + Boolean.hashCode(this.doubleTapEnabled)) * 31) + this.portrait.hashCode()) * 31) + this.landscape.hashCode();
    }

    public String toString() {
        return "ButtonSettings(sizeDp=" + this.sizeDp + ", dimEnabled=" + this.dimEnabled + ", idleOpacityPercent=" + this.idleOpacityPercent + ", halfHideEnabled=" + this.halfHideEnabled + ", doubleTapEnabled=" + this.doubleTapEnabled + ", portrait=" + this.portrait + ", landscape=" + this.landscape + ")";
    }

    public ButtonSettings(int i, boolean z, int i2, boolean z2, boolean z3, ButtonPosition portrait, ButtonPosition landscape) {
        Intrinsics.checkNotNullParameter(portrait, "portrait");
        Intrinsics.checkNotNullParameter(landscape, "landscape");
        this.sizeDp = i;
        this.dimEnabled = z;
        this.idleOpacityPercent = i2;
        this.halfHideEnabled = z2;
        this.doubleTapEnabled = z3;
        this.portrait = portrait;
        this.landscape = landscape;
    }











    public /* synthetic */ ButtonSettings(int i, boolean z, int i2, boolean z2, boolean z3, ButtonPosition buttonPosition, ButtonPosition buttonPosition2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 48 : i, (i3 & 2) != 0 ? true : z, (i3 & 4) != 0 ? 45 : i2, (i3 & 8) != 0 ? false : z2, (i3 & 16) != 0 ? true : z3, (i3 & 32) != 0 ? new ButtonPosition(ButtonEdge.RIGHT, 0.72f) : buttonPosition, (i3 & 64) != 0 ? new ButtonPosition(ButtonEdge.RIGHT, 0.55f) : buttonPosition2);
    }




}

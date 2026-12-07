// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0098\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0002\b\u000f\u0012\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0002\b\u000f\u0012\u0015\b\u0002\u0010\u0011\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010(\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b)\u0010\u001aJ\u0010\u0010*\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b+\u0010\u001aJ\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\u001b\u0010.\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0002\b\u000fHÆ\u0003¢\u0006\u0002\u0010!J\u001b\u0010/\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0002\b\u000fHÆ\u0003¢\u0006\u0002\u0010!J\u001b\u00100\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0002\b\u000fHÆ\u0003¢\u0006\u0002\u0010!J¥\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0002\b\u000f2\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0002\b\u000f2\u0015\b\u0002\u0010\u0011\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0002\b\u000fHÆ\u0001¢\u0006\u0004\b2\u00103J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u000208HÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0007\u001a\u00020\b¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\t\u001a\u00020\b¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR \u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0002\b\u000f¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R \u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0002\b\u000f¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b#\u0010!R \u0010\u0011\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0002\b\u000f¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b$\u0010!¨\u0006:"}, d2 = {"Lid/sodium/spike/kotlin/SettingRowData;", "", "title", "", "subtitle", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "iconBg", "Landroidx/compose/ui/graphics/Color;", "iconTint", "keywords", "onClick", "Lkotlin/Function0;", "", "customIcon", "Landroidx/compose/runtime/Composable;", "trailing", "below", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JJLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getIconBg-0d7_KjU", "()J", "J", "getIconTint-0d7_KjU", "getKeywords", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "getCustomIcon", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "getTrailing", "getBelow", "component1", "component2", "component3", "component4", "component4-0d7_KjU", "component5", "component5-0d7_KjU", "component6", "component7", "component8", "component9", "component10", "copy", "copy-vRFhKjU", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JJLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)Lid/sodium/spike/kotlin/SettingRowData;", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
final /* data */ class SettingRowData {
    private final Function2<Composer, Integer, Unit> below;
    private final Function2<Composer, Integer, Unit> customIcon;
    private final ImageVector icon;
    private final long iconBg;
    private final long iconTint;
    private final String keywords;
    private final Function0<Unit> onClick;
    private final String subtitle;
    private final String title;
    private final Function2<Composer, Integer, Unit> trailing;

    public /* synthetic */ SettingRowData(String str, String str2, ImageVector imageVector, long j, long j2, String str3, Function0 function0, Function2 function2, Function2 function3, Function2 function4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, imageVector, j, j2, str3, function0, function2, function3, function4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: copy-vRFhKjU$default, reason: not valid java name */
    public static /* synthetic */ SettingRowData m7644copyvRFhKjU$default(SettingRowData settingRowData, String str, String str2, ImageVector imageVector, long j, long j2, String str3, Function0 function0, Function2 function2, Function2 function3, Function2 function4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = settingRowData.title;
        }
        if ((i & 2) != 0) {
            str2 = settingRowData.subtitle;
        }
        if ((i & 4) != 0) {
            imageVector = settingRowData.icon;
        }
        if ((i & 8) != 0) {
            j = settingRowData.iconBg;
        }
        if ((i & 16) != 0) {
            j2 = settingRowData.iconTint;
        }
        if ((i & 32) != 0) {
            str3 = settingRowData.keywords;
        }
        if ((i & 64) != 0) {
            function0 = settingRowData.onClick;
        }
        if ((i & 128) != 0) {
            function2 = settingRowData.customIcon;
        }
        if ((i & 256) != 0) {
            function3 = settingRowData.trailing;
        }
        if ((i & 512) != 0) {
            function4 = settingRowData.below;
        }
        Function2 function5 = function4;
        Function2 function6 = function2;
        String str4 = str3;
        long j3 = j2;
        long j4 = j;
        ImageVector imageVector2 = imageVector;
        return settingRowData.m7647copyvRFhKjU(str, str2, imageVector2, j4, j3, str4, function0, function6, function3, function5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final Function2<Composer, Integer, Unit> component10() {
        return this.below;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ImageVector getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
    public final long getIconBg() {
        return this.iconBg;
    }

    /* JADX INFO: renamed from: component5-0d7_KjU, reason: not valid java name and from getter */
    public final long getIconTint() {
        return this.iconTint;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getKeywords() {
        return this.keywords;
    }

    public final Function0<Unit> component7() {
        return this.onClick;
    }

    public final Function2<Composer, Integer, Unit> component8() {
        return this.customIcon;
    }

    public final Function2<Composer, Integer, Unit> component9() {
        return this.trailing;
    }

    /* JADX INFO: renamed from: copy-vRFhKjU, reason: not valid java name */
    public final SettingRowData m7647copyvRFhKjU(String title, String subtitle, ImageVector icon, long iconBg, long iconTint, String keywords, Function0<Unit> onClick, Function2<? super Composer, ? super Integer, Unit> customIcon, Function2<? super Composer, ? super Integer, Unit> trailing, Function2<? super Composer, ? super Integer, Unit> below) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        return new SettingRowData(title, subtitle, icon, iconBg, iconTint, keywords, onClick, customIcon, trailing, below, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SettingRowData)) {
            return false;
        }
        SettingRowData settingRowData = (SettingRowData) other;
        return Intrinsics.areEqual(this.title, settingRowData.title) && Intrinsics.areEqual(this.subtitle, settingRowData.subtitle) && Intrinsics.areEqual(this.icon, settingRowData.icon) && Color.equalsimpl0(this.iconBg, settingRowData.iconBg) && Color.equalsimpl0(this.iconTint, settingRowData.iconTint) && Intrinsics.areEqual(this.keywords, settingRowData.keywords) && Intrinsics.areEqual(this.onClick, settingRowData.onClick) && Intrinsics.areEqual(this.customIcon, settingRowData.customIcon) && Intrinsics.areEqual(this.trailing, settingRowData.trailing) && Intrinsics.areEqual(this.below, settingRowData.below);
    }

    public int hashCode() {
        int iHashCode = ((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31;
        ImageVector imageVector = this.icon;
        int iHashCode2 = (((((((iHashCode + (imageVector == null ? 0 : imageVector.hashCode())) * 31) + Color.hashCodeimpl(this.iconBg)) * 31) + Color.hashCodeimpl(this.iconTint)) * 31) + this.keywords.hashCode()) * 31;
        Function0<Unit> function0 = this.onClick;
        int iHashCode3 = (iHashCode2 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function2<Composer, Integer, Unit> function2 = this.customIcon;
        int iHashCode4 = (iHashCode3 + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function2<Composer, Integer, Unit> function3 = this.trailing;
        int iHashCode5 = (iHashCode4 + (function3 == null ? 0 : function3.hashCode())) * 31;
        Function2<Composer, Integer, Unit> function4 = this.below;
        return iHashCode5 + (function4 != null ? function4.hashCode() : 0);
    }

    public String toString() {
        return "SettingRowData(title=" + this.title + ", subtitle=" + this.subtitle + ", icon=" + this.icon + ", iconBg=" + Color.toStringimpl(this.iconBg) + ", iconTint=" + Color.toStringimpl(this.iconTint) + ", keywords=" + this.keywords + ", onClick=" + this.onClick + ", customIcon=" + this.customIcon + ", trailing=" + this.trailing + ", below=" + this.below + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private SettingRowData(String title, String subtitle, ImageVector imageVector, long j, long j2, String keywords, Function0<Unit> function0, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function4) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        this.title = title;
        this.subtitle = subtitle;
        this.icon = imageVector;
        this.iconBg = j;
        this.iconTint = j2;
        this.keywords = keywords;
        this.onClick = function0;
        this.customIcon = (Function2<Composer, Integer, Unit>) function2;
        this.trailing = (Function2<Composer, Integer, Unit>) function3;
        this.below = (Function2<Composer, Integer, Unit>) function4;
    }







    public /* synthetic */ SettingRowData(String str, String str2, ImageVector imageVector, long j, long j2, String str3, Function0 function0, Function2 function2, Function2 function3, Function2 function4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : imageVector, (i & 8) != 0 ? Color.Companion.getTransparent0d7_KjU() : j, (i & 16) != 0 ? Color.Companion.getUnspecified0d7_KjU() : j2, (i & 32) != 0 ? "" : str3, (i & 64) != 0 ? null : function0, (i & 128) != 0 ? null : function2, (i & 256) != 0 ? null : function3, (i & 512) != 0 ? null : function4, null);
    }

    /* JADX INFO: renamed from: getIconBg-0d7_KjU, reason: not valid java name */
    public final long m7648getIconBg0d7_KjU() {
        return this.iconBg;
    }

    /* JADX INFO: renamed from: getIconTint-0d7_KjU, reason: not valid java name */
    public final long m7649getIconTint0d7_KjU() {
        return this.iconTint;
    }



    public final Function0<Unit> getOnClick() {
        return this.onClick;
    }

    public final Function2<Composer, Integer, Unit> getCustomIcon() {
        return this.customIcon;
    }

    public final Function2<Composer, Integer, Unit> getTrailing() {
        return this.trailing;
    }

    public final Function2<Composer, Integer, Unit> getBelow() {
        return this.below;
    }
}

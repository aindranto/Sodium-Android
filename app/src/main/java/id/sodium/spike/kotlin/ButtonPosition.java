// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Services.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lid/sodium/spike/kotlin/ButtonPosition;", "", "edge", "Lid/sodium/spike/kotlin/ButtonEdge;", "yFraction", "", "<init>", "(Lid/sodium/spike/kotlin/ButtonEdge;F)V", "getEdge", "()Lid/sodium/spike/kotlin/ButtonEdge;", "getYFraction", "()F", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ButtonPosition {
    public static final int $stable = 0;
    private final ButtonEdge edge;
    private final float yFraction;

    /* JADX WARN: Multi-variable type inference failed */
    public ButtonPosition() {
        this(null, 0.0f, 3, null /* RECOVERY-FIX: argumen ke-4 adalah DefaultConstructorMarker, bukan int */);
    }

    public static /* synthetic */ ButtonPosition copy$default(ButtonPosition buttonPosition, ButtonEdge buttonEdge, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            buttonEdge = buttonPosition.edge;
        }
        if ((i & 2) != 0) {
            f = buttonPosition.yFraction;
        }
        return buttonPosition.copy(buttonEdge, f);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ButtonEdge getEdge() {
        return this.edge;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getYFraction() {
        return this.yFraction;
    }

    public final ButtonPosition copy(ButtonEdge edge, float yFraction) {
        Intrinsics.checkNotNullParameter(edge, "edge");
        return new ButtonPosition(edge, yFraction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ButtonPosition)) {
            return false;
        }
        ButtonPosition buttonPosition = (ButtonPosition) other;
        return this.edge == buttonPosition.edge && Float.compare(this.yFraction, buttonPosition.yFraction) == 0;
    }

    public int hashCode() {
        return (this.edge.hashCode() * 31) + Float.hashCode(this.yFraction);
    }

    public String toString() {
        return "ButtonPosition(edge=" + this.edge + ", yFraction=" + this.yFraction + ")";
    }

    public ButtonPosition(ButtonEdge edge, float f) {
        Intrinsics.checkNotNullParameter(edge, "edge");
        this.edge = edge;
        this.yFraction = f;
    }

    public /* synthetic */ ButtonPosition(ButtonEdge buttonEdge, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? ButtonEdge.RIGHT : buttonEdge, (i & 2) != 0 ? 0.72f : f);
    }




}

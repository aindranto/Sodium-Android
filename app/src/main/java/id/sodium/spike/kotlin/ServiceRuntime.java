// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Services.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013R\u001a\u0010\u001e\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R\u001a\u0010&\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"¨\u0006)"}, d2 = {"Lid/sodium/spike/kotlin/ServiceRuntime;", "", "def", "Lid/sodium/spike/kotlin/ServiceDef;", "<init>", "(Lid/sodium/spike/kotlin/ServiceDef;)V", "getDef", "()Lid/sodium/spike/kotlin/ServiceDef;", "state", "Lid/sodium/spike/kotlin/AliveState;", "getState", "()Lid/sodium/spike/kotlin/AliveState;", "setState", "(Lid/sodium/spike/kotlin/AliveState;)V", "title", "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "unread", "", "getUnread", "()Ljava/lang/Integer;", "setUnread", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "currentUrl", "getCurrentUrl", "setCurrentUrl", "initialLoadCount", "getInitialLoadCount", "()I", "setInitialLoadCount", "(I)V", "pageStartedCount", "getPageStartedCount", "setPageStartedCount", "renderProcessGoneCount", "getRenderProcessGoneCount", "setRenderProcessGoneCount", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ServiceRuntime {
    public static final int $stable = 8;
    private String currentUrl;
    private final ServiceDef def;
    private int initialLoadCount;
    private int pageStartedCount;
    private int renderProcessGoneCount;
    private AliveState state;
    private String title;
    private Integer unread;

    public ServiceRuntime(ServiceDef def) {
        Intrinsics.checkNotNullParameter(def, "def");
        this.def = def;
        this.state = AliveState.NOT_CREATED;
    }

    public final ServiceDef getDef() {
        return this.def;
    }

    public final AliveState getState() {
        return this.state;
    }

    public final void setState(AliveState aliveState) {
        Intrinsics.checkNotNullParameter(aliveState, "<set-?>");
        this.state = aliveState;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final Integer getUnread() {
        return this.unread;
    }

    public final void setUnread(Integer num) {
        this.unread = num;
    }

    public final String getCurrentUrl() {
        return this.currentUrl;
    }

    public final void setCurrentUrl(String str) {
        this.currentUrl = str;
    }

    public final int getInitialLoadCount() {
        return this.initialLoadCount;
    }

    public final void setInitialLoadCount(int i) {
        this.initialLoadCount = i;
    }

    public final int getPageStartedCount() {
        return this.pageStartedCount;
    }

    public final void setPageStartedCount(int i) {
        this.pageStartedCount = i;
    }

    public final int getRenderProcessGoneCount() {
        return this.renderProcessGoneCount;
    }

    public final void setRenderProcessGoneCount(int i) {
        this.renderProcessGoneCount = i;
    }
}

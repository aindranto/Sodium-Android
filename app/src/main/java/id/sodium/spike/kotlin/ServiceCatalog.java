// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Services.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u0005J\u0014\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lid/sodium/spike/kotlin/ServiceCatalog;", "", "<init>", "()V", "DESKTOP_UA", "", "services", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Lid/sodium/spike/kotlin/ServiceDef;", "getServices", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "byId", "id", "replaceAll", "", "list", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ServiceCatalog {
    public static final int $stable = 0;
    public static final String DESKTOP_UA = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36";
    public static final ServiceCatalog INSTANCE = new ServiceCatalog();
    private static final SnapshotStateList<ServiceDef> services = SnapshotStateKt.mutableStateListOf();

    private ServiceCatalog() {
    }

    public final SnapshotStateList<ServiceDef> getServices() {
        return services;
    }

    public final ServiceDef byId(String id2) {
        ServiceDef next;
        Intrinsics.checkNotNullParameter(id2, "id");
        Iterator<ServiceDef> it = services.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(next.getId(), id2)) {
                return next;
            }
        }
        next = null;
        return next;
    }

    public final void replaceAll(List<ServiceDef> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        SnapshotStateList<ServiceDef> snapshotStateList = services;
        snapshotStateList.clear();
        snapshotStateList.addAll(list);
    }
}

// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import android.widget.FrameLayout;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "id.sodium.spike.kotlin.MainActivityKt$SpikeApp$2$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MainActivityKt$SpikeApp$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FrameLayout $container;
    final /* synthetic */ WebViewPoolManager $pool;
    final /* synthetic */ MutableState<String> $selectedId$delegate;
    final /* synthetic */ SnapshotStateList<ServiceDef> $services;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$SpikeApp$2$1(WebViewPoolManager webViewPoolManager, FrameLayout frameLayout, SnapshotStateList<ServiceDef> snapshotStateList, MutableState<String> mutableState, Continuation<? super MainActivityKt$SpikeApp$2$1> continuation) {
        super(2, (Continuation) continuation);
        this.$pool = webViewPoolManager;
        this.$container = frameLayout;
        this.$services = snapshotStateList;
        this.$selectedId$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return (Continuation<Unit>) (Object) new MainActivityKt$SpikeApp$2$1(this.$pool, this.$container, this.$services, this.$selectedId$delegate, (Continuation) continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$SpikeApp$2$1) (Object) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ServiceDef serviceDef;
        ServiceDef next;
        String name;
        ServiceDef next2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String strSpikeApp$lambda$7 = MainActivityKt.SpikeApp$lambda$7(this.$selectedId$delegate);
            if (strSpikeApp$lambda$7 != null) {
                Iterator<ServiceDef> it = this.$services.iterator();
                do {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                } while (!Intrinsics.areEqual(next2.getId(), strSpikeApp$lambda$7));
                serviceDef = next2;
            } else {
                serviceDef = null;
            }
            if (serviceDef != null && !serviceDef.getEnabled()) {
                this.$pool.detachCurrent(this.$container);
                Iterator<ServiceDef> it2 = this.$services.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!next.getEnabled());
                ServiceDef serviceDef2 = next;
                this.$selectedId$delegate.setValue(serviceDef2 != null ? serviceDef2.getId() : null);
                WebViewPoolManager webViewPoolManager = this.$pool;
                String name2 = serviceDef.getName();
                if (serviceDef2 == null || (name = serviceDef2.getName()) == null) {
                    name = "keadaan kosong";
                }
                webViewPoolManager.log("layanan", name2 + " dinonaktifkan saat sedang tampil — pindah ke " + name);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

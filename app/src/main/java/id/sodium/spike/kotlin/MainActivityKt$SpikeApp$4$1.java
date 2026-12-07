// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "id.sodium.spike.kotlin.MainActivityKt$SpikeApp$4$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MainActivityKt$SpikeApp$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FrameLayout $container;
    final /* synthetic */ SnapshotStateMap<String, String> $loadErrors;
    final /* synthetic */ SnapshotStateMap<String, Integer> $loadProgress;
    final /* synthetic */ Function1<String, Unit> $onServiceOpened;
    final /* synthetic */ WebViewPoolManager $pool;
    final /* synthetic */ MutableState<Screen> $screen$delegate;
    final /* synthetic */ MutableState<String> $selectedId$delegate;
    final /* synthetic */ Set<WebView> $wrappedViews;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    MainActivityKt$SpikeApp$4$1(WebViewPoolManager webViewPoolManager, Function1<? super String, Unit> function1, FrameLayout frameLayout, MutableState<Screen> mutableState, MutableState<String> mutableState2, SnapshotStateMap<String, Integer> snapshotStateMap, SnapshotStateMap<String, String> snapshotStateMap2, Set<WebView> set, Continuation<? super MainActivityKt$SpikeApp$4$1> continuation) {
        super(2, (Continuation) continuation);
        this.$pool = webViewPoolManager;
        this.$onServiceOpened = (Function1<String, Unit>) function1;
        this.$container = frameLayout;
        this.$screen$delegate = mutableState;
        this.$selectedId$delegate = mutableState2;
        this.$loadProgress = snapshotStateMap;
        this.$loadErrors = snapshotStateMap2;
        this.$wrappedViews = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return (Continuation<Unit>) (Object) new MainActivityKt$SpikeApp$4$1(this.$pool, this.$onServiceOpened, this.$container, this.$screen$delegate, this.$selectedId$delegate, this.$loadProgress, this.$loadErrors, this.$wrappedViews, (Continuation) continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$SpikeApp$4$1) (Object) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strSpikeApp$lambda$7;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            // FIX S5: simpan layar yang sedang dibuka setiap kali efek ini
            // jalan ulang (kuncinya: pool, layanan aktif, layar) — jadi
            // layar terakhir bertahan bila proses dibunuh OS. Disimpan
            // SEBELUM pengecekan Main, supaya layar non-Main (Tambah /
            // Kelola / Diagnostik / Pengaturan) juga tercatat.
            SessionState.saveScreen(this.$container.getContext(), MainActivityKt.SpikeApp$lambda$1(this.$screen$delegate));
            if (Intrinsics.areEqual(MainActivityKt.SpikeApp$lambda$1(this.$screen$delegate), Screen.Main.INSTANCE) && (strSpikeApp$lambda$7 = MainActivityKt.SpikeApp$lambda$7(this.$selectedId$delegate)) != null && this.$pool.getRuntimes().get(strSpikeApp$lambda$7) != null) {
                this.$onServiceOpened.invoke(strSpikeApp$lambda$7);
                // FIX R9: tampilkan indikator loading segera — sebelum ini
                // progres masih null sampai callback onProgressChanged
                // pertama, sehingga ServiceLoadBar tidak menampilkan apa
                // pun dan layar terlihat putih. show() mengembalikan true
                // bila WebView baru dibuat (load dimulai); progres 0
                // membuat bilah langsung tampil, lalu terisi mengikuti
                // callback dan menghilang saat mencapai 100.
                boolean isNewWebView = this.$pool.show(strSpikeApp$lambda$7, this.$container);
                if (isNewWebView) {
                    this.$loadProgress.put(strSpikeApp$lambda$7, Integer.valueOf(0));
                }
                WebView webViewWebViewOf = this.$pool.webViewOf(strSpikeApp$lambda$7);
                if (webViewWebViewOf != null) {
                    SnapshotStateMap<String, Integer> snapshotStateMap = this.$loadProgress;
                    SnapshotStateMap<String, String> snapshotStateMap2 = this.$loadErrors;
                    Set<WebView> set = this.$wrappedViews;
                    Intrinsics.checkNotNull(set);
                    MainActivityKt.wrapLoadClients(webViewWebViewOf, strSpikeApp$lambda$7, snapshotStateMap, snapshotStateMap2, set);
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

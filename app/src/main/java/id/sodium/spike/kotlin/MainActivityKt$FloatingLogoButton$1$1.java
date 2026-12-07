// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "id.sodium.spike.kotlin.MainActivityKt$FloatingLogoButton$1$1", f = "MainActivity.kt", i = {}, l = {1472}, m = "invokeSuspend", n = {}, s = {})
final class MainActivityKt$FloatingLogoButton$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $anyMenuOpen;
    final /* synthetic */ MutableState<Boolean> $idle$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$FloatingLogoButton$1$1(boolean z, MutableState<Boolean> mutableState, Continuation<? super MainActivityKt$FloatingLogoButton$1$1> continuation) {
        super(2, (Continuation) continuation);
        this.$anyMenuOpen = z;
        this.$idle$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return (Continuation<Unit>) (Object) new MainActivityKt$FloatingLogoButton$1$1(this.$anyMenuOpen, this.$idle$delegate, (Continuation) continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$FloatingLogoButton$1$1) (Object) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MainActivityKt.FloatingLogoButton$lambda$155(this.$idle$delegate, false);
            if (!this.$anyMenuOpen) {
                this.label = 1;
                if (DelayKt.delay(4000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MainActivityKt.FloatingLogoButton$lambda$155(this.$idle$delegate, true);
        return Unit.INSTANCE;
    }
}

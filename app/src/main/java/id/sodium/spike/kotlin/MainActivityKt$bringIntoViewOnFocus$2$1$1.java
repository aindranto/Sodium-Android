// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import androidx.compose.foundation.relocation.BringIntoViewRequester;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "id.sodium.spike.kotlin.MainActivityKt$bringIntoViewOnFocus$2$1$1", f = "MainActivity.kt", i = {0, 1, 1, 1}, l = {1243, 1244}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-MainActivityKt$bringIntoViewOnFocus$2$1$1$1"}, s = {"L$0", "L$0", "L$1", "I$0"})
final class MainActivityKt$bringIntoViewOnFocus$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BringIntoViewRequester $requester;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$bringIntoViewOnFocus$2$1$1(BringIntoViewRequester bringIntoViewRequester, Continuation<? super MainActivityKt$bringIntoViewOnFocus$2$1$1> continuation) {
        super(2, (Continuation) continuation);
        this.$requester = bringIntoViewRequester;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MainActivityKt$bringIntoViewOnFocus$2$1$1 mainActivityKt$bringIntoViewOnFocus$2$1$1 = new MainActivityKt$bringIntoViewOnFocus$2$1$1(this.$requester, (Continuation) continuation);
        mainActivityKt$bringIntoViewOnFocus$2$1$1.L$0 = obj;
        return (Continuation<Unit>) (Object) mainActivityKt$bringIntoViewOnFocus$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$bringIntoViewOnFocus$2$1$1) (Object) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        // RECOVERY-FIX: metode ini gagal di-decompile JADX (hanya dump instruksi);
        // direkonstruksi dari dump: delay 350ms, lalu runCatching { requester.bringIntoView() }.
        Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(350L, this) == coroutineSuspended) {
                return coroutineSuspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else if (i == 2) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            this.label = 2;
            if (BringIntoViewRequester.bringIntoView$default(this.$requester, null, this, 1, null) == coroutineSuspended) {
                return coroutineSuspended;
            }
        } catch (Throwable th) {
            // runCatching: kegagalan bringIntoView diabaikan
        }
        return Unit.INSTANCE;
    }
}

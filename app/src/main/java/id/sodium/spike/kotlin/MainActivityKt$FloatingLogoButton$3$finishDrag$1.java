// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.unit.IntOffset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "id.sodium.spike.kotlin.MainActivityKt$FloatingLogoButton$3$finishDrag$1", f = "MainActivity.kt", i = {0, 1, 2, 2, 2, 3, 3, 3}, l = {1560, 1561, 1580, 1581}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$launch", "j1", "j2", "$this$launch", "j1", "j2"}, s = {"L$0", "L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
final class MainActivityKt$FloatingLogoButton$3$finishDrag$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Animatable<Float, AnimationVector1D> $animX;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $animY;
    final /* synthetic */ MutableState<Boolean> $animating$delegate;
    final /* synthetic */ MutableState<IntOffset> $dragTopLeft$delegate;
    final /* synthetic */ HapticFeedback $haptics;
    final /* synthetic */ ButtonPosition $newPos;
    final /* synthetic */ Function1<ButtonPosition, Unit> $onPositionChange;
    final /* synthetic */ long $start;
    final /* synthetic */ int $targetX;
    final /* synthetic */ int $targetY;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    MainActivityKt$FloatingLogoButton$3$finishDrag$1(Animatable<Float, AnimationVector1D> animatable, long j, Animatable<Float, AnimationVector1D> animatable2, HapticFeedback hapticFeedback, Function1<? super ButtonPosition, Unit> function1, ButtonPosition buttonPosition, MutableState<Boolean> mutableState, int i, int i2, MutableState<IntOffset> mutableState2, Continuation<? super MainActivityKt$FloatingLogoButton$3$finishDrag$1> continuation) {
        super(2, (Continuation) continuation);
        this.$animX = animatable;
        this.$start = j;
        this.$animY = animatable2;
        this.$haptics = hapticFeedback;
        this.$onPositionChange = (Function1<ButtonPosition, Unit>) function1;
        this.$newPos = buttonPosition;
        this.$animating$delegate = mutableState;
        this.$targetX = i;
        this.$targetY = i2;
        this.$dragTopLeft$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MainActivityKt$FloatingLogoButton$3$finishDrag$1 mainActivityKt$FloatingLogoButton$3$finishDrag$1 = new MainActivityKt$FloatingLogoButton$3$finishDrag$1(this.$animX, this.$start, this.$animY, this.$haptics, this.$onPositionChange, this.$newPos, this.$animating$delegate, this.$targetX, this.$targetY, this.$dragTopLeft$delegate, (Continuation) continuation);
        mainActivityKt$FloatingLogoButton$3$finishDrag$1.L$0 = obj;
        return (Continuation<Unit>) (Object) mainActivityKt$FloatingLogoButton$3$finishDrag$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$FloatingLogoButton$3$finishDrag$1) (Object) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00bf  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00db, code lost:
    
        if (r2.join(r10) == r0) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: id.sodium.spike.kotlin.MainActivityKt$FloatingLogoButton$3$finishDrag$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

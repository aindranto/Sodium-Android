// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.IntOffset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final class MainActivityKt$FloatingLogoButton$3$5$1 implements PointerInputEventHandler {
    final /* synthetic */ Animatable<Float, AnimationVector1D> $animX;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $animY;
    final /* synthetic */ MutableState<Boolean> $animating$delegate;
    final /* synthetic */ MutableState<IntOffset> $dragTopLeft$delegate;
    final /* synthetic */ HapticFeedback $haptics;
    final /* synthetic */ MutableLongState $lastDragEndMs$delegate;
    final /* synthetic */ MutableLongState $lastInteractionMs$delegate;
    final /* synthetic */ MutableState<Boolean> $lifted$delegate;
    final /* synthetic */ int $maxW;
    final /* synthetic */ Function1<String, Unit> $onGestureLog;
    final /* synthetic */ Function1<ButtonPosition, Unit> $onPositionChange;
    final /* synthetic */ Function0<Unit> $onQuickActions;
    final /* synthetic */ int $safeBottomTop;
    final /* synthetic */ int $safeTop;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ int $settledX;
    final /* synthetic */ int $settledY;
    final /* synthetic */ int $sizePx;
    final /* synthetic */ MutableState<Offset> $totalDrag$delegate;
    final /* synthetic */ ViewConfiguration $viewConf;

    /* JADX WARN: Multi-variable type inference failed */
    MainActivityKt$FloatingLogoButton$3$5$1(int i, int i2, HapticFeedback hapticFeedback, Function1<? super String, Unit> function1, MutableState<Boolean> mutableState, MutableState<Offset> mutableState2, MutableState<IntOffset> mutableState3, MutableLongState mutableLongState, MutableLongState mutableLongState2, ViewConfiguration viewConfiguration, Function0<Unit> function0, int i3, int i4, int i5, int i6, CoroutineScope coroutineScope, Animatable<Float, AnimationVector1D> animatable, Animatable<Float, AnimationVector1D> animatable2, Function1<? super ButtonPosition, Unit> function2, MutableState<Boolean> mutableState4) {
        this.$settledX = i;
        this.$settledY = i2;
        this.$haptics = hapticFeedback;
        this.$onGestureLog = (Function1<String, Unit>) function1;
        this.$lifted$delegate = mutableState;
        this.$totalDrag$delegate = mutableState2;
        this.$dragTopLeft$delegate = mutableState3;
        this.$lastInteractionMs$delegate = mutableLongState;
        this.$lastDragEndMs$delegate = mutableLongState2;
        this.$viewConf = viewConfiguration;
        this.$onQuickActions = function0;
        this.$sizePx = i3;
        this.$maxW = i4;
        this.$safeBottomTop = i5;
        this.$safeTop = i6;
        this.$scope = coroutineScope;
        this.$animX = animatable;
        this.$animY = animatable2;
        this.$onPositionChange = (Function1<ButtonPosition, Unit>) function2;
        this.$animating$delegate = mutableState4;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final int i = this.$settledX;
        final int i2 = this.$settledY;
        final HapticFeedback hapticFeedback = this.$haptics;
        final Function1<String, Unit> function1 = this.$onGestureLog;
        final MutableState<Boolean> mutableState = this.$lifted$delegate;
        final MutableState<Offset> mutableState2 = this.$totalDrag$delegate;
        final MutableState<IntOffset> mutableState3 = this.$dragTopLeft$delegate;
        final MutableLongState mutableLongState = this.$lastInteractionMs$delegate;
        Function1 function2 = new Function1() { // from class: id.sodium.spike.kotlin.MainActivityKt$FloatingLogoButton$3$5$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainActivityKt$FloatingLogoButton$3$5$1.invoke$lambda$0(i, i2, hapticFeedback, function1, mutableState, mutableState2, mutableState3, mutableLongState, (Offset) obj);
            }
        };
        final MutableState<Boolean> mutableState4 = this.$lifted$delegate;
        final MutableLongState mutableLongState2 = this.$lastInteractionMs$delegate;
        final MutableLongState mutableLongState3 = this.$lastDragEndMs$delegate;
        final int i3 = this.$settledX;
        final int i4 = this.$settledY;
        final ViewConfiguration viewConfiguration = this.$viewConf;
        final Function1<String, Unit> function3 = this.$onGestureLog;
        final Function0<Unit> function0 = this.$onQuickActions;
        final int i5 = this.$sizePx;
        final int i6 = this.$maxW;
        final int i7 = this.$safeBottomTop;
        final int i8 = this.$safeTop;
        final CoroutineScope coroutineScope = this.$scope;
        final MutableState<IntOffset> mutableState5 = this.$dragTopLeft$delegate;
        final MutableState<Offset> mutableState6 = this.$totalDrag$delegate;
        final Animatable<Float, AnimationVector1D> animatable = this.$animX;
        final Animatable<Float, AnimationVector1D> animatable2 = this.$animY;
        final HapticFeedback hapticFeedback2 = this.$haptics;
        final Function1<ButtonPosition, Unit> function4 = this.$onPositionChange;
        final MutableState<Boolean> mutableState7 = this.$animating$delegate;
        Function0 function5 = new Function0() { // from class: id.sodium.spike.kotlin.MainActivityKt$FloatingLogoButton$3$5$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainActivityKt$FloatingLogoButton$3$5$1.invoke$lambda$1(mutableState4, mutableLongState2, mutableLongState3, i3, i4, viewConfiguration, function3, function0, i5, i6, i7, i8, coroutineScope, mutableState5, mutableState6, animatable, animatable2, hapticFeedback2, function4, mutableState7);
            }
        };
        final Function1<String, Unit> function6 = this.$onGestureLog;
        final MutableState<Boolean> mutableState8 = this.$lifted$delegate;
        final MutableState<IntOffset> mutableState9 = this.$dragTopLeft$delegate;
        final MutableLongState mutableLongState4 = this.$lastDragEndMs$delegate;
        Function0 function7 = new Function0() { // from class: id.sodium.spike.kotlin.MainActivityKt$FloatingLogoButton$3$5$1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainActivityKt$FloatingLogoButton$3$5$1.invoke$lambda$2(function6, mutableState8, mutableState9, mutableLongState4);
            }
        };
        final int i9 = this.$settledX;
        final int i10 = this.$settledY;
        final int i11 = this.$maxW;
        final int i12 = this.$sizePx;
        final int i13 = this.$safeTop;
        final int i14 = this.$safeBottomTop;
        final MutableState<Offset> mutableState10 = this.$totalDrag$delegate;
        final MutableState<IntOffset> mutableState11 = this.$dragTopLeft$delegate;
        Object objDetectDragGesturesAfterLongPress = DragGestureDetectorKt.detectDragGesturesAfterLongPress(pointerInputScope, function2, function5, function7, new Function2() { // from class: id.sodium.spike.kotlin.MainActivityKt$FloatingLogoButton$3$5$1$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MainActivityKt$FloatingLogoButton$3$5$1.invoke$lambda$3(i9, i10, i11, i12, i13, i14, mutableState10, mutableState11, (PointerInputChange) obj, (Offset) obj2);
            }
        }, continuation);
        return objDetectDragGesturesAfterLongPress == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectDragGesturesAfterLongPress : Unit.INSTANCE;
    }

    static final Unit invoke$lambda$0(int i, int i2, HapticFeedback hapticFeedback, Function1 function1, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableLongState mutableLongState, Offset offset) {
        MainActivityKt.FloatingLogoButton$lambda$190$lambda$165(mutableState, true);
        MainActivityKt.FloatingLogoButton$lambda$190$lambda$173(mutableState2, Offset.Companion.getZeroF1C5BW0());
        mutableState3.setValue(IntOffset.boximpl(IntOffset.constructorimpl((((long) i) << 32) | (((long) i2) & 4294967295L))));
        mutableLongState.setLongValue(System.currentTimeMillis());
        hapticFeedback.performHapticFeedbackCdsT49E(HapticFeedbackType.Companion.getLongPress5zf0vsI());
        function1.invoke("terangkat: tekan-lama terdeteksi, tombol siap digeser");
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$3(int i, int i2, int i3, int i4, int i5, int i6, MutableState mutableState, MutableState mutableState2, PointerInputChange change, Offset offset) {
        Intrinsics.checkNotNullParameter(change, "change");
        change.consume();
        MainActivityKt.FloatingLogoButton$lambda$190$lambda$173(mutableState, Offset.plusMKHz9U(MainActivityKt.FloatingLogoButton$lambda$190$lambda$172(mutableState), offset.unboximpl()));
        IntOffset intOffsetFloatingLogoButton$lambda$190$lambda$161 = MainActivityKt.FloatingLogoButton$lambda$190$lambda$161(mutableState2);
        long jM7319unboximpl = intOffsetFloatingLogoButton$lambda$190$lambda$161 != null ? intOffsetFloatingLogoButton$lambda$190$lambda$161.unboximpl() : IntOffset.constructorimpl((((long) i) << 32) | (((long) i2) & 4294967295L));
        mutableState2.setValue(IntOffset.boximpl(IntOffset.constructorimpl((((long) RangesKt.coerceIn(IntOffset.getXimpl(jM7319unboximpl) + MathKt.roundToInt(Float.intBitsToFloat((int) (offset.unboximpl() >> 32))), 0, i3 - i4)) << 32) | (((long) RangesKt.coerceIn(IntOffset.getYimpl(jM7319unboximpl) + MathKt.roundToInt(Float.intBitsToFloat((int) (offset.unboximpl() & 4294967295L))), i5, i6)) & 4294967295L))));
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$1(MutableState mutableState, MutableLongState mutableLongState, MutableLongState mutableLongState2, int i, int i2, ViewConfiguration viewConfiguration, Function1 function1, Function0 function0, int i3, int i4, int i5, int i6, CoroutineScope coroutineScope, MutableState mutableState2, MutableState mutableState3, Animatable animatable, Animatable animatable2, HapticFeedback hapticFeedback, Function1 function2, MutableState mutableState4) {
        MainActivityKt.FloatingLogoButton$lambda$190$lambda$165(mutableState, false);
        mutableLongState.setLongValue(System.currentTimeMillis());
        mutableLongState2.setLongValue(System.currentTimeMillis());
        MainActivityKt.FloatingLogoButton$lambda$190$finishDrag(i, i2, viewConfiguration, function1, function0, i3, i4, i5, i6, coroutineScope, mutableState2, mutableState3, animatable, animatable2, hapticFeedback, function2, mutableState4);
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$2(Function1 function1, MutableState mutableState, MutableState mutableState2, MutableLongState mutableLongState) {
        MainActivityKt.FloatingLogoButton$lambda$190$lambda$165(mutableState, false);
        mutableState2.setValue(null);
        mutableLongState.setLongValue(System.currentTimeMillis());
        function1.invoke("seret dibatalkan sistem");
        return Unit.INSTANCE;
    }
}

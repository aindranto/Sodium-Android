// Dipulihkan dari APK — rekonstruksi, bukan source asli.
// Asal: Sodium-App-0.7.3_0_sp5l.apk (SHA-256 ab885ad33446ee251ebf28cfe620c0da29cdb80ed883d803e5b39a855d0dcd9c) via JADX 1.5.7.
// Output JADX berupa Java (Kotlin asli tidak dapat dipulihkan byte-per-byte);
// file-file ini dikompilasi sebagai Java dalam package yang sama.
// Perbaikan artefak decompile ditandai dengan komentar "RECOVERY-FIX".

package id.sodium.spike.kotlin;

import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final class MainActivityKt$FloatingLogoButton$3$4$1 implements PointerInputEventHandler {
    final /* synthetic */ MutableLongState $lastDragEndMs$delegate;
    final /* synthetic */ MutableLongState $lastInteractionMs$delegate;
    final /* synthetic */ Function0<Unit> $onDoubleTap;
    final /* synthetic */ Function0<Unit> $onTap;
    final /* synthetic */ ButtonSettings $settings;

    MainActivityKt$FloatingLogoButton$3$4$1(ButtonSettings buttonSettings, Function0<Unit> function0, MutableLongState mutableLongState, MutableLongState mutableLongState2, Function0<Unit> function1) {
        this.$settings = buttonSettings;
        this.$onDoubleTap = function0;
        this.$lastInteractionMs$delegate = mutableLongState;
        this.$lastDragEndMs$delegate = mutableLongState2;
        this.$onTap = function1;
    }

    /* JADX INFO: renamed from: id.sodium.spike.kotlin.MainActivityKt$FloatingLogoButton$3$4$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/PressGestureScope;", "it", "Landroidx/compose/ui/geometry/Offset;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "id.sodium.spike.kotlin.MainActivityKt$FloatingLogoButton$3$4$1$2", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableLongState $lastInteractionMs$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(MutableLongState mutableLongState, Continuation<? super AnonymousClass2> continuation) {
            super(3, (Continuation) continuation);
            this.$lastInteractionMs$delegate = mutableLongState;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(PressGestureScope pressGestureScope, Offset offset, Continuation<? super Unit> continuation) {
            return invoked4ec7I(pressGestureScope, offset.unboximpl(), continuation);
        }

        /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object invoked4ec7I(PressGestureScope pressGestureScope, long j, Continuation<? super Unit> continuation) {
            return new AnonymousClass2(this.$lastInteractionMs$delegate, (Continuation) continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$lastInteractionMs$delegate.setLongValue(System.currentTimeMillis());
            return Unit.INSTANCE;
        }
    }

    static final Unit invoke$lambda$1(Function0 function0, MutableLongState mutableLongState, MutableLongState mutableLongState2, Offset offset) {
        mutableLongState.setLongValue(System.currentTimeMillis());
        if (System.currentTimeMillis() - MainActivityKt.FloatingLogoButton$lambda$190$lambda$175(mutableLongState2) > 500) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        Function1 function1;
        if (this.$settings.getDoubleTapEnabled()) {
            final Function0<Unit> function0 = this.$onDoubleTap;
            final MutableLongState mutableLongState = this.$lastInteractionMs$delegate;
            final MutableLongState mutableLongState2 = this.$lastDragEndMs$delegate;
            function1 = new Function1() { // from class: id.sodium.spike.kotlin.MainActivityKt$FloatingLogoButton$3$4$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MainActivityKt$FloatingLogoButton$3$4$1.invoke$lambda$0(function0, mutableLongState, mutableLongState2, (Offset) obj);
                }
            };
        } else {
            function1 = null;
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$lastInteractionMs$delegate, null);
        final Function0<Unit> function2 = this.$onTap;
        final MutableLongState mutableLongState3 = this.$lastInteractionMs$delegate;
        final MutableLongState mutableLongState4 = this.$lastDragEndMs$delegate;
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, function1, null, anonymousClass2, new Function1() { // from class: id.sodium.spike.kotlin.MainActivityKt$FloatingLogoButton$3$4$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainActivityKt$FloatingLogoButton$3$4$1.invoke$lambda$1(function2, mutableLongState3, mutableLongState4, (Offset) obj);
            }
        }, continuation, 2, null);
        return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
    }

    static final Unit invoke$lambda$0(Function0 function0, MutableLongState mutableLongState, MutableLongState mutableLongState2, Offset offset) {
        mutableLongState.setLongValue(System.currentTimeMillis());
        if (System.currentTimeMillis() - MainActivityKt.FloatingLogoButton$lambda$190$lambda$175(mutableLongState2) > 500) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }
}
